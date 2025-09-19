package exe_01;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String nome = " ";

    public static void main(String[] args) {
        nome = ler();
        String[] a = nome.split(" ");
        formatar(a);

    }

    public static String ler() {
        String n = " ";
        n = sc.nextLine();
        return n;
    }

    public static void formatar(String a[]) {
        String aux1 = " ";
        String aux2 = " ";
        for (int i = 0; i < a.length; i++) {
            if (!"de".equals(a[i]) && !"do".equals(a[i]) && !"da".equals(a[i]) && !"e".equals(a[i]) && !"das".equals(a[i]) && !"dos".equals(a[i])) {
                aux1 = a[i].substring(0,1).toUpperCase();
                aux2 = a[i].substring(1).toLowerCase();
                a[i] = aux1 + aux2;
            }
        }
        imprimir(a);
    }
    public static void imprimir(String[] a){
        for(int i = 0; i < a.length;i++){
            System.out.print(a[i] +" ");
        }
    }
}
