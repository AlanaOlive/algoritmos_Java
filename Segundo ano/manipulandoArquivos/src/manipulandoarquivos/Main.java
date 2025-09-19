package manipulandoarquivos;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class Main {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        ArrayList<Produto> prod = new ArrayList();                                
        int op = 0;
        while(op != 8){
            op = menu();
            switch(op){
                case 1 : 
                    prod.add(cadProd());     
                    arquivo = escrArq(prod, arquivo);                    
                    break;
                case 2 : 
                    //listarProd(prod);
                    readArq(arquivo);
                    break;
                case 3 :
                    altDados(prod);
                    System.out.println("\tAlterado com sucesso");
                    break;
                case 4 :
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
                case 5 : 
                    removProd(prod);
                    break;
                case 6 :
                    Collections.sort(prod);
                    listarProd(prod);                    
                    break; 
                case 7:
                    arquivo.delete();
                    System.out.println("\tArquivo zerado com sucesso");
                    break;
                default: 
                    break;
            }
        }
        sc.close();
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
        System.out.println("7 - Remover todos os produtos do arquivo");
        System.out.println("8 - Sair");
        op = sc.nextInt();
        return op;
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
