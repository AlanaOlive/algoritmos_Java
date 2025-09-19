package exe001file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author odams
 */
public class Exe001File {

    public static void main(String[] args) throws IOException {

        File arquivo = new File("/home/odams/Public/arquivo.txt"); // instanciar obj File
        
        if(!arquivo.exists()){
            // criar um arquivo vazio
            arquivo.createNewFile();
        }
        
        // Escrita no arquivo
        FileWriter fw = new FileWriter(arquivo, true);
        BufferedWriter bw = new BufferedWriter(fw);
        
        bw.write("Hoje tem aula de AED II - Assunto manipulação de arquivos!");
        bw.newLine();
        
        bw.close();
        fw.close();
        
        // Leitura do arquivo
        FileReader fr = new FileReader(arquivo);
        BufferedReader br = new BufferedReader(fr);
        
        // enquanto tiver linha 
        while(br.ready()){
            
            // lê a próxima linha
            String linha = br.readLine();
            
            System.out.println(linha);
            
        }
        
        br.close();
        fr.close();
    }
}
