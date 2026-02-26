import java.util.*;  // importacao de todos os modulos da biblioteca util
import java.time.*; // importacao de todos os modulos da biblioteca time


public class Variavel {
    public static void main(String[]args) { // declaration for metod execut main or superclass
        int horaAtual = LocalDateTime.now().getHour(); // declaracao de variavel horaAtual que vai receber em numero inteiro o resultado da chamada do metodo getHout
        // shift + alt + seta para baixo ou para cima pra copiar a linha respectiva
        System.out.println(horaAtual);//impressao da variavel horaAtual no terminal da saida do sistema
    }    // finish metod execut main     
} // finish class variavel
