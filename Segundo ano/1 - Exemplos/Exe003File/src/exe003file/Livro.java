package exe003file;

import java.util.Objects;

/**
 *
 * @author odams
 */
public class Livro {

    private int isbn;
    private String titulo;
    private int ano;
    private int edicao;

    public Livro(int isbn, String titulo, int ano, int edicao) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.ano = ano;
        this.edicao = edicao;
    }

    public Livro() {
        this.isbn = 0;
        this.titulo = " ";
        this.ano = 0;
        this.edicao = 0;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    @Override
    public String toString() {
        return "Livro{" + "isbn=" + isbn + ", titulo=" + titulo + ", ano=" + ano + ", edicao=" + edicao + '}';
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
        final Livro other = (Livro) obj;
        if (this.ano != other.ano) {
            return false;
        }
        if (this.edicao != other.edicao) {
            return false;
        }
        if (!Objects.equals(this.isbn, other.isbn)) {
            return false;
        }
        if (!Objects.equals(this.titulo, other.titulo)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.isbn);
        hash = 29 * hash + Objects.hashCode(this.titulo);
        hash = 29 * hash + this.ano;
        hash = 29 * hash + this.edicao;
        return hash;
    }

    public int compareTo(Livro outroContato) {

        if (this.isbn < outroContato.getIsbn()) {
            return -1;
        }
        if (this.isbn > outroContato.getIsbn()) {
            return 1;
        }
        return 0;
    }
}
