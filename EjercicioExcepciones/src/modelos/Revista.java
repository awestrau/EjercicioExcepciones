

package modelos;

import excepciones.*;

public class Revista extends Material implements Prestable {
    private int numero;

    public Revista(String id, String titulo, int numero) {
        super(id, titulo);
        this.numero = numero;
    }

    @Override
    public void prestar() throws MaterialNoDisponibleException {
        if (estaPrestado()) {
            throw new MaterialNoDisponibleException("La revista ya está prestada: " + getTitulo());
        }
        setPrestado(true);
    }

    @Override
    public void devolver() {
        setPrestado(false);
    }

    @Override
    public String toString() {
        return "Revista: " + getTitulo() + " (Número: " + numero + ")";
    }
}
