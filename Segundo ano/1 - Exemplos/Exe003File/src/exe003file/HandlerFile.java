/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exe003file;

import static exe003file.SystemABook.LER;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;

/**
 *
 * @author odams
 */
public class HandlerFile {

    private File arquivo;

    public HandlerFile(File arquivo) {
        this.arquivo = arquivo;
    }

    public HandlerFile() {
        this.arquivo = null;
    }

    public File getArquivo() {
        return arquivo;
    }

    public void setArquivo(File arquivo) {
        this.arquivo = arquivo;
    }

    public File criarArquivo() throws IOException {

        String nomeArquivo = " ";

        System.out.println("Digite o nome do arquivo: ");
        nomeArquivo = LER.next();

        System.out.println("Criando arquivo em /home/odams/Public/" + nomeArquivo + ".txt");

        arquivo = new File("/home/odams/Public/" + nomeArquivo + ".txt");

        if (!arquivo.exists()) {
            //cria um arquivo (vazio)
            arquivo.createNewFile();
        }
        return arquivo;
    }

    public void escreverArquivo(File arquivo, Livro livro) throws IOException {

        FileWriter fw = new FileWriter(arquivo, true);
        BufferedWriter bw = new BufferedWriter(fw);

        System.out.println("Escrevendo no arquivo em /home/odams/Public/" + arquivo.getName());

        String s = livro.getIsbn() + ";" + livro.getTitulo() + ";" + livro.getAno() + ";" + livro.getEdicao();

        bw.write(s);
        bw.newLine();

        bw.close();
        fw.close();
    }

    public LinkedList<Livro> lerArquivo(File arquivo) throws FileNotFoundException, IOException {

        System.out.println("Lendo do arquivo em /home/odams/Public/" + arquivo.getName());

        FileReader fr = new FileReader(arquivo);
        BufferedReader br = new BufferedReader(fr);

        LinkedList<Livro> listaLivros = new LinkedList<>();

        //enquanto houver mais linhas
        while (br.ready()) {

            //lê a proxima linha
            String linha = br.readLine();

            String[] s = linha.split(";");

            Livro livro = new Livro();

            livro.setIsbn(Integer.parseInt(s[0]));
            livro.setTitulo(s[1]);
            livro.setAno(Integer.parseInt(s[2]));
            livro.setEdicao(Integer.parseInt(s[3]));

            listaLivros.add(livro);
        }

        br.close();
        fr.close();

        return listaLivros;
    }

}
