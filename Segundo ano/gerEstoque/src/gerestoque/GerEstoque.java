
package gerestoque;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class GerEstoque {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        
    ArrayList<Produto> prod = new ArrayList<Produto>();
        int op = 0;        
        while(true){
            op = menu();
            switch(op){
                case 1 : 
                    prod.add(cadProd());
                    break;
                case 2 : 
                    listarProd(prod);
                    break;
                case 3 :
                    altDados(prod);
                    System.out.println("\tAlterado com sucesso");
                    break;
                case 4 :
                    pesqEstoque(prod);
                    break;
                case 5 : 
                    removProd(prod);
                    break;
                case 6 :
                    Collections.sort(prod);
                    listarProd(prod);
                    break;
                case 7 :
                    Collections.sort(prod); 
                    int i = 0;
                    int m = 0;
                    int f = prod.size()-1;
                    int cod = 0;
                    System.out.println("Informe o código do produto que deseja encontrar");
                    cod = sc.nextInt();
                    m = pesqRec(prod, i, f, cod);
                    if(m != -1)
                        impr(m, prod);
                    else 
                        System.out.println("Produto não encontrado");
                    break;
            }
        }
    }
    public static int menu(){
        int op = 0;
        System.out.println("\tGerenciamento de estoque: ");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar estoque");
        System.out.println("3 - Alterar dados de um produto");
        System.out.println("4 - Pesquisar produto em estoque");
        System.out.println("5 - Remover produto do estoque");
        System.out.println("6 - Ordenar produtos pelo código");
        System.out.println("7 - Pesquisar de forma recursiva");
        op = sc.nextInt();
        return op;
    }
    public static Produto cadProd(){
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
    public static void listarProd(ArrayList<Produto> pd){
        System.out.println("------------------------");
        System.out.println("\tProdutos em estoque : ");
        for(int i = 0; i < pd.size();i++){
            System.out.println("Nome............: " + pd.get(i).getNome());
            System.out.println("Código..........: " + pd.get(i).getCodigo());
            System.out.println("Lote............: " + pd.get(i).getLote());
            System.out.println("Data de validade: " + pd.get(i).getValidade());
            System.out.println("--------------------------");
        }
    }
    public static ArrayList<Produto> altDados(ArrayList<Produto>prod){
        int cod = 0;
        int op = 0;
        System.out.println("\tInforme o código do produto");
        cod = sc.nextInt();
        System.out.println("Alterar : ");
        System.out.println("1 Nome");
        System.out.println("2 Código");
        System.out.println("3 Lote");
        System.out.println("4 Data de validade");
        op = sc.nextInt();
        System.out.println("Novo dado a ser inserido :");
        for(int i = 0; i < prod.size();i++){
            if(cod == prod.get(i).getCodigo()){
                switch(op){
                    case 1 : prod.get(i).setNome(sc.next());
                        break;
                    case 2 : prod.get(i).setCodigo(sc.nextInt());
                        break;
                    case 3 : prod.get(i).setLote(sc.nextInt());
                        break;
                    case 4 : prod.get(i).setValidade(sc.next());
                        break;
                }
            }
        }
        return prod;
    }
    public static void pesqEstoque(ArrayList<Produto>prod){
        int cod = 0;
        int aux = 0;
        System.out.println("\tInforme o código do produto");
        cod = sc.nextInt();
        for(int i = 0; i < prod.size();i++){
            if(cod == prod.get(i).getCodigo()){
                System.out.println("Nome............: " + prod.get(i).getNome());
                System.out.println("Código..........: " + prod.get(i).getCodigo());
                System.out.println("Lote............: " + prod.get(i).getLote());
                System.out.println("Data de validade: " + prod.get(i).getValidade());
                System.out.println("--------------------------");
                aux = 1;
            }
        }
        if(aux == 0){
            System.out.println("Produto não encontrado");
        }
    }
    public static void removProd(ArrayList<Produto>prod){
        int cod = 0;
        System.out.println("Informe o código do produto a ser removido");
        cod = sc.nextInt();
        for(int i = 0; i < prod.size(); i ++){
            if(cod == prod.get(i).getCodigo()){
                prod.remove(i);
            }
        }
        System.out.println("Removido com sucesso");
    }
    public static int pesqRec(ArrayList<Produto> p, int i, int f, int cod){
        int m = 0;        
        if(i <= f){
            m = (i + f)/2;
            if(cod == p.get(m).getCodigo()){
                return m;
            }else if(cod < p.get(m).getCodigo()){
                return pesqRec(p,f, m - 1,cod);
            }else{
                return pesqRec(p, i, m + 1, cod);
            }
        }        
        else return -1;                
    }
    public static void impr(int m, ArrayList<Produto>p){
        System.out.println("\tProduto encontrado");
        System.out.println("Nome............: " + p.get(m).getNome());
        System.out.println("Código..........: " + p.get(m).getCodigo());
        System.out.println("Lote............: " + p.get(m).getLote());
        System.out.println("Data de validade: " + p.get(m).getValidade());
        System.out.println("--------------------------");
    }
}
