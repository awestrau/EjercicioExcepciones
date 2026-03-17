package modelos;

import excepciones.*;

public interface Prestable {
    void prestar() throws MaterialNoDisponibleException;
    void devolver();
    boolean estaPrestado();
}
