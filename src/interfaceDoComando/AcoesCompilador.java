package interfaceDoComando;

import analisador.Constants;
import analisador.Lexico;
import analisador.LexicalError;
import analisador.SemanticError;
import analisador.Semantico;
import analisador.Sintatico;
import analisador.SyntaticError;
import analisador.Token;

/**
 * Ações de compilar e equipe (itens 14 e 15 do PDF).
 *
 * O botão "compilar" executa as análises léxica e sintática sobre o conteúdo
 * do editor e mostra apenas o resultado: sucesso ou a mensagem de erro.
 */
public class AcoesCompilador {

    private Editor editor;
    private AreaMenssagem areaMensagem;

    public AcoesCompilador(Editor editor, AreaMenssagem areaMensagem) {
        this.editor = editor;
        this.areaMensagem = areaMensagem;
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
            areaMensagem.mostrarMensagem("programa compilado com sucesso");

        } catch (LexicalError e) {
            areaMensagem.mostrarMensagem(
                    "linha " + linhaDaPosicao(texto, e.getPosition()) + ": erro léxico");

        } catch (SyntaticError e) {
            areaMensagem.mostrarMensagem(
                    "linha " + linhaDaPosicao(texto, e.getPosition())
                    + ": encontrado " + encontradoEm(texto, e.getPosition())
                    + " " + e.getMessage());

        } catch (SemanticError e) {
            areaMensagem.mostrarMensagem(e.getMessage());
        }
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