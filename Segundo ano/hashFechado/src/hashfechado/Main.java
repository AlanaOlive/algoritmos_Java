
package hashfechado;


public class Main {

   
    public static void main(String[] args) {
        Hash x = new Hash();
        int [] hash = new int[13];
        //Adicionando numeros 
        x.setNum(14);       
        hash[x.hashCode()]= 14;
        impr(hash);
        System.out.println("------------------------");
        x.setNum(46);
        hash[x.hashCode()] = 46;
        impr(hash);
        System.out.println("-----------------------");
        x.setNum(33);
        hash = tratLinear(hash, x);
        impr(hash);
        System.out.println("-----------------------");
        x.setNum(1);
        hash = tratQuad(hash, x);
        impr(hash);
        System.out.println("------------------------");
        x.setNum(85);
        hash = tratLinear(hash, x);
        impr(hash);
        System.out.println("-----------------------");
        x.setNum(14);
        hash = tratDup(hash, x);
        impr(hash);
        System.out.println("-----------------------");
        // Pesquisando numeros
        x.setNum(33);
        pesq(hash, x);
        x.setNum(90);
        pesq(hash, x);
        x.setNum(13);
        pesq(hash, x);
        x.setNum(8);
        pesq(hash, x);
        x.setNum(46);
        pesq(hash, x);
        // Removendo numeros
        x.setNum(1);
        remov(hash, x);
        x.setNum(8);
        remov(hash, x);
        
    }
    private static int[] tratLinear(int []h, Hash x){
        int i = x.hashCode();
        for(; h[i]!= 0;i++){
            
        }
        h[i] = x.getNum();
        return h;
    }
    private static int[] tratQuad(int[]h, Hash x){
        int j = 0;
        int i = x.hashCode();
        for(;h[i] != 0;j++, i++){
            
        }
        h[i*j] = x.getNum();
        return h;
    }
    private static int[] tratDup(int[] h, Hash x){
        if(h[x.hashCode()]!=0){
            h[x.hashCode() + (x.hashCode() * 2)] = x.getNum();
        }
        return h;
    }
    private static void pesq(int[]h, Hash x){
        int aux = x.hashCode();
        int aux2 = 0;
        for(int i = 0; i < h.length;i++){
            if(aux == i && h[i]!= 0){
                aux2 = i;
            }
        }
        if(aux2 != 0){
            System.out.println("H["+ aux2 + "]:" + h[aux2]);
        }else{
            System.out.println("Valor não encontrado na posição " + x.hashCode());
        }
    }    
    private static void remov(int[]h, Hash x){
        int a = x.hashCode();
        for(int i = 0; i < h.length;i++){
            if(a == i){
                h[i] = 0;
            }
        }
        System.out.println("Numero removido com sucesso !");
        impr(h);
        
    }
    public static void impr(int[]h){
        for(int i = 0; i < h.length;i++){
            System.out.println("Hash["+i+"]" + h[i]);
        }
    }
}
