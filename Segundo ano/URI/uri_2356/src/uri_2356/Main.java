package uri_2356;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (sc.hasNext()) {
            String dna = " ";
            String alfa = " ";

            String res = "Resistente";
            String nres = "Nao resistente";

            dna = sc.next();
            alfa = sc.next();

            if (dna.contains(alfa)) {
                System.out.println(res);
            } else {
                System.out.println(nres);
            }
        }

    }

}
