
package uri_1168;
import static java.lang.Math.pow;
    import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static char[] decimais = {'1','2','3','4','5','6','7','8','9','0'};
    static int[] leds = {2,5,5,4,5,6,4,7,6,6};
    public static void main(String[] args) {
        int n = 0;
        n = lerN();
        String v = "";
        int soma = 0;
        for(int i = 0; i < n ; i++){
            v = lerV();           
            char[] ch = v.toCharArray();
            soma = calcularLed(ch);
            System.out.println(soma + " leds");
          soma = 0;
        }
    }
    public static int lerN(){
       int n = 0;
        do{
           n = sc.nextInt();
       }while(n < 1 || n > 1000);
        return n;
    }
    public static String lerV(){
        
        return sc.next();
    }
    public static int calcularLed(char[] ch){
        int soma = 0;
        for(int i = 0; i < ch.length; i++){
            for(int j = 0; j < decimais.length; j++){
                if(ch[i] == decimais[j]){
                    soma += leds[j];
                }
            }
        }
        return soma;
    }
}
