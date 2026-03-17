

package modelos;

import excepciones.*;

public class Libro extends Material implements Prestable {
    private String autor;
    private String isbn;

    public Libro(String id, String titulo, String autor, String isbn) {
        super(id, titulo);
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public void prestar() throws MaterialNoDisponibleException {
        if (estaPrestado()) {
            throw new MaterialNoDisponibleException("El libro ya está prestado: " + getTitulo());
        }
        setPrestado(true);
    }

    @Override
    public void devolver() {
        setPrestado(false);
    }

    @Override
    public String toString() {
        return "Libro: " + getTitulo() + " (Autor: " + autor + ", ISBN: " + isbn + ")";
    }
}
