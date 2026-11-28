package model;

import java.io.Serializable;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
    private Rol rol;
    private String numeroDepartamento;

    public Usuario(String username, String password, Rol rol, String numeroDepartamento) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.numeroDepartamento = numeroDepartamento;
    }

    public boolean validarCredenciales(String user, String pass) {
        if (user == null || pass == null) {
            return false;
        }
        return this.username.equalsIgnoreCase(user.trim()) && this.password.equals(pass);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getNumeroDepartamento() {
        return numeroDepartamento;
    }

    public void setNumeroDepartamento(String numeroDepartamento) {
        this.numeroDepartamento = numeroDepartamento;
    }
}