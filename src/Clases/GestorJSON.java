package Clases;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashSet;

public class GestorJSON<T extends JuegoExpansion> {
    public GestorJSON() {
    }

    public <T> void  exportarDatos(HashSet<T> datos, String nombreArchivo){
        JSONArray jsonArray = new JSONArray();

        for (T dato: datos) {
            JSONObject jsonObject = new JSONObject();
            if(dato instanceof Juego) jsonObject = ((Juego) dato).toJSON();
            if(dato instanceof Expansion) jsonObject = ((Expansion) dato).toJSON();

            jsonArray.put(jsonObject);
        }

        JsonUtiles.grabarUnJson(jsonArray, nombreArchivo);
    }

    public HashSet<Juego> importarJuegos(){
        String nombreArchivo = "juegos";
        HashSet<Juego> juegos = new HashSet<>();
        JSONArray jsonArray = new JSONArray(JsonUtiles.leer(nombreArchivo));

        for (int i = 0; i < jsonArray.length(); i++){
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            Juego juegoExtraido = Juego.fromJSON(jsonObject);
            juegos.add(juegoExtraido);
        }

        return juegos;
    }
}
