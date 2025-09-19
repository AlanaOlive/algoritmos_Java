package arvorebuscabinaria;
public class BST {
    public static class ARVORE{
        public int val;
        public ARVORE dir, esq;
    }
    public static ARVORE inserir(ARVORE a, int val){
        if(a == null){
            a = new ARVORE();
            a.val = val;
            a.dir = null;
            a.esq = null;
        }else if(val < a.val){
            a.esq = inserir(a.esq,val);
        }else{
            a.dir = inserir(a.dir,val);
        }
        return a;
    }
    
    public static ARVORE pesqVal(ARVORE a,int val){        
        if (val == a.val) {
            return a;
        } 
         if (a.val > val) {
            return pesqVal(a.esq, val);
        } else {
            return pesqVal(a.dir, val);
         }           
    }
    
    public static ARVORE excluirVal(ARVORE a, int val){
        ARVORE noAtual = a;
        ARVORE noPai = a;
        boolean filhoEsq = true;
        while(noAtual.val != val){
            noPai = noAtual;
            if(val < noAtual.val){
                noAtual = noAtual.esq;
                filhoEsq = true;
            }else{
                noAtual = noAtual.dir;
                filhoEsq = false;
            }            
        }
        if(noAtual.esq == null && noAtual.dir ==  null){
            if(noAtual == a){
                a = null;//se for raiz
            }else if(filhoEsq){
                noPai.esq = null;
            }else{
                noPai.dir = null;
            }
        }
        else if(noAtual.dir == null){
            if(noAtual == a){
                a = noAtual.esq;
            }else if(filhoEsq){
                noPai.esq = noAtual.esq;
            }else{
                noPai.dir = noAtual.esq;
            }
        }
        else if(noAtual.esq == null){
            if(noAtual == a){
                a = noAtual.dir;
            }else if(filhoEsq){
                noPai.esq = noAtual.dir;
            }else{
                noPai.dir = noAtual.dir;
            }
        }
        else{
            ARVORE noSucessor = noSucessor(noAtual);
            if(noAtual == a) a = noSucessor;
            else{
                noPai.dir = noSucessor;
                noSucessor.esq = noAtual.esq;
            }
        }
        return a;
    }

    public static ARVORE noSucessor(ARVORE val) { 
     ARVORE paiSucessor = val;
     ARVORE sucessor = val;
     ARVORE atual = val.dir; 

     while (atual != null) { 
       paiSucessor = sucessor;
       sucessor = atual;
       atual = atual.esq; 
     } 
     
     if (sucessor != val.dir) { 
       paiSucessor.esq = sucessor.dir; 
       sucessor.dir = val.dir;
     }
     return sucessor;
  }
    public static void imprPreOrd(ARVORE a){
        if(a != null){
            System.out.println(a.val +" ");
            imprPreOrd(a.esq);
            imprPreOrd(a.dir);
        }        
    }
    public static void imprEmOrd(ARVORE a){
        if(a != null){
            imprEmOrd(a.esq);
            System.out.println(a.val+ " ");
            imprEmOrd(a.dir); 
        }          
    }
    public static void imprPosOrd(ARVORE a){
        if(a != null){
            imprPosOrd(a.esq);
            imprPosOrd(a.dir);
            System.out.println(a.val +" ");
        }       
    }
}
