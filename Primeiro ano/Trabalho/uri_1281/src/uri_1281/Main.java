package uri_1281;

import java.util.Scanner;

public class Main {


    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int QTDIdaFeira = 0;
        QTDIdaFeira = lerQTD(QTDIdaFeira);
        verificarProdutos(QTDIdaFeira);
    }

    public static int lerQTD(int val) {
        val = LER.nextInt();
        return val;
    }

    public static float lerPrecos(float p) {
        p = LER.nextFloat();
        return p;
    }

    public static String lerProdutos(String produto) {
        produto = LER.next();
        return produto;
    }

    public static void verificarProdutos(int QTDIdaFeira) {

        float preco = 0f;
        int QTDprodutosCompra = 0;
        String produto = " ";
        int i2 = 0;
        do {
            int prodDisp = 0;
            prodDisp = lerQTD(prodDisp);
            String vetor1[] = new String[prodDisp];
            float vetorPreco[] = new float[prodDisp];
            float total = 0f;
            for (int i = 0; i < prodDisp; i++) {
                produto = lerProdutos(produto);
                preco = lerPrecos(preco);
                vetor1[i] = produto;
                vetorPreco[i] = preco;
            }

            QTDprodutosCompra = lerQTD(QTDprodutosCompra);

            String produtosComprados[] = new String[QTDprodutosCompra];
            int x[] = new int[QTDprodutosCompra];
             int aux = 0;             
            for (int i = 0; i < x.length; i++) {
                produtosComprados[i] = LER.next();
                x[i] = LER.nextInt();                
            }
            for(int i = 0; i < vetor1.length;){
                if (produtosComprados[i].equals(vetor1[aux])) {                    
                     total = calcularTotal(i, vetorPreco, x, aux);
                     i++;
                     
                   }else{
                    aux++;
                }
            }
           
            imprimir(total);
            i2++;
        } while (i2 < QTDIdaFeira);
    }

    public static float calcularTotal(int i, float vetorPreco[], int x[], int aux) {
        float total = 0f;                                
         total += (vetorPreco[i] * x[aux]);            
        return total;
    }

    public static void imprimir(float total) {
        System.out.format("%.2f\n", total);
    }
}
