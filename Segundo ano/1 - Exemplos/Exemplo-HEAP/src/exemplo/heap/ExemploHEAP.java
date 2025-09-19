/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exemplo.heap;

import java.util.Collection;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;

/**
 *
 * @author odams
 */
public class ExemploHEAP {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {

        Random rand = new Random(); // Para não ficar digitando os valores...

        // Collection que implementa fila de prioridade usa o tipo Fila e Estrutura de Dados Lista
        // String/Integer é uma classe -> logo... pode criar a sua
        PriorityQueue<Integer> heap = new PriorityQueue<>(new CustomComparator());

        // Quando for utilizar o Heap-Max instancia o heap com uma instancia de 
        // new CustomComparator() como parâmetro... conforme exemplos a baixo
//        PriorityQueue<Integer> heap = new PriorityQueue<>(new CustomComparator());
        // Laço para demostrar a entrada de N objetos
        for (int i = 0; i < 10; i++) {

            Integer e = rand.nextInt(99);

            // add -> adiciona o objeto no heap
            heap.add(e);
        }
        System.out.println("Heap = " + heap);

// heap.element()-> Retorna o elemento com maior prioridade, mas não remove do heap
//        Integer elementoPegado = );heap.element(
//        System.out.println("Elemento pegado do heap: " + heap.element());
//        System.out.println(heap);
// heap.peek()-> Retorna o elemento de maior prioridade da fila, mas não remove
//        System.out.println("Maior Prioridade: " + heap.peek());
//        System.out.println(heap);
// heap.remove()-> Remove o elemento com maior prioridade que está no início da fila 
//        System.out.println("Imprimindo..." + heap);
//        for (int i = 0; i < 4; i++) {
//            System.out.println("Removendo: " + heap.remove());
//            System.out.println(heap);
//        }
// heap.poll()-> Retorna e remove o elemento com maior prioridade do heap    
//        for (int i = 0; i < 4; i++) {
//            Integer elementoRetirado = heap.poll();
//            System.out.println("Retira elemento do heap: " + elementoRetirado);
//            System.out.println(heap);
//        }
//heap.contains(valorProcurado) -> Verifica se o heap contem o objeto
//        System.out.println("Digite o valor:");
//        Integer valorProcurado = LER.nextInt();
//        System.out.println(heap.contains(valorProcurado));
// heap.clear() -> Limpa o heap
//        heap.clear();
//        System.out.println(heap);
    }
}
