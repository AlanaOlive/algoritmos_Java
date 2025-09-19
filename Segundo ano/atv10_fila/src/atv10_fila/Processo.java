
package atv10_fila;


public class Processo {
    private String nome;
    private String tipo;
    private float tam;
    private String hAcess;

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

    public float getTam() {
        return tam;
    }

    public void setTam(float tam) {
        this.tam = tam;
    }

    public String getHAcess() {
        return hAcess;
    }

    public void setHAcess(String hAcess) {
        this.hAcess = hAcess;
    }

    @Override
    public String toString() {
        return  
                 "Nome.............: " + nome + "\n"
                +"Tipo.............: " + tipo + " bound\n" 
                +"Tamanho..........: " + tam + " bytes\n"
                +"Horário de acesso: " + hAcess + " HR\n";
    }
    
}
