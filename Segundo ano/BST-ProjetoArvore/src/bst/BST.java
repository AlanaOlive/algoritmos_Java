package bst;

/**
 *
 * @author odams
 */
public class BST {

    public static class ARVORE {

        public int num;
        public ARVORE dir, esq;
    }

    public static ARVORE inserir(ARVORE aux, int num) {
        if (aux == null) {
            aux = new ARVORE();
            aux.num = num;
            aux.esq = null;
            aux.dir = null;
        } else if (num < aux.num) {
            aux.esq = inserir(aux.esq, num);
        } else {
            aux.dir = inserir(aux.dir, num);
        }
        return aux;
    }

//    Método para a impressão pré ordem
    public static void imprimirPreOrdem(ARVORE aux) {
        if (aux != null) {
            System.out.print(aux.num + "  ");   // RAIZ
            imprimirPreOrdem(aux.esq);          // Esq
            imprimirPreOrdem(aux.dir);          // Dir
        }
    }

//    Método para a impressão em ordem
    public static void imprimirEmOrdem(ARVORE aux) {
        if (aux != null) {
            imprimirEmOrdem(aux.esq);
            System.out.print(aux.num + "  ");
            imprimirEmOrdem(aux.dir);
        }
    }

//    Método para a impressão pós ordem
    public static void imprimirPosOrdem(ARVORE aux) {
        if (aux != null) {
            imprimirPosOrdem(aux.esq);
            imprimirPosOrdem(aux.dir);
            System.out.print(aux.num + "  ");
        }
    }

//    public static _____________ pesquisar(_____________________________) {
//        if (aux != null) {
//            
//            seu código aqui
//            
//        } else {
//            seu código aqui
//        }
//        return aux;
//    }

//    public static _____ excluir(____________________________) {
//  
//        Here your code    
//    
//        return _____________________;
//    }
}
