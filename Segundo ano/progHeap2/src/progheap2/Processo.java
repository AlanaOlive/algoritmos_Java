
package progheap2;

public class Processo {
    private Float taman;
    private String nome;
    private String tipo;
    private String extensao;

    public Processo() {
    }

    public Processo(Float taman, String nome, String tipo, String extensao) {
        this.taman = taman;
        this.nome = nome;
        this.tipo = tipo;
        this.extensao = extensao;
    }

    public Float getTaman() {
        return taman;
    }

    public void setTaman(Float taman) {
        this.taman = taman;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getExtensao() {
        return extensao;
    }

    public void setExtensao(String extensao) {
        this.extensao = extensao;
    }

    @Override
    public String toString() {
        return "\tProcesso " + "\nTamanho : " + taman + "\nNome : " + nome + "\nTipo : " + tipo + "\nExtensão : " + extensao + "\n";
    }
    
}
