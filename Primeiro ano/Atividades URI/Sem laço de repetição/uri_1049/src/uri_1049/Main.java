
package uri_1049;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
      String informacao1 = "";
      String informacao2 = "";
      String informacao3 = "";
      
      
      informacao1 = lerInformacoes(informacao1);
      informacao2 = lerInformacoes(informacao2);
      informacao3 = lerInformacoes(informacao3);
        
      identificar1(informacao1, informacao2, informacao3);
        
        
        
    }
    public static String lerInformacoes(String inf){
        inf = LER.next();
        return inf;
    }
    public static void identificar1(String inf1, String inf2, String inf3){
        
        if(inf1 .equals("vertebrado")){
            identificarTipo1(inf2, inf3);
        }else{
            identificarTipo2(inf2, inf3);
        }
    }
    public static void identificarTipo1(String inf2, String inf3){
        if(inf2 .equals("ave")){
            identificarAlimentacaoV(inf3);
        }else{
            identificarAlimentacaoV1(inf3);
        }
    }
    public static String identificarAlimentacaoV(String inf3){
        String animal = "";
        if(inf3 .equals("carnivoro")){
            animal = "aguia";
        }else{
            animal = "pomba";
        }
        imprimir(animal);
        return animal;
        
    }
    public static String identificarAlimentacaoV1(String inf3){
        String animal = "";
        if(inf3 .equals("onivoro")){
            animal = "homem";
        }else{
            animal = "vaca";
        }
       imprimir(animal);
        return animal;
    }
    
    public static void identificarTipo2(String inf2, String inf3){
        if(inf2 .equals("inseto")){
            identificarAlimentacaoIn(inf3);
        }else{
            identificarAlimentacaoIn1(inf3);
        }
        
    }
    public static String identificarAlimentacaoIn(String inf3){
        String animal = "";
        if(inf3 .equals("hematofago")){
            animal = "pulga";
        }else{
            animal = "lagarta";
        }
        imprimir(animal);
        return animal;
    }
    public static String identificarAlimentacaoIn1(String inf3){
        String animal = "";
        if(inf3 .equals("hematofago")){
            animal = "sanguessuga";
        }else{
            animal = "minhoca";
        }
        imprimir(animal);
        return animal;
    }
    public static void imprimir(String animal){
        System.out.println(animal);
    }
}
