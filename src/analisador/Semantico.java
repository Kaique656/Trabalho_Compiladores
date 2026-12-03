package analisador;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/**
 * Analisador semântico e gerador de código intermediário (IL), conforme o
 * esquema de tradução (esquema.pdf). Baseado na classe Semantico.java
 * disponibilizada pela professora.
 *
 * Observação: valores int64 da linguagem fonte são tratados como float64 na
 * pilha da IL (conv.r8 ao carregar, conv.i8 ao armazenar/escrever).
 */
public class Semantico implements Constants {

   // ----------------------------------------------------------------------
   // registros semânticos
   // ----------------------------------------------------------------------
   private StringBuilder codigoObjeto = new StringBuilder();
   private Stack<String> pilhaTipos = new Stack<>();
   private Stack<String> pilhaRotulos = new Stack<>();
   private String operadorRelacional = "";
   private String identificador = "";

   // tabelaSimbolos: identificador declarado -> tamanho (0 = variável simples,
   // cte_int = array). LinkedHashMap mantém a ordem de declaração.
   private Map<String, Integer> tabelaSimbolos = new LinkedHashMap<>();

   // registros auxiliares (permitidos pelo esquema: "outros podem ser definidos")
   private int contadorRotulos = 0;
   private boolean identificadorEhVetor = false;          // #107 marca uso de array em <vetor_uso>
   private Stack<String> pilhaVetores = new Stack<>();    // arrays usados em <fator> (#127 -> #133)
   private Set<String> identificadoresUsados = new HashSet<>(); // verificação semântica 01

   public void executeAction(int action, Token token) throws SemanticError {
      switch (action) {
         case 101: acao101(); break;
         case 102: acao102(token); break;
         case 103: acao103(token); break;
         case 104: acao104(); break;
         case 105: acao105(token); break;
         case 106: acao106(); break;
         case 107: acao107(); break;
         case 108: acao108(); break;
         case 109: acao109(); break;
         case 110: acao110(token); break;
         case 111: acao111(); break;
         case 112: acao112(); break;
         case 113: acao113(); break;
         case 114: acao114(token); break;
         case 115: acao115(); break;
         case 116: acao116(); break;
         case 117: acao117(); break;
         case 118: acao118(); break;
         case 119: acao119(); break;
         case 120: acao120(); break;
         case 121: acao121(token); break;
         case 122: acao122(); break;
         case 123: acao123(); break;
         case 124: acao124(); break;
         case 125: acao125(); break;
         case 126: acao126(token); break;
         case 127: acao127(token); break;
         case 128: acao128(token); break;
         case 129: acao129(token); break;
         case 130: acao130(token); break;
         case 131: acao131(); break;
         case 132: acao132(); break;
         case 133: acao133(); break;
         case 134: acao134(); break;
         default:  throw new SemanticError("Acao semantica nao implementada: " + action);
      }
   }

   // ----------------------------------------------------------------------
   // programa
   // ----------------------------------------------------------------------

   /** #101: cabeçalho do programa objeto. */
   private void acao101() {
      codigoObjeto.append("// cabeçalho\n");
      codigoObjeto.append(".assembly extern mscorlib {}\n");
      codigoObjeto.append(".assembly _codigo_objeto{}\n");
      codigoObjeto.append(".module _codigo_objeto.exe\n");
      codigoObjeto.append("\n");
      codigoObjeto.append(".class public _codigo_objeto{\n");
      codigoObjeto.append("  .method static public void _principal(){\n");
      codigoObjeto.append("    .entrypoint\n");
      codigoObjeto.append("// cabeçalho\n");
      codigoObjeto.append("\n");
   }

   /**
    * #102: fim do programa objeto.
    * Verificação semântica 01: todo identificador declarado deve ser usado ao
    * menos no lado esquerdo de uma atribuição ou em um comando de entrada.
    * O erro é indicado na linha do "}" que fecha o programa (token atual).
    */
   private void acao102(Token token) throws SemanticError {
      for (String id : tabelaSimbolos.keySet()) {
         if (!identificadoresUsados.contains(id)) {
            throw new SemanticError(id + " identificador declarado, não utilizado",
                                    token.getPosition());
         }
      }
      codigoObjeto.append("\n");
      codigoObjeto.append("// fim de programa\n");
      codigoObjeto.append("ret\n");
      codigoObjeto.append("}\n");
      codigoObjeto.append("}\n");
   }

   // ----------------------------------------------------------------------
   // declaração de variáveis e identificadores
   // ----------------------------------------------------------------------

   /** #103: guarda o identificador reconhecido. */
   private void acao103(Token token) {
      identificador = token.getLexeme();
      identificadorEhVetor = false;
   }

   /** #104: declaração de variável simples (tamanho 0). */
   private void acao104() {
      tabelaSimbolos.put(identificador, 0);
      codigoObjeto.append(".locals(" + tipoDoIdentificador(identificador) + " " + identificador + ")\n");
   }

   /** #105: declaração de array (tamanho = cte_int). */
   private void acao105(Token token) {
      int tamanho = Integer.parseInt(token.getLexeme());
      tabelaSimbolos.put(identificador, tamanho);
      String tipo = tipoDoIdentificador(identificador);
      codigoObjeto.append(".locals(" + tipo + "[] " + identificador + ")\n");
      codigoObjeto.append("ldc.i4 " + tamanho + "\n");
      codigoObjeto.append("newarr " + classeDoTipo(tipo) + "\n");
      codigoObjeto.append("stloc " + identificador + "\n");
   }

   /** #106: atribuição (identificador ou posição de array <- expressão). */
   private void acao106() {
      pilhaTipos.pop();
      String tipoId = tipoDoIdentificador(identificador);
      // int64 da linguagem fonte está como float64 na pilha: converte para
      // int64 ao armazenar em identificador int64 (em float64 já está certo)
      if ("int64".equals(tipoId)) {
         codigoObjeto.append("conv.i8\n");
      }
      if (identificadorEhVetor) {
         codigoObjeto.append(stelem(tipoId) + "\n");
      } else {
         codigoObjeto.append("stloc " + identificador + "\n");
      }
      identificadoresUsados.add(identificador);
   }

   /** #107: uso de array em <vetor_uso>: carrega a referência do array. */
   private void acao107() {
      identificadorEhVetor = true;
      codigoObjeto.append("ldloc " + identificador + "\n");
   }

   /** #108: entrada (in): lê um valor do tipo do identificador e armazena. */
   private void acao108() {
      String tipo = tipoDoIdentificador(identificador);
      codigoObjeto.append("call string [mscorlib]System.Console::ReadLine()\n");
      switch (tipo) {
         case "int64":
            codigoObjeto.append("call int64 [mscorlib]System.Int64::Parse(string)\n");
            break;
         case "float64":
            codigoObjeto.append("call float64 [mscorlib]System.Double::Parse(string)\n");
            break;
         case "bool":
            codigoObjeto.append("call bool [mscorlib]System.Boolean::Parse(string)\n");
            break;
         default: // string: nada a converter
            break;
      }
      if (identificadorEhVetor) {
         codigoObjeto.append(stelem(tipo) + "\n");
      } else {
         codigoObjeto.append("stloc " + identificador + "\n");
      }
      identificadoresUsados.add(identificador);
   }

   /** #134: fim do índice em <vetor_uso>: converte o índice para inteiro. */
   private void acao134() {
      pilhaTipos.pop();
      codigoObjeto.append("conv.i4\n");
   }

   // ----------------------------------------------------------------------
   // saída
   // ----------------------------------------------------------------------

   /** #109: escreve o valor da expressão conforme o tipo. */
   private void acao109() {
      String tipo = pilhaTipos.pop();
      if ("int64".equals(tipo)) {
         codigoObjeto.append("conv.i8\n");
      }
      codigoObjeto.append("call void [mscorlib]System.Console::Write(" + tipo + ")\n");
   }

   // ----------------------------------------------------------------------
   // seleção: if ( expr ) isTrueDo/isFalseDo { ... } [isFalseDo/isTrueDo { ... }]
   // ----------------------------------------------------------------------

   /** #110: desvio condicional para fora do primeiro bloco. */
   private void acao110(Token token) {
      pilhaTipos.pop();
      String rotulo = novoRotulo();
      if (token.getId() == t_pr_isTrueDo) {
         codigoObjeto.append("brfalse " + rotulo + "\n");
      } else {
         codigoObjeto.append("brtrue " + rotulo + "\n");
      }
      pilhaRotulos.push(rotulo);
   }

   /** #111: fim do comando de seleção. */
   private void acao111() {
      String rotulo = pilhaRotulos.pop();
      codigoObjeto.append(rotulo + ":\n");
   }

   /** #112: início do segundo bloco (cláusula alternativa). */
   private void acao112() {
      String rotuloFim = novoRotulo();
      codigoObjeto.append("br " + rotuloFim + "\n");
      String rotuloAlternativa = pilhaRotulos.pop();
      codigoObjeto.append(rotuloAlternativa + ":\n");
      pilhaRotulos.push(rotuloFim);
   }

   // ----------------------------------------------------------------------
   // repetição: while ( expr ) isTrueDo/isFalseDo { ... }
   // ----------------------------------------------------------------------

   /** #113: rótulo de início da repetição (reavaliação da expressão). */
   private void acao113() {
      String rotulo = novoRotulo();
      codigoObjeto.append(rotulo + ":\n");
      pilhaRotulos.push(rotulo);
   }

   /** #114: desvio condicional para fora da repetição. */
   private void acao114(Token token) {
      pilhaTipos.pop();
      String rotulo = novoRotulo();
      if (token.getId() == t_pr_isTrueDo) {
         codigoObjeto.append("brfalse " + rotulo + "\n");
      } else {
         codigoObjeto.append("brtrue " + rotulo + "\n");
      }
      pilhaRotulos.push(rotulo);
   }

   /** #115: volta para reavaliar a expressão e marca a saída. */
   private void acao115() {
      String rotuloFim = pilhaRotulos.pop();
      String rotuloInicio = pilhaRotulos.pop();
      codigoObjeto.append("br " + rotuloInicio + "\n");
      codigoObjeto.append(rotuloFim + ":\n");
   }

   // ----------------------------------------------------------------------
   // expressões lógicas
   // ----------------------------------------------------------------------

   /** #116: and */
   private void acao116() {
      pilhaTipos.pop();
      pilhaTipos.pop();
      pilhaTipos.push("bool");
      codigoObjeto.append("and\n");
   }

   /** #117: or */
   private void acao117() {
      pilhaTipos.pop();
      pilhaTipos.pop();
      pilhaTipos.push("bool");
      codigoObjeto.append("or\n");
   }

   /** #118: true */
   private void acao118() {
      pilhaTipos.push("bool");
      codigoObjeto.append("ldc.i4.1\n");
   }

   /** #119: false */
   private void acao119() {
      pilhaTipos.push("bool");
      codigoObjeto.append("ldc.i4.0\n");
   }

   /** #120: not */
   private void acao120() {
      pilhaTipos.pop();
      pilhaTipos.push("bool");
      codigoObjeto.append("ldc.i4.1\n");
      codigoObjeto.append("xor\n");
   }

   // ----------------------------------------------------------------------
   // expressões relacionais
   // ----------------------------------------------------------------------

   /** #121: guarda o operador relacional. */
   private void acao121(Token token) {
      operadorRelacional = token.getLexeme();
   }

   /** #122: compara os dois operandos conforme o operador guardado em #121. */
   private void acao122() {
      String tipo2 = pilhaTipos.pop();
      String tipo1 = pilhaTipos.pop();
      pilhaTipos.push("bool");

      if ("string".equals(tipo1) && "string".equals(tipo2)) {
         switch (operadorRelacional) {
            case "=":
               codigoObjeto.append("call bool [mscorlib]System.String::op_Equality(string, string)\n");
               break;
            case "<>":
               codigoObjeto.append("call bool [mscorlib]System.String::op_Inequality(string, string)\n");
               break;
            case "<":
               codigoObjeto.append("call int32 [mscorlib]System.String::Compare(string, string)\n");
               codigoObjeto.append("ldc.i4.0\n");
               codigoObjeto.append("clt\n");
               break;
            case ">":
               codigoObjeto.append("call int32 [mscorlib]System.String::Compare(string, string)\n");
               codigoObjeto.append("ldc.i4.0\n");
               codigoObjeto.append("cgt\n");
               break;
         }
         return;
      }

      switch (operadorRelacional) {
         case "=":
            codigoObjeto.append("ceq\n");
            break;
         case "<>":
            codigoObjeto.append("ceq\n");
            codigoObjeto.append("ldc.i4.0\n");
            codigoObjeto.append("ceq\n");
            break;
         case "<":
            codigoObjeto.append("clt\n");
            break;
         case ">":
            codigoObjeto.append("cgt\n");
            break;
      }
   }

   // ----------------------------------------------------------------------
   // expressões aritméticas
   // ----------------------------------------------------------------------

   /** #123: + binário */
   private void acao123() {
      empilharTipoAritmetico();
      codigoObjeto.append("add\n");
   }

   /** #124: - binário */
   private void acao124() {
      empilharTipoAritmetico();
      codigoObjeto.append("sub\n");
   }

   /** #125: * */
   private void acao125() {
      empilharTipoAritmetico();
      codigoObjeto.append("mul\n");
   }

   /**
    * #126: / (resultado sempre float64).
    * Verificação semântica 02 (específica da equipe): compatibilidade de
    * tipos do operador / conforme a TABELA DE TIPOS: os dois operandos devem
    * ser int64 ou float64; caso contrário, erro semântico.
    */
   private void acao126(Token token) throws SemanticError {
      String tipo2 = pilhaTipos.pop();
      String tipo1 = pilhaTipos.pop();
      if (!ehNumerico(tipo1) || !ehNumerico(tipo2)) {
         throw new SemanticError("tipos incompatíveis em operador aritmético /",
                                 token.getPosition());
      }
      pilhaTipos.push("float64");
      codigoObjeto.append("div\n");
   }

   /** #127: identificador em expressão. */
   private void acao127(Token token) {
      String id = token.getLexeme();
      String tipo = tipoDoIdentificador(id);
      Integer tamanho = tabelaSimbolos.get(id);

      if (tamanho != null && tamanho > 0) {
         // array: carrega a referência; o elemento é carregado em #133
         codigoObjeto.append("ldloc " + id + "\n");
         pilhaVetores.push(id);
         return;
      }

      pilhaTipos.push(tipo);
      codigoObjeto.append("ldloc " + id + "\n");
      if ("int64".equals(tipo)) {
         codigoObjeto.append("conv.r8\n");
      }
   }

   /** #128: constante int */
   private void acao128(Token token) {
      pilhaTipos.push("int64");
      codigoObjeto.append("ldc.i8 " + token.getLexeme() + "\n");
      codigoObjeto.append("conv.r8\n");
   }

   /** #129: constante float (a vírgula decimal vira ponto na IL) */
   private void acao129(Token token) {
      pilhaTipos.push("float64");
      codigoObjeto.append("ldc.r8 " + token.getLexeme().replace(',', '.') + "\n");
   }

   /** #130: constante string */
   private void acao130(Token token) {
      pilhaTipos.push("string");
      codigoObjeto.append("ldstr " + token.getLexeme() + "\n");
   }

   /** #131: + unário */
   private void acao131() {
      String tipo = pilhaTipos.pop();
      if ("int64".equals(tipo)) {
         pilhaTipos.push("int64");
      } else {
         pilhaTipos.push("float64");
      }
   }

   /** #132: - unário */
   private void acao132() {
      String tipo = pilhaTipos.pop();
      if ("int64".equals(tipo)) {
         pilhaTipos.push("int64");
      } else {
         pilhaTipos.push("float64");
      }
      codigoObjeto.append("ldc.i8 -1\n");
      codigoObjeto.append("conv.r8\n");
      codigoObjeto.append("mul\n");
   }

   /** #133: posição de array em expressão: carrega o elemento. */
   private void acao133() {
      pilhaTipos.pop(); // tipo do índice
      codigoObjeto.append("conv.i4\n");
      String id = pilhaVetores.pop();
      String tipo = tipoDoIdentificador(id);
      codigoObjeto.append(ldelem(tipo) + "\n");
      if ("int64".equals(tipo)) {
         codigoObjeto.append("conv.r8\n");
      }
      pilhaTipos.push(tipo);
   }

   // ----------------------------------------------------------------------
   // auxiliares
   // ----------------------------------------------------------------------

   private void empilharTipoAritmetico() {
      String tipo1 = pilhaTipos.pop();
      String tipo2 = pilhaTipos.pop();
      if ("int64".equals(tipo1) && "int64".equals(tipo2)) {
         pilhaTipos.push("int64");
      } else {
         pilhaTipos.push("float64");
      }
   }

   private boolean ehNumerico(String tipo) {
      return "int64".equals(tipo) || "float64".equals(tipo);
   }

   private String novoRotulo() {
      contadorRotulos++;
      return "L" + contadorRotulos;
   }

   /** O tipo é definido pelo prefixo do identificador. */
   private String tipoDoIdentificador(String id) {
      if (id.startsWith("i_")) return "int64";
      if (id.startsWith("f_")) return "float64";
      if (id.startsWith("s_")) return "string";
      return "bool"; // b_
   }

   private String classeDoTipo(String tipo) {
      switch (tipo) {
         case "int64":   return "[mscorlib]System.Int64";
         case "float64": return "[mscorlib]System.Double";
         case "string":  return "[mscorlib]System.String";
         default:        return "[mscorlib]System.Boolean";
      }
   }

   private String ldelem(String tipo) {
      switch (tipo) {
         case "int64":   return "ldelem.i8";
         case "float64": return "ldelem.r8";
         case "string":  return "ldelem.ref";
         default:        return "ldelem.u1";
      }
   }

   private String stelem(String tipo) {
      switch (tipo) {
         case "int64":   return "stelem.i8";
         case "float64": return "stelem.r8";
         case "string":  return "stelem.ref";
         default:        return "stelem.i1";
      }
   }

   public String getCodigoObjeto() {
      return codigoObjeto.toString();
   }
}
