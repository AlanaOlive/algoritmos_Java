import java.util.*;

class ManipulacaoHashTable {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String args[]) {

        Livro livro = new Livro();

        Hashtable <Integer, Livro> hashTableLivros = new Hashtable<Integer, Livro>();

        for (int i = 0; i < 3; i++) {

            livro = cadastrarLivro();

            hashTableLivros.put(livro.hashCode(), livro);
            
            System.out.println(hashTableLivros); 
        }        
    }

    public static Livro cadastrarLivro() {

        Livro livro = new Livro();

        System.out.println("...::: Cadastrar Livro:::...");

        System.out.println("ISBN:");
        livro.setIsbn(LER.nextInt());
        LER.nextLine();

        System.out.println("Título:");
        livro.setTitulo(LER.nextLine());

        System.out.println("Edição:");
        livro.setEdicao(LER.nextInt());

        System.out.println("Ano:");
        livro.setAno(LER.nextInt());

        return livro;
    }
}
