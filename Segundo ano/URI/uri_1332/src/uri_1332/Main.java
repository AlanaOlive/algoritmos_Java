package uri_1332;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN();
        for (int i = 0; i < n; i++) {
            String str = " ";
            str = sc.next();
            String vlr = "";
            vlr = verificar(str);
            System.out.println(vlr);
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

    public static String verificar(String str) {
        String x = "";
        if (str.length() == 5) {
            x = "3";
        } else if (str.equals("one")) {
            x = "1";
        } else if (str.equals("two")) {
            x = "2";
        } else if (str.startsWith("t")){
            x = "2";
        } else if (str.startsWith("o")) {
            x = "1";
        }
        return x;
    }
}
