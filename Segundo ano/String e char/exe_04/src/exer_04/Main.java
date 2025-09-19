package exer_04;
/*
    Mesmo erro da posição vazia >.>
*/

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String nome = " ";
        nome = ler();
        nome = nome.toUpperCase();
        String[] vet = nome.split(" ");
        String[] iniciais = new String[vet.length];
        iniciais = formatar(vet);
        imprimir(iniciais);
    }

    public static String ler() {
        String s = " ";
        s = sc.nextLine();
        return s;
    }

    public static String[] formatar(String vet[]) {
        String[] aux = new String[vet.length];
        for (int i = 0, j = 0; i < vet.length; i++) {
            if (!"DE".equals(vet[i]) && !"DO".equals(vet[i]) && !"DA".equals(vet[i]) && !"E".equals(vet[i]) && !"DAS".equals(vet[i]) && !"DOS".equals(vet[i]) && !"DI".equals(vet[i]) && !"DU".equals(vet[i])) {
                aux[j] = vet[i].substring(0, 1);
                j++;
            }
        }
        return aux;
    }
    public static void imprimir(String inici[]){
        for(int i = 0; i < inici.length;i++){
                System.out.print(inici[i]);                        
        }
    }
}
