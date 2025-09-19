package atv22_hashaberto;

import java.util.Scanner;
import java.util.Hashtable;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Produto p = new Produto();
        Hashtable<Integer, Produto> produtos = new Hashtable<Integer, Produto>();
        while (true) {
            int n = 0;
            menu();
            n = sc.nextInt();
            switch (n) {
                case 1:
                    p = cadP();
                    produtos.put(p.hashCode(), p);
                    break;
                case 2:
                    pesq(produtos);
                    break;
                case 3:
                    produtos = removProd(produtos);
                    break;
            }
        }

    }

    public static void menu() {
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Remover");

    }

    public static Produto cadP() {
        Produto p = new Produto();
        System.out.println("\tProduto  ");
        System.out.println("ID : ");
        p.setID(sc.nextInt());
        System.out.println("Nome :");
        p.setNome(sc.next());
        System.out.println("Quantidade : ");
        p.setQTD(sc.nextInt());
        return p;
    }

    public static Hashtable removProd(Hashtable p) {
        Produto id = new Produto();
        System.out.println("ID do produto a ser removido :");
        id.setID(sc.nextInt());
        for (int i = 0; i < p.size(); i++) {
            if (p.containsKey(id.hashCode())) {
                p.remove(i);
            }
        }
        System.out.println("\tProduto removido com sucesso ! ");

        return p;
    }

    public static void pesq(Hashtable p) {
        Produto id = new Produto();
        System.out.println("ID do produto a ser encontrado");
        id.setID(sc.nextInt());
        for (int i = 0; i < p.size(); i++) {
            if (p.containsKey(id.hashCode())) {
                System.out.println(p.get(id.hashCode()));
            } else {
                System.out.println("Produto não encontrado");
            }
        }

    }
}
