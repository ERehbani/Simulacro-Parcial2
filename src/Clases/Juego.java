package Clases;

import Enumeradores.EGenero;
import org.json.JSONObject;

public class Juego extends JuegoExpansion{
    private int nroVersion;

    public Juego() {
    }

    public Juego(String titulo, String creador, EGenero genero, int nroVersion) {
        super(titulo, creador, genero);
        this.nroVersion = nroVersion;
    }

    public int getNroVersion() {
        return nroVersion;
    }

    public void setNroVersion(int nroVersion) {
        this.nroVersion = nroVersion;
    }

    public JSONObject toJSON(){
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("titulo", titulo);
        jsonObject.put("creador", creador);
        jsonObject.put("genero", genero);
        jsonObject.put("id", id);
        jsonObject.put("nroVersion", nroVersion);

        return jsonObject;
    }

    public static Juego fromJSON(JSONObject jsonObject){
        String titulo = jsonObject.getString("titulo");
        String creador = jsonObject.getString("creador");
        EGenero genero = EGenero.valueOf(jsonObject.getString("genero"));
        int nroVersion = jsonObject.getInt("nroVersion");

        return new Juego(titulo, creador, genero, nroVersion);
    }

    @Override
    public String toString() {
        return "Juego{" +
                "nroVersion=" + nroVersion +
                ", titulo='" + titulo + '\'' +
                ", creador='" + creador + '\'' +
                ", genero=" + genero +
                ", id=" + id +
                '}';
    }
}
