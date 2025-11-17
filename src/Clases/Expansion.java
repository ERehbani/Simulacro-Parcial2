package Clases;

import Enumeradores.EGenero;
import org.json.JSONObject;

public class Expansion extends JuegoExpansion{
    private String fechaLanzamiento;

    public Expansion() {
    }

    public Expansion(String titulo, String creador, EGenero genero, String fechaLanzamiento) {
        super(titulo, creador, genero);
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(String fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public JSONObject toJSON(){
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("titulo", titulo);
        jsonObject.put("creador", creador);
        jsonObject.put("genero", genero);
        jsonObject.put("id", id);
        jsonObject.put("fechaLanzamiento", fechaLanzamiento);

        return jsonObject;
    }

    public Expansion fromJSON(JSONObject jsonObject){
        String titulo = jsonObject.getString("titulo");
        String creador = jsonObject.getString("creador");
        EGenero genero = EGenero.valueOf(jsonObject.getString("genero"));
        String fechaLanzamiento = jsonObject.getString("fechaLanzamiento");

        return new Expansion(titulo, creador, genero, fechaLanzamiento);
    }



    @Override
    public String toString() {
        return "Expansion{" +
                "fechaLanzamiento='" + fechaLanzamiento + '\'' +
                ", titulo='" + titulo + '\'' +
                ", creador='" + creador + '\'' +
                ", genero=" + genero +
                ", id=" + id +
                '}';
    }
}
