
package uri_1051;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
     
    public static void main(String[] args) {
      float salario = 0f;
      
      salario = lerSalario(salario);
      verificar(salario);
    }
    public static float lerSalario(float sal){
        sal =  LER.nextFloat();
        return sal;
    }
    public static void verificar(float salario){
        float percent = 0f;
        float imposto = 0f;
        
        if(salario >= 0.0 && salario <= 2000.00){
            imprimirIsencao();
        }
        if (salario >= 2000.01 && salario <=3000.00){
            percent= 0.08f;
            imposto = calcularImposto1(salario, percent);
            imprimir(imposto);
        }
        if(salario >= 3000.01 && salario <= 4500.00){
            percent = 0.18f;
            imposto = calcularImposto2(salario, percent);
            imprimir(imposto);
        }
        if(salario > 4500.00){
            percent = 0.28f;
            imposto = calcularImposto3(salario, percent);
            imprimir(imposto);
    }
    }
    public static float calcularImposto1(float salario, float percent){
        float imposto = 0f;
        imposto = (salario - 2000 )* percent;
        return imposto;
    }
    public static float calcularImposto2(float salario, float percent){
        float imposto = 0;
        imposto = 1000 * 0.08f + (salario - 3000) * percent;
        return imposto;
    }
    public static float calcularImposto3(float salario, float percent){
        float imposto = 0f;
        imposto = (1000 * 0.08f) + (1500 * 0.18f) +(salario - 4500) * percent;
        return imposto;
    }
    public static void imprimir(float imposto){
        System.out.format("R$ %.2f\n", imposto);
    }
    public static void imprimirIsencao(){
        System.out.println("Isento");
    }
}
