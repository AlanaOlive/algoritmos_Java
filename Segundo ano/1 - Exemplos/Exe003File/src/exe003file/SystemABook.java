package exe003file;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;

/**
 *
 * @author odams
 */
public class SystemABook {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) throws IOException {

        int op = 0;
        //int res = 0;

        LinkedList<Livro> listaLivros = new LinkedList<>();

        HandlerFile arquivo = new HandlerFile();

        //arquivo.escreverArquivo(arquivo.getArquivo(), listaLivros);
        while (true) {

            op = menu(op);

            switch (op) {
                case 1: // Criar arquivo

                    arquivo.criarArquivo();
                    break;

                case 2: // Cadastrar Livro, add na lista e gravado o arquivo

                    Livro livro = new Livro();
                    livro = cadastrarLivro();
                    listaLivros.add(livro);

                    arquivo.escreverArquivo(arquivo.getArquivo(), livro);

                    break;

                case 3: // Ler do arquivo, carregar na lista e imprimir

                    listaLivros = arquivo.lerArquivo(arquivo.getArquivo());
                    listarLivros(listaLivros);
                    break;

                // IMPLEMENTAR AS DEMAIS FUNCIONALIDADES...
                    
                case 0:

                    System.out.println("Saindo do programa....");
                    break;
            }

            if (op == 0) {
                break;
            }
        }
    }

    public static int menu(int op) {

        System.out.println("\n...::: System aBook :::...\n"
                + "\nGerenciar Livro");

        System.out.println("1 - Criar arquivo");
        System.out.println("2 - Cadastrar (Salvar no arquivo)");
        System.out.println("3 - Listar (Carregar do arquivo)");
        System.out.println("4 - Remover (Remover e atualizar do arquivo)");
        System.out.println("5 - Editar (Editar e atualizar o arquivo)");
        System.out.println("6 - Ordenar (Ordena e salva no arquivo)");
        System.out.println("7 - Pesquisar (Pesquisa Binária Recursiva)");
        System.out.println("0 - Sair");

        op = LER.nextInt();

        return op;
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

        System.out.println(livro.toString());

        return livro;
    }

    public static void listarLivros(LinkedList<Livro> listaLivro) {

        System.out.println("Lista de livros....");
        for (int i = 0; i < listaLivro.size(); i++) {
            System.out.println("\tISBN: " + listaLivro.get(i).getIsbn());
            System.out.println("\tTítulo: " + listaLivro.get(i).getTitulo());
            System.out.println("\tEdição: " + listaLivro.get(i).getEdicao());
            System.out.println("\tAno: " + listaLivro.get(i).getAno() + "\n");
        }
    }

}
