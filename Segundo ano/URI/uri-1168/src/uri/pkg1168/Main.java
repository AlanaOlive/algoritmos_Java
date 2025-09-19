package uri.pkg1168;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN();
        String v = "";
        int soma = 0;
        for (int i = 0; i < n; i++) {
            v = lerV();
            String[] str = v.split("");
            soma = calcularLeds(str);
            System.out.println(soma + " leds");
            soma = 0;
        }

        sc.close();
    }

    public static int lerN() {
        int n = 0;
        do {
            n = sc.nextInt();
        } while (n < 1 || n > 1000);
        return n;
    }

    public static String lerV() {
        return sc.next();
    }

    public static int calcularLeds(String[] str) {
        int soma = 0;
        for (int i = 0; i < str.length; i++) {
            switch (str[i]) {
                case "1":
                    soma += 2;
                    break;
                case "2":
                    soma += 5;
                    break;
                case "3":
                    soma += 5;
                    break;
                case "4":
                    soma += 4;
                    break;
                case "5":
                    soma += 5;
                    break;
                case "6":
                    soma += 6;
                    break;
                case "7":
                    soma += 3;
                    break;
                case "8":
                    soma += 7;
                    break;
                case "9":
                    soma += 6;
                    break;
                case "0":
                    soma += 6;
                    break;
            }
        }
        return soma;
    }
}
