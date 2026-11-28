package controller;

import java.util.List;
import model.RepositorioGenerico;
import model.Rol;
import model.Usuario;

public class ControladorLogin {
    private final RepositorioGenerico<Usuario> repoUsuarios;

    public ControladorLogin() {
        this.repoUsuarios = new RepositorioGenerico<>("usuarios.dat");
        cargarUsuariosPorDefecto();
    }

    public Usuario autenticar(String username, String password) {
        if (username == null || password == null || username.trim().isEmpty() || password.isEmpty()) {
            return null;
        }
        List<Usuario> usuarios = repoUsuarios.obtenerTodos();
        for (Usuario u : usuarios) {
            if (u.validarCredenciales(username, password)) {
                return u;
            }
        }
        return null;
    }

    public void cargarUsuariosPorDefecto() {
        if (repoUsuarios.obtenerTodos().isEmpty()) {
            repoUsuarios.agregar(new Usuario("admin", "1234", Rol.ADMINISTRACION, "OFICINA-01"));
            repoUsuarios.agregar(new Usuario("guardia", "1234", Rol.GUARDIANIA, "GARITA-01"));
            repoUsuarios.agregar(new Usuario("residente", "1234", Rol.RESIDENTE, "A-101"));
        }
    }
}