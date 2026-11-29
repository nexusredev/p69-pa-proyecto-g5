package controller;

import java.util.List;
import model.Residente;
import model.RepositorioGenerico;

public class ControladorResidente {

    private RepositorioGenerico<Residente> repoResidentes;

    public ControladorResidente() {
        repoResidentes = new RepositorioGenerico<>("residentes.dat");
    }

    public boolean registrarResidente(Residente residente) {

        if (residente == null) {
            return false;
        }

        repoResidentes.agregar(residente);
        return true;
    }

    public boolean actualizarResidente(int indice, Residente residente) {

        if (residente == null || indice < 0 ||
                indice >= repoResidentes.obtenerTodos().size()) {
            return false;
        }

        repoResidentes.actualizar(indice, residente);
        return true;
    }

    public boolean eliminarResidente(int indice) {

        if (indice < 0 ||
                indice >= repoResidentes.obtenerTodos().size()) {
            return false;
        }

        repoResidentes.eliminar(indice);
        return true;
    }

    public List<Residente> listarResidentes() {
        return repoResidentes.obtenerTodos();
    }
}