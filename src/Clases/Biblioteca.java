package Clases;

import Excepciones.ElementoDuplicadoException;
import Excepciones.ElementoInexistenteException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Biblioteca<T extends JuegoExpansion> {
    private HashMap<Integer, T> biblioteca;

    public Biblioteca() {
        this.biblioteca = new HashMap<>();
    }

    public boolean agregar(int id, T dato) throws ElementoDuplicadoException {
        if(id <= 0) throw new IllegalArgumentException("Se debe enviar un ID válido");
        if(dato == null) throw new IllegalArgumentException("Se debe enviar un dato válido");
        biblioteca.put(id, dato);
        return true;
    }

    public boolean eliminar(int id) throws ElementoInexistenteException {
        if(id <= 0) throw new IllegalArgumentException("Se debe enviar un ID válido");
        if(!biblioteca.containsKey(id)) throw new ElementoInexistenteException("No se puede eliminar un dato inexistente");
        biblioteca.remove(id);
        return true;
    }

    public HashSet<T> devolverTodos(){
        return new HashSet<>(biblioteca.values());
    }

    public String mostrarTodos(){
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<Integer, T> entry: biblioteca.entrySet()){
            sb.append(entry.getValue().getTitulo()).append(" - ").append(entry.getValue().getCreador()).append("\n");
        }
        return sb.toString();
    }

    public HashMap<Integer, T> filtrarPorGenero(String genero) {
        HashMap<Integer, T> newHashmap = new HashMap<>();
        for (Map.Entry<Integer, T> entry: biblioteca.entrySet()) {
            if(entry.getValue().getGenero().getValue().equals(genero)){
                newHashmap.put(entry.getKey(), entry.getValue());
            }
        }
        return newHashmap;
    }

    public boolean modificarTitulo(int id, String newTitle) {
        if(id <= 0) throw new IllegalArgumentException("Se debe enviar un ID válido");
        if(newTitle == null) throw new IllegalArgumentException("Se debe enviar un titulo válido");
        T dato = biblioteca.get(id);
        dato.setTitulo(newTitle);
        return true;
    }
}
