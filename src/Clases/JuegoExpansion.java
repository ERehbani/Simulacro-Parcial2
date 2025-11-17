package Clases;

import Enumeradores.EGenero;

public abstract class JuegoExpansion {
    protected String titulo;
    protected String creador;
    protected EGenero genero;
    protected int id;
    private static int contador = 1;

    public JuegoExpansion() {
    }

    public JuegoExpansion(String titulo, String creador, EGenero genero) {
        this.titulo = titulo;
        this.creador = creador;
        this.genero = genero;
        this.id = contador++;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCreador() {
        return creador;
    }

    public void setCreador(String creador) {
        this.creador = creador;
    }

    public EGenero getGenero() {
        return genero;
    }

    public void setGenero(EGenero genero) {
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Clases.JuegoExpansion{" +
                "titulo='" + titulo + '\'' +
                ", creador='" + creador + '\'' +
                ", genero=" + genero +
                ", id=" + id +
                '}';
    }
}
