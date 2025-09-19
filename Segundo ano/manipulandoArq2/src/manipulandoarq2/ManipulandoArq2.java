
package manipulandoarq2;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.io.IOException;
public class ManipulandoArq2 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        ArrayList<Produto> aP = new ArrayList();
        HandlerFile arq = new HandlerFile();
        int op = 0;
        while(op != 5){
            op = menu();
            switch(op){
                case 1 : 
                    arq.criarArq();
                    break;
                case 2:
                    Produto p = new Produto();
                    p = cadProd();
                    aP.add(p);
                    arq.write(p, arq.getArquivo());
                    break;
                case 3:
                    aP = arq.read(arq.getArquivo());
                    impr(aP);
                    break;
                case 4:
                    aP = removProd(aP);
                    break;
            }
        }
    }
    public static int menu(){
        int op = 0;
        System.out.println("\tGerenciamento de estoque: ");
        System.out.println("1 - Criar arquivo");
        System.out.println("2 - Cadastrar produto");              
        System.out.println("3 - Listar produtos");  
        System.out.println("4 - Remover produto ");
        System.out.println("5 - Sair");
        op = sc.nextInt();
        return op;
    }
    public static Produto cadProd() {        
        Produto p = new Produto();
        System.out.println("Nome : ");        
        p.setNome(sc.next());
        System.out.println("Código : ");
        p.setCodigo(sc.nextInt());
        System.out.println("Lote : ");
        p.setLote(sc.nextInt());
        System.out.println("Data de validade : ");   
        p.setValidade(sc.next());
        return p;
    }
    public static ArrayList removProd(ArrayList<Produto>prod){
        int cod = 0;
        System.out.println("Informe o código do produto a ser removido");
        cod = sc.nextInt();
        for(int i = 0; i < prod.size(); i ++){
            if(cod == prod.get(i).getCodigo()){
                prod.remove(i);
            }
        }
        System.out.println("Removido com sucesso");
        return prod;
    }
    public static void impr(ArrayList<Produto>p){
        System.out.println(".....\tProdutos em estoque\t....");
        for(int i = 0;i < p.size(); i++){
            System.out.println("Código...: " + p.get(i).getCodigo());
            System.out.println("Nome.....: " + p.get(i).getNome());
            System.out.println("Lote.....: "+ p.get(i).getLote());
            System.out.println("Validade.: " + p.get(i).getValidade() + "\n");
            
        }
    }
}
