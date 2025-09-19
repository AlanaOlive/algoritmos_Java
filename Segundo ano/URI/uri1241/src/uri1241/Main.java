
package uri1241;
    import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        for(int i = 0; i < n;i++){
            String a = " ";
            String b = " ";
            a = lerS();
            b = lerS();
            String resp = " ";
            resp = verificar(a,b);
            System.out.println(resp);
        }
        sc.close();
    }
    public static String lerS(){
        return sc.next();
    }
    public static String verificar(String a, String b){
        String str = " ";
        if(a.equals(b)){
            str = "encaixa";
        }else if(a.length() > b.length()){
            if(a.endsWith(b)){
                str = "encaixa";
            }else{
            str = "nao encaixa";
        }
        }else{
            str = "nao encaixa";
        }
        return str;
    }
}
