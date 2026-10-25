package analisador;

public interface ParserConstants
{
    int START_SYMBOL = 38;

    int FIRST_NON_TERMINAL    = 38;
    int FIRST_SEMANTIC_ACTION = 75;

    int[][] PARSER_TABLE =
    {
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,  0, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 41, 41, 41, 41, -1, -1, -1, -1, -1, -1, -1, 40, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1,  1,  1,  1,  1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 42, 42, 42, 42, 42, 42, 42, -1, 42, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 42, 42, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 42, 42, 42 },
        { -1, -1, 13, 13, 13, 13, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1,  8,  8,  8,  8, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 17, 17, 17, 17, 17, 17, 17, -1, 17, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 17, 17, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 17, 17, 17 },
        { -1, -1, 32, 32, 32, 32, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 32, 32, 32, 32, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 25, 25, 25, 25, -1, -1, -1, -1, -1, -1, -1, -1, 25, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 25, 25, 25, 25, 26, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 27, 27, 27, 27, -1, -1, -1, -1, -1, -1, -1, -1, 27, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 27, 27, 27, 27, -1, 28, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 29, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1,  4,  5,  6,  7, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 11, 11, 11, 11, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 12, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 16, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 20, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 23, 23, -1, -1, 24, -1, 23, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 35, 35, 35, 35, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, 37, 38, 39, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,  9,  9, -1, 10, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 43, 43, 43, 43, -1, -1, -1, -1, -1, 43, 43, -1, 43, -1, 43, -1, -1, -1, -1, -1, -1, -1, -1, -1, 43, 43, 43, 43, -1, -1, 44, 45, -1, -1, -1 },
        { -1, -1, 46, 46, 46, 46, 46, 46, 46, -1, 46, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 46, 46, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 47, 48, 49 },
        { -1, -1, 50, 50, 50, 50, 50, 50, 50, -1, 50, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 50, 50, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 51, 51, 51, 51, -1, -1, -1, 52, -1, 51, 51, -1, 51, -1, 51, -1, 52, 52, 52, -1, -1, -1, -1, -1, 51, 51, 51, 51, -1, -1, 51, 51, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, 53, -1, -1, -1, -1, -1, -1, -1, -1, 54, 55, 56, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 57, 57, 57, 57, 57, 57, 57, -1, 57, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 57, 57, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 58, 58, 58, 58, -1, -1, -1, 58, -1, 58, 58, -1, 58, -1, 58, -1, 58, 58, 58, 59, 60, -1, -1, -1, 58, 58, 58, 58, -1, -1, 58, 58, -1, -1, -1 },
        { -1, -1, 61, 61, 61, 61, 61, 61, 61, -1, 61, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 61, 61, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 62, 62, 62, 62, -1, -1, -1, 62, -1, 62, 62, -1, 62, -1, 62, -1, 62, 62, 62, 62, 62, 63, 64, -1, 62, 62, 62, 62, -1, -1, 62, 62, -1, -1, -1 },
        { -1, -1, 65, 65, 65, 65, 66, 67, 68, -1, 69, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 70, 71, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 72, 73, 74, 75, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, 76, 76, 76, 76, -1, -1, -1, 76, -1, 76, 76, -1, 76, 77, 76, -1, 76, 76, 76, 76, 76, 76, 76, -1, 76, 76, 76, 76, -1, -1, 76, 76, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,  3,  2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 18, 19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 22, 21, -1, -1, -1, -1, -1 },
        { -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 31, 30, -1, -1, -1, -1, -1 },
        { -1, -1, 34, 34, 34, 34, -1, -1, -1, -1, -1, -1, -1, -1, 33, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 34, 34, 34, 34, -1, -1, -1, -1, -1, -1, -1 }
    };

    int[][] PRODUCTIONS = 
    {
        { 26, 39, 14, 45, 15 },
        { 43, 69 },
        {  0 },
        { 13, 40 },
        {  3 },
        {  4 },
        {  5 },
        {  6 },
        { 49, 56 },
        {  0 },
        { 16,  7, 17 },
        { 49, 54, 18, 41 },
        { 27, 11, 42, 12 },
        { 49, 54, 70 },
        {  0 },
        { 13, 42 },
        { 28, 11, 44, 12 },
        { 41, 71 },
        {  0 },
        { 13, 44 },
        { 29, 11, 41, 12, 72 },
        { 32, 14, 45, 15, 46 },
        { 31, 14, 45, 15, 47 },
        {  0 },
        { 16, 41, 17 },
        {  0 },
        { 31, 14, 45, 15 },
        {  0 },
        { 32, 14, 45, 15 },
        { 30, 11, 41, 12, 73 },
        { 32, 14, 45, 15 },
        { 31, 14, 45, 15 },
        { 55, 74 },
        {  0 },
        { 45 },
        { 50 },
        { 51 },
        { 52 },
        { 53 },
        { 48 },
        {  0 },
        { 40 },
        { 58, 57 },
        {  0 },
        { 33, 58, 57 },
        { 34, 58, 57 },
        { 59 },
        { 35 },
        { 36 },
        { 37, 58 },
        { 62, 60 },
        {  0 },
        { 61, 62 },
        { 10 },
        { 19 },
        { 20 },
        { 21 },
        { 64, 63 },
        {  0 },
        { 22, 64, 63 },
        { 23, 64, 63 },
        { 66, 65 },
        {  0 },
        { 24, 66, 65 },
        { 25, 66, 65 },
        { 67, 68 },
        {  7 },
        {  8 },
        {  9 },
        { 11, 41, 12 },
        { 22, 66 },
        { 23, 66 },
        {  3 },
        {  4 },
        {  5 },
        {  6 },
        {  0 },
        { 16, 41, 17 }
    };

    String[] PARSER_ERROR =
    {
        "",
        "esperado EOF",                                       // "Era esperado fim de programa"
        "esperado pr",                                        // "Era esperado pr"
        "esperado identificador",                             // "Era esperado id_int"
        "esperado identificador",                             // "Era esperado id_float"
        "esperado identificador",                             // "Era esperado id_string"
        "esperado identificador",                             // "Era esperado id_bool"
        "esperado constante_int",                             // "Era esperado int"
        "esperado constante_float",                           // "Era esperado float"
        "esperado constante_string",                          // "Era esperado string"
        "esperado =",                                         // "Era esperado \"=\""
        "esperado (",                                         // "Era esperado \"(\""
        "esperado )",                                         // "Era esperado \")\""
        "esperado ,",                                         // "Era esperado \",\""
        "esperado {",                                         // "Era esperado \"{\""
        "esperado }",                                         // "Era esperado \"}\""
        "esperado [",                                         // "Era esperado \"[\""
        "esperado ]",                                         // "Era esperado \"]\""
        "esperado <-",                                        // "Era esperado \"<-\""
        "esperado <>",                                        // "Era esperado \"<>\""
        "esperado <",                                         // "Era esperado \"<\""
        "esperado >",                                         // "Era esperado \">\""
        "esperado +",                                         // "Era esperado \"+\""
        "esperado -",                                         // "Era esperado \"-\""
        "esperado *",                                         // "Era esperado \"*\""
        "esperado /",                                         // "Era esperado \"/\""
        "esperado module",                                    // "Era esperado pr_module"
        "esperado in",                                        // "Era esperado pr_in"
        "esperado out",                                       // "Era esperado pr_out"
        "esperado if",                                        // "Era esperado pr_if"
        "esperado while",                                     // "Era esperado pr_while"
        "esperado isFalseDo",                                 // "Era esperado pr_isFalseDo"
        "esperado isTrueDo",                                  // "Era esperado pr_isTrueDo"
        "esperado and",                                       // "Era esperado pr_and"
        "esperado or",                                        // "Era esperado pr_or"
        "esperado true",                                      // "Era esperado pr_true"
        "esperado false",                                     // "Era esperado pr_false"
        "esperado not",                                       // "Era esperado pr_not"
        "esperado module",                                    // "<programa> inválido"
        "esperado identificador {",                           // "<declaracao_variaveis> inválido"
        "esperado identificador",                             // "<lista_v> inválido"
        "esperado expressao",                                 // "<expressao> inválido"
        "esperado identificador",                             // "<lista_id> inválido"
        "esperado identificador",                             // "<identificador> inválido"
        "esperado expressao",                                 // "<lista_exp> inválido"
        "esperado identificador in out if while",             // "<lista_cmd> inválido"
        "esperado identificador } in out if while isFalseDo", // "<opcional_false> inválido"
        "esperado identificador } in out if while isTrueDo",  // "<opcional_true> inválido"
        "esperado while",                                     // "<cmd_repeticao> inválido"
        "esperado identificador",                             // "<selecao_id> inválido"
        "esperado identificador",                             // "<cmd_atribuicao> inválido"
        "esperado in",                                        // "<cmd_entrada> inválido"
        "esperado out",                                       // "<cmd_saida> inválido"
        "esperado if",                                        // "<cmd_selecao> inválido"
        "esperado expressao",                                 // "<opcional_exp> inválido"
        "esperado identificador in out if while",             // "<cmd> inválido"
        "esperado , { [",                                     // "<opcional_int> inválido"
        "esperado expressao",                                 // "<expressao_> inválido"
        "esperado expressao",                                 // "<termo_logico> inválido"
        "esperado expressao",                                 // "<relacional> inválido"
        "esperado expressao",                                 // "<relacional_> inválido"
        "esperado = <> < >",                                  // "<operador_relacional> inválido"
        "esperado expressao",                                 // "<aritmetica> inválido"
        "esperado expressao",                                 // "<aritmetica_> inválido"
        "esperado expressao",                                 // "<termo_aritmetico> inválido"
        "esperado expressao",                                 // "<termo_aritmetico_> inválido"
        "esperado expressao",                                 // "<fator> inválido"
        "esperado identificador",                             // "<identificador_expressao> inválido"
        "esperado expressao",                                 // "<vetor> inválido"
        "esperado , {",                                       // "<lista_v1> inválido"
        "esperado ) ,",                                       // "<lista_id1> inválido"
        "esperado ) ,",                                       // "<lista_exp1> inválido"
        "esperado isFalseDo isTrueDo",                        // "<cmd_selecao1> inválido"
        "esperado isFalseDo isTrueDo",                        // "<cmd_repeticao1> inválido"
        "esperado identificador } in out if while"            // "<lista_cmd1> inválido"
    };
}
