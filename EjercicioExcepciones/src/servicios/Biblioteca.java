


package servicios;

import excepciones.*;
import modelos.*;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Material> materiales;
    private List<Usuario> usuarios;

    public Biblioteca() {
        this.materiales = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void registrarMaterial(Material material) {
        materiales.add(material);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Material buscarMaterial(String id) throws MaterialNoEncontradoException {
        for (Material m : materiales) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        throw new MaterialNoEncontradoException("No se encontró el material con ID: " + id);
    }

    public Usuario buscarUsuario(int id) throws UsuarioNoEncontradoException {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        throw new UsuarioNoEncontradoException("No se encontró el usuario con ID: " + id);
    }

    public void prestarMaterial(int usuarioId, String materialId) throws UsuarioNoEncontradoException, MaterialNoEncontradoException, MaterialNoDisponibleException, MaximoPrestamosException {
        Usuario usuario = buscarUsuario(usuarioId);
        Material material = buscarMaterial(materialId);

        if (!(material instanceof Prestable)) {
            throw new MaterialNoDisponibleException("El material no es prestable.");
        }
        
        Prestable prestable = (Prestable) material;
        if (prestable.estaPrestado()) {
            throw new MaterialNoDisponibleException("El material " + materialId + " ya está prestado.");
        }

        usuario.prestarMaterial(material); 
        prestable.prestar(); 
    }

    public void devolverMaterial(int usuarioId, String materialId) throws UsuarioNoEncontradoException, MaterialNoEncontradoException {
        Usuario usuario = buscarUsuario(usuarioId);
        Material material = buscarMaterial(materialId);

        if (material instanceof Prestable) {
            Prestable prestable = (Prestable) material;
            prestable.devolver();
            usuario.devolverMaterial(material);
        }
    }
}
