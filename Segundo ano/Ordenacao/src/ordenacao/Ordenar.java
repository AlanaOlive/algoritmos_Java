
package ordenacao;
import java.util.Random;
public class Ordenar {
    int[] v = new int[20];
    Random ger = new Random();
    
    public int[] doVet(){
        for(int i = 0; i < 20;i++){
        v[i] = ger.nextInt(100);
        }
        return  v;
    }    
    public int[] bubbleSort(){
        int aux = 0;
        for(int i = 0; i < v.length;i++){
            for(int j = 0; j < v.length -1;j++){
                if(v[j] > v[j+1]){
                    aux = v[j + 1];
                    v[j + 1] = v[j];
                    v[j] = aux;
                }
            }
        }
        return v;
    }
    public int[] insertionSort(){
        int aux = 0;
        for(int i = 1; i < v.length;i++){
            int e = v[i];
            int j = i - 1;
            while(j>=0 && v[j] > e){
                v[j+1] = v[j];
                j--;
            }
            v[j+1] = e;
            aux+=3;
        }
        return v;
    }
    public int[] selectionSort(){
        for(int i = 0; i < v.length -1;i++){
            int k = i;
            for(int j = i + 1; j < v.length; j++){
                if(v[j] < v[k]){
                    k = j;
                }
            }
            if(k != i){
                int aux = v[i];
                v[i] = v[k];
                v[k] = aux;
            }
        }
        return v;
    }
    public void mergeSort( int p, int r){
        int q;
        if(p < r -1){
            q = (p + r) / 2;            
            mergeSort(p,q);
            mergeSort(q,r);
            doMerge(p,q,r);
        }
        
    }
    public int[] doMerge( int p, int q, int r){
        int i = p;        int j = q;        int k = 0;
        int[] v2 = new int[r-p];
        while(i < q && j < r){
            if(v[i] <= v[j]){
                v2[k++] = v[i++];               
            }else{
                v2[k++] = v[j++];             
            }
        }
        while(i<q){
            v2[k++] = v[i++];         
        }
        while(j < r){
            v2[k++] = v[i++];           
        }
        for(i=p;i<r;i++){
            v[i] = v2[i-p];
        }
        return v;
    }
    public int[] quickSort(){
        return v;
    }
}
