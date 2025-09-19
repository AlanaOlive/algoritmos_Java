package bst;

import java.util.Objects;

/**
 *
 * @author odams
 */
public class Aluno {

    private int RA;
    private String nome;
    private String dataNasc;

    public Aluno() {
        this.RA = 0;
        this.nome = null;
        this.dataNasc = null;
    }

    public Aluno(int RA, String nome, String dataNasc) {
        this.RA = RA;
        this.nome = nome;
        this.dataNasc = dataNasc;
    }

    public long getRA() {
        return RA;
    }

    public void setRA(int RA) {
        this.RA = RA;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(String dataNasc) {
        this.dataNasc = dataNasc;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + (int) (this.RA ^ (this.RA >>> 32));
        hash = 89 * hash + Objects.hashCode(this.nome);
        hash = 89 * hash + Objects.hashCode(this.dataNasc);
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
        final Aluno other = (Aluno) obj;
        if (this.RA != other.RA) {
            return false;
        }
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        if (!Objects.equals(this.dataNasc, other.dataNasc)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Aluno{" + "RA=" + RA + ", nome=" + nome + ", dataNasc=" + dataNasc + '}';
    }
}
