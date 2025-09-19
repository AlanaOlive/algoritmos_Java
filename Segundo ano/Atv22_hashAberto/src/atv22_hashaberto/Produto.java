
package atv22_hashaberto;

import java.util.Objects;

public class Produto implements Comparable<Produto> {
    private int ID;
    private int QTD;
    private String nome;

    public Produto(int ID, int QTD, String nome) {
        this.ID = ID;
        this.QTD = QTD;
        this.nome = nome;
    }

    public Produto() {
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getQTD() {
        return QTD;
    }

    public void setQTD(int QTD) {
        this.QTD = QTD;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 23 * hash + this.ID;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Produto other = (Produto) obj;
        if (this.ID != other.ID) {
            return false;
        }
        if (this.QTD != other.QTD) {
            return false;
        }
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "\t----Produto----" +"\nNome : " + nome + "\nID : " + ID + "\nQuantidade : " + QTD;
    }

    @Override
    public int compareTo(Produto t) {
         if (this.ID < t.getID()) {
            return -1;
        }
        if (this.ID > t.getID()) {
            return 1;
        }
        return 0;
    }

    

    
}
