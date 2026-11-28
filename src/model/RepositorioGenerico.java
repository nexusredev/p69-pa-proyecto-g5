package model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RepositorioGenerico<T extends Serializable> {
    private final String rutaArchivo;
    private List<T> listaDatos;

    public RepositorioGenerico(String nombreArchivo) {
        File carpeta = new File("datos");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        this.rutaArchivo = "datos" + File.separator + nombreArchivo;
        this.listaDatos = new ArrayList<>();
        cargarDesdeArchivo();
    }

    public void agregar(T entidad) {
        listaDatos.add(entidad);
        guardarEnArchivo();
    }

    public void actualizar(int indice, T entidad) {
        if (indice >= 0 && indice < listaDatos.size()) {
            listaDatos.set(indice, entidad);
            guardarEnArchivo();
        }
    }

    public void eliminar(int indice) {
        if (indice >= 0 && indice < listaDatos.size()) {
            listaDatos.remove(indice);
            guardarEnArchivo();
        }
    }

    public List<T> obtenerTodos() {
        return new ArrayList<>(listaDatos);
    }

    public void guardarEnArchivo() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(listaDatos);
        } catch (IOException e) {
            System.err.println("Error al guardar datos en " + rutaArchivo + ": " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void cargarDesdeArchivo() {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            listaDatos = (List<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar datos desde " + rutaArchivo + ": " + e.getMessage());
            listaDatos = new ArrayList<>();
        }
    }
}