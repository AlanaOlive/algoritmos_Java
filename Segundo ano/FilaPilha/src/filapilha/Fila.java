
package filapilha;
import java.util.LinkedList;
public class Fila {
    LinkedList<Livro> fila = new LinkedList();
    public LinkedList isEmpty(){
        boolean boo;
        if(fila.isEmpty()){
            boo = true;
            System.out.println("Não há objetos a serem removidos da fila");
        }else{           
        fila.removeFirst();            
        }
        return fila;
    }
    public LinkedList<Livro> enfileirar(Livro l){
        fila.addLast(l);
        return fila;
    }  
    public void mostrar(){
        for(int i = 0; i < fila.size();i++){            
            System.out.println("ID......: " + fila.get(i).getId());
            System.out.println("Titulo..: "+ fila.get(i).getTitulo());
            System.out.println("Autor...: " + fila.get(i).getAutor());
            System.out.format("Valor(R$): %.2f" , fila.get(i).getValor() );
            System.out.println(" ");
            System.out.println("\t-------------");
        }
    }
}
