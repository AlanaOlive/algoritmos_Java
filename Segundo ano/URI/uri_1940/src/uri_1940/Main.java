package uri_1940;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int j = 0;
        int r = 0;
        int vencedor = 0;
        ArrayList<Integer> aL = new ArrayList<Integer>();
        j = sc.nextInt();
        r = sc.nextInt();
        aL = scList(aL, j, r);
        vencedor = verif(aL, j, r);
        System.out.println(vencedor);
    }
    static ArrayList scList(ArrayList<Integer> aL, int j, int r) {
        for (int i = 0; i < j * r; i++) {
            aL.add(sc.nextInt());
        }
        return aL;
    }
    static int verif(ArrayList<Integer> aL, int j, int r) {
        int vencedor = 0;
        int posicao = 0;
        int soma = 0;
        int aux = 0;
        for (int i = 0; i < j; i++) {
            for (int k = i; k < aL.size(); k += j) {
                aux += aL.get(k);                
            }
            if (aux >= soma) {
                soma = aux;
                posicao = i;
                aux = 0;
            }else{
                aux = 0;
            }            
        }
        vencedor = posicao + 1;
        return vencedor;
    }
}
