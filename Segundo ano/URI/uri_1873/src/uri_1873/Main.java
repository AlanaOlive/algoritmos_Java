
package uri_1873;
    import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
       int c = 0; 
       c = lerC();
       String saida= "";
       String str1 = "";
       String str2 = "";
       for(int i = 0; i < c; i++){
           str1 = sc.next();
           str2 = sc.next();
           saida = verifVenc(str1, str2);
           System.out.println(saida);
       }
    }
    public static int lerC(){
        return sc.nextInt();
    }
    public static String verifVenc(String str1, String str2){
        String ven ="";
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        if(str1.equals(str2)){
            ven = "empate";}
        else if(str1.equals("tesoura" )&& str2.equals("papel")){
            ven = "rajesh";            
        } 
        else if(str1.equals("papel" )&& str2.equals("pedra")){
            ven ="rajesh";
        } 
        else if(str1.equals("pedra" )&& str2.equals("lagarto")){
            ven ="rajesh";
        } 
        else if(str1.equals("lagarto" )&& str2.equals("spock")){
            ven ="rajesh";            
        } 
        else if(str1.equals("spock" )&& str2.equals("tesoura")){
            ven ="rajesh";
        }
        else if(str1.equals("tesoura" )&& str2.equals("lagarto")){
            ven ="rajesh";
        } 
       else if(str1.equals("lagarto" )&& str2.equals("papel")){
            ven ="rajesh";
        } 
       else if(str1.equals("papel" )&& str2.equals("spok")){
            ven ="rajesh";
        }
       else if(str1.equals("spok" )&& str2.equals("pedra")){
            ven ="rajesh";
        } 
       else if(str1.equals("pedra" )&& str2.equals("tesoura")){
            ven ="rajesh";
        }else{
            ven = "sheldon";
        }
        return ven;
    }
}
