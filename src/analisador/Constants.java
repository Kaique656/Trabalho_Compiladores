package analisador;

public interface Constants extends ScannerConstants, ParserConstants
{
    int EPSILON  = 0;
    int DOLLAR   = 1;

    int t_pr = 2;
    int t_id_int = 3;
    int t_id_float = 4;
    int t_id_string = 5;
    int t_id_bool = 6;
    int t_int = 7;
    int t_float = 8;
    int t_string = 9;
    int t_TOKEN_10 = 10; //"="
    int t_TOKEN_11 = 11; //"("
    int t_TOKEN_12 = 12; //")"
    int t_TOKEN_13 = 13; //","
    int t_TOKEN_14 = 14; //"{"
    int t_TOKEN_15 = 15; //"}"
    int t_TOKEN_16 = 16; //"["
    int t_TOKEN_17 = 17; //"]"
    int t_TOKEN_18 = 18; //"<-"
    int t_TOKEN_19 = 19; //"<>"
    int t_TOKEN_20 = 20; //"<"
    int t_TOKEN_21 = 21; //">"
    int t_TOKEN_22 = 22; //"+"
    int t_TOKEN_23 = 23; //"-"
    int t_TOKEN_24 = 24; //"*"
    int t_TOKEN_25 = 25; //"/"
    int t_pr_module = 26;
    int t_pr_in = 27;
    int t_pr_out = 28;
    int t_pr_if = 29;
    int t_pr_while = 30;
    int t_pr_isFalseDo = 31;
    int t_pr_isTrueDo = 32;
    int t_pr_and = 33;
    int t_pr_or = 34;
    int t_pr_true = 35;
    int t_pr_false = 36;
    int t_pr_not = 37;

}
