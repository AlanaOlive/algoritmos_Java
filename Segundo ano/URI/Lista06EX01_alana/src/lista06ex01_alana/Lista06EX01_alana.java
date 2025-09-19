package lista06ex01_alana;

import java.util.Scanner;

public class Lista06EX01_alana {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
    //Operação a)
        OpA c;
        c = new OpA();
        System.out.println("Informe 5 cores");
        for (int i = 0; i < 5; i++) {
            c.scCores();
        }
        System.out.println(c);
        System.out.println("");
    //Operaçao b)
        OpB lmentos = new OpB();
        System.out.println("Informe 3 elementos da tabela periodicakkk");
        for (int i = 0; i < 3; i++) {
            lmentos.scan();
        }
        lmentos.add();
        System.out.println(lmentos);
        System.out.println("");
    //Operação c)
        OpC cidades = new OpC();
        System.out.println("Informe 4 cidades ");
        for (int i = 0; i < 4; i++) {
            cidades.scan();
        }
        cidades.remove();
        System.out.println(cidades);
        System.out.println("");
    //Operação d)
        OpD aed = new OpD();
        aed.adc();
        aed.reverse();
        System.out.println(aed);
        System.out.println("");
    //Operação e) 
        OpE nmr = new OpE();
        System.out.println("n : ");
        int n = 0;
        n = sc.nextInt();
        System.out.println("Informe uma sequencia de N numeros inteiros ");
        for (int i = 0; i < n; i++) {
            nmr.add();
        }

        nmr.encM();
        System.out.println(nmr);
        System.out.println("");
    //Operação f)
        OpF m = new OpF();
        int x = 0;
        System.out.println("x : ");
        x = sc.nextInt();
        System.out.println("Informe a sequencia de X numeros");
        for (int i = 0; i < x; i++) {
            m.add();
        }
        m.calc();
        System.out.println(m);

    }

}
