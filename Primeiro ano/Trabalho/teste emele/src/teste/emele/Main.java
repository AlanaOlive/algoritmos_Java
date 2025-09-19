package teste.emele;

import static java.lang.Math.pow;
import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    
  public static void main (String[]args)
  {
    
    int n = 0;

      n = lerN (n);

    int pares[] = new int [n];
    int impares[] = new int [n];

    ordenarListas(n, pares, impares);
  }

  public static int lerN (int n)
  {

    do
      {

n = LER.nextInt ();

      }
    while (n < 1 || n > pow (10, 5));

    return n;


  }

  public static int lerNumeros (int numeros)
  {


    do
      {

numeros = LER.nextInt ();

      }
    while (numeros < 0);

    return numeros;
  }

  public static void ordenarListas (int n, int prs[], int imprs[])
  {


    for (int i = 0; i < n; i++)
      {

int x = 0;

x = lerNumeros (x);

if (x / 2 == 0)
 {


   prs[i] = x;


 }
else
 {

   imprs[i] = x;

 }

      }
      
      int aux1 = 0;
      int aux2 = 0;

    for(int j = 1; j < prs.length - 1; j++){
        
        int k = 0;
        
        do{
            
        if(prs[j] < prs[k]){
            
          aux1 = prs[k];
          aux2 = prs[j];
          prs[k] = aux2;
          prs[j] = aux1;
          
          imprimirListas(prs[k]);
            
        }
         
        k++; 
            
        }while(k < prs.length);
        
        
    }
    
    int aux3 = 0;
    int aux4 = 0;

     for(int j = 1; j < imprs.length - 1; j++){
        
        int k = 0;
        
        do{
            
        if(imprs[j] > imprs[k]){
            
          aux3 = imprs[k];
          aux4 = imprs[j];
          imprs[k] = aux4;
          imprs[j] = aux3;
          
          imprimirListas(imprs[k]);
            
        }
         
        k++; 
            
        }while(k < imprs.length);
        
        
    }
    
  }

    public static void imprimirListas(int num){        
       System.out.println(num);                
    }
}