
package hashfechado;


public class Hash {    
    private int num;        
    
    public Hash(int num) {
        this.num = num;
        
    }

    public Hash() {
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }
               
    @Override
    public int hashCode() {
        int hash = 13;
        hash = this.num % hash;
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
        final Hash other = (Hash) obj;
        return true;
    }
    
}
