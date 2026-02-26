import java.util.*; 
import java.time.*; 


public class Variavel2{
    public static void main(String[]args) { 
        
        int horaAtual = LocalDateTime.now().getHour(); 
        int minutoAtual = LocalDateTime.now().getMinute();
        int segundoAtual = LocalDateTime.now().getSecond();
        System.out.println("Exatamente: " + horaAtual + "h:" + minutoAtual + "m:" + segundoAtual + "s");
    }       
} 
