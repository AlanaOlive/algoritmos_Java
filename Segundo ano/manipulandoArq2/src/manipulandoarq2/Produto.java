
package manipulandoarq2;


public class Produto implements Comparable<Produto> {
    private String nome;
    private int codigo;
    private int lote;
    private String validade;

    public Produto() {
    }
    
    public Produto(String nome, int codigo, int lote, String validade) {
        this.nome = nome;
        this.codigo = codigo;
        this.lote = lote;
        this.validade = validade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }


    @Override
    public int compareTo(Produto t) {
          if (this.codigo < t.getCodigo()) {
            return -1;
        } 
        if (this.codigo > t.getCodigo()) {
            return 1;
        }
        return 0;
    }
}
