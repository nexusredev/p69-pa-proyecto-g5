package controller;

import java.util.List;
import model.Departamento;
import model.RepositorioGenerico;

public class ControladorDepartamento {

    private RepositorioGenerico<Departamento> repoDepartamentos;

    public ControladorDepartamento() {
        repoDepartamentos = new RepositorioGenerico<>("departamentos.dat");
    }

    public boolean registrarDepartamento(Departamento departamento) {
        if (departamento == null) {
            return false;
        }

        repoDepartamentos.agregar(departamento);
        return true;
    }

    public boolean actualizarDepartamento(int indice, Departamento departamento) {
        if (departamento == null || indice < 0 ||
                indice >= repoDepartamentos.obtenerTodos().size()) {
            return false;
        }

        repoDepartamentos.actualizar(indice, departamento);
        return true;
    }

    public boolean eliminarDepartamento(int indice) {
        if (indice < 0 || indice >= repoDepartamentos.obtenerTodos().size()) {
            return false;
        }

        repoDepartamentos.eliminar(indice);
        return true;
    }

    public List<Departamento> listarDepartamentos() {
        return repoDepartamentos.obtenerTodos();
    }
}