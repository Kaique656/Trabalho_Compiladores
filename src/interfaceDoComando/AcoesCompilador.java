package interfaceDoComando;

import analisador.Constants;
import analisador.Lexico;
import analisador.LexicalError;
import analisador.SemanticError;
import analisador.Semantico;
import analisador.Sintatico;
import analisador.SyntaticError;
import analisador.Token;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/**
 * Ações de compilar e equipe (itens 14 e 15 do PDF).
 *
 * O botão "compilar" executa as análises léxica, sintática e semântica sobre o
 * conteúdo do editor e mostra o resultado: sucesso ou a mensagem de erro.
 * Em caso de sucesso, grava o código objeto (.il) na MESMA pasta do programa
 * fonte, com o mesmo nome do arquivo (ex.: c:\temp\teste01.txt -> c:\temp\teste01.il).
 */
public class AcoesCompilador {

    private Editor editor;
    private AreaMenssagem areaMensagem;
    private AcoesArquivo acoesArquivo;

    public AcoesCompilador(Editor editor, AreaMenssagem areaMensagem, AcoesArquivo acoesArquivo) {
        this.editor = editor;
        this.areaMensagem = areaMensagem;
        this.acoesArquivo = acoesArquivo;
    }

    /** Botão "compilar" [F7] — item 14. */
    public void compilar() {
        String texto = editor.getConteudo();

        Lexico lexico = new Lexico();
        lexico.setInput(texto);
        Sintatico sintatico = new Sintatico();
        Semantico semantico = new Semantico();

        try {
            sintatico.parse(lexico, semantico);
            gerarCodigoObjeto(semantico.getCodigoObjeto());

        } catch (LexicalError e) {
            areaMensagem.mostrarMensagem(
                    "linha " + linhaDaPosicao(texto, e.getPosition()) + ": erro léxico");

        } catch (SyntaticError e) {
            areaMensagem.mostrarMensagem(
                    "linha " + linhaDaPosicao(texto, e.getPosition())
                    + ": encontrado " + encontradoEm(texto, e.getPosition())
                    + " " + e.getMessage());

        } catch (SemanticError e) {
            areaMensagem.mostrarMensagem(
                    "linha " + linhaDaPosicao(texto, e.getPosition()) + ": " + e.getMessage());
        }
    }

    /**
     * Grava o código objeto em um arquivo .il com o mesmo nome e na mesma pasta
     * do programa fonte. Considera-se que só são compilados arquivos já salvos.
     */
    private void gerarCodigoObjeto(String codigo) {
        File fonte = acoesArquivo.getArquivoAtual();
        if (fonte == null) {
            areaMensagem.mostrarMensagem("programa compilado com sucesso\n"
                    + "(salve o arquivo para gerar o código objeto .il)");
            return;
        }

        String nome = fonte.getName();
        int ponto = nome.lastIndexOf('.');
        String base = (ponto > 0) ? nome.substring(0, ponto) : nome;
        File destino = new File(fonte.getAbsoluteFile().getParentFile(), base + ".il");

        try (BufferedWriter escritor = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(destino), StandardCharsets.UTF_8))) {
            escritor.write(codigo.replace("\n", "\r\n"));
        } catch (IOException e) {
            areaMensagem.mostrarMensagem("programa compilado com sucesso\n"
                    + "Erro ao gravar o código objeto: " + e.getMessage());
            return;
        }

        areaMensagem.mostrarMensagem("programa compilado com sucesso");
    }

    /** Botão "equipe" [F1] — item 15. */
    public void equipe() {
        areaMensagem.mostrarMensagem(
                "Amanda Eyng\n"
                + "Kaique Cunha Mori\n"
                + "Gustavo Henrique Luiz");
    }

    /** Descobre o token encontrado no ponto do erro, relendo o texto dali. */
    private String encontradoEm(String texto, int posicao) {
        Lexico lex = new Lexico();
        lex.setInput(texto);
        lex.setPosition(posicao);
        try {
            Token t = lex.nextToken();
            if (t == null) {
                return "EOF";
            }
            if (t.getId() == Constants.t_string) {
                return "constante_string";
            }
            return t.getLexeme();
        } catch (LexicalError ex) {
            return "EOF";
        }
    }

    /** Converte posição absoluta no texto em número de linha (começa em 1). */
    private int linhaDaPosicao(String texto, int posicao) {
        int linha = 1;
        int limite = Math.min(posicao, texto.length());

        for (int i = 0; i < limite; i++) {
            if (texto.charAt(i) == '\n') {
                linha++;
            }
        }
        return linha;
    }
}