package exe002file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;

/**
 *
 * @author odams
 */
public class Exe002File {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) throws IOException {

        LinkedList<String> listaAlunos = new LinkedList<>();

        for (int i = 0; i < 3; i++) {
            listaAlunos = lerAlunos(listaAlunos);
        }                

        //listarAlunos(listaAlunos);
                
        System.out.println("Criando arquivo em /home/odams/Public/arquivo.txt");
        File arquivo = new File("E:\\Algoritmos e estruturas de dados\\Segundo ano\\Exemplos\\Exe002File\\arquivo.txt");

        if (!arquivo.exists()) {
            //cria um arquivo (vazio)
            arquivo.createNewFile();
        }

        FileWriter fw = new FileWriter(arquivo, true);
        BufferedWriter bw = new BufferedWriter(fw);

        System.out.println("Escrevendo no arquivo em /home/odams/Public/arquivo.txt");
//        for (String listaAluno : listaAlunos) {
//            System.out.println(listaAluno);
//            bw.write(listaAluno);
//            bw.newLine();
//        }
            bw.write(33);

        bw.close();
        fw.close();

        
        
        System.out.println("Lendo do arquivo em /home/odams/Public/arquivo.txt");
        FileReader fr = new FileReader(arquivo);
        BufferedReader br = new BufferedReader(fr);

        //enquanto houver mais linhas
        while (br.ready()) {

            //lê a proxima linha
            String linha = br.readLine();

            //faz algo com a linha
            System.out.println(linha);
        }
        br.close();
        fr.close();

    }

    public static LinkedList lerAlunos(LinkedList<String> listaAlunos) {

        System.out.println("Nome:");
        listaAlunos.add(LER.nextLine()); // Ler e add aluno na lista        

        return listaAlunos;
    }

    public static void listarAlunos(LinkedList<String> listaAlunos) {

        System.out.println("...::: Lista de Alunos :::...");
        for (String listaAluno : listaAlunos) {
            System.out.println(listaAluno);
        }
    }
}
