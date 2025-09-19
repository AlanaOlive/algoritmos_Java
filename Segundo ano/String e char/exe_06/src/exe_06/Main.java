
package exe_06;

import java.util.Scanner;


public class Main {

    static Scanner sc = new Scanner(System.in);
    static int a = 0;
    static int e = 0;
    static int i = 0;
    static int o = 0;
    static int u = 0;
    public static void main(String[] args) {
        String entrada = " ";
        entrada = ler();
        char [] cad = entrada.toCharArray();
        
        contarVog(cad);
        imprimirA(a);
        imprimirE(e);
        imprimirI(i);
        imprimirO(o);
        imprimirU(u);
    }
    public static String ler(){
        String str = "";
        str = sc.nextLine();
        return str;
    }
    public static void contarVog(char [] cad){
        for(int i = 0; i < cad.length; i++){
            switch(cad[i]){
                case 'a':{
                    a++;
                    break;
                }
                case 'e' :{
                    e++;
                    break;
                }
                case 'i' : {
                    i++;
                    break;
                }
                case 'o' :{
                    o++;
                    break;
                }
                case 'u':{
                    u++;
                    break;
                }
            }                            
        }
        
    }
    public static void imprimirA(int a){
        System.out.print("a : ");
        for(int i = 0; i < a;i++){
            System.out.print("*");
        }
        System.out.println("(" + a + ")");
    }
    public static void imprimirE(int e){
        System.out.print("e : ");
        for(int i = 0; i < e;i++){
            System.out.print("*");
        }
        System.out.println("(" + e + ")");
    }
    public static void imprimirI(int i){
        System.out.print("i : ");
        for(int j = 0; j < i;j++){
            System.out.print("*");
        }
        System.out.println("(" + i + ")");
    }
    public static void imprimirO(int o){
        System.out.print("o : ");
        for(int i = 0; i < o;i++){
            System.out.print("*");
        }
        System.out.println("(" + o + ")");
    }
    public static void imprimirU(int u){
        System.out.print("u : ");
        for(int i = 0; i < u;i++){
            System.out.print("*");
        }
        System.out.println("(" + u + ")");
    }
}
