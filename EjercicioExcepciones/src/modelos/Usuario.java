


package modelos;

import excepciones.*;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int id;
    private String nombre;
    private List<Material> prestamos;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.prestamos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void prestarMaterial(Material material) throws MaximoPrestamosException {
        if (cantidadPrestamos() >= 3) {
            throw new MaximoPrestamosException("El usuario " + nombre + " ya alcanzó el máximo de 3 préstamos permitidos.");
        }
        prestamos.add(material);
    }

    public void devolverMaterial(Material material) {
        prestamos.remove(material);
    }

    public int cantidadPrestamos() {
        return prestamos.size();
    }
}
