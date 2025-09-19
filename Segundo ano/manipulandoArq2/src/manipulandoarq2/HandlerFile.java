
package manipulandoarq2;
import java.io.File;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
public class HandlerFile {
   static Scanner sc = new Scanner(System.in);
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
   
    public File criarArq() throws IOException{
        String nome = "";
        System.out.println("Inserir nome do arquivo  : ");
        nome = sc.next();
        arquivo = new File("D:\\Algoritmos e estruturas de dados\\Segundo ano\\manipulandoArquivos\\" + nome + ".txt" );
        if(!arquivo.exists()){
            arquivo.createNewFile();
        }
        return arquivo;
    }
    public void write(Produto p, File arq) throws IOException{
        FileWriter fw = new FileWriter(arq, true);
        BufferedWriter bw = new BufferedWriter(fw);
        String str = p.getCodigo() + ";" + p.getNome() + ";" + p.getValidade() + ";" + p.getLote();
        bw.write(str);
        bw.newLine();
        bw.close();
        fw.close();
    }
    public ArrayList<Produto> read(File arq) throws IOException, FileNotFoundException{
        FileReader fr = new FileReader(arq);
        BufferedReader br = new BufferedReader(fr);
        ArrayList<Produto> aP = new ArrayList();
        while(br.ready()){
            String lin = br.readLine();
            String[] s = lin.split(";");
            Produto p = new Produto();
            p.setCodigo(Integer.parseInt(s[0]));
            p.setNome(s[1]);
            p.setValidade(s[2]);
            p.setLote(Integer.parseInt(s[3]));
            aP.add(p);
            
        }
        return aP;
    }
}
