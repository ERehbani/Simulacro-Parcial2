import Clases.Biblioteca;
import Clases.GestorJSON;
import Clases.Juego;
import Enumeradores.EGenero;

void main() {
    Juego juego = new Juego("Skyrim", "Bethesda", EGenero.RPG, 67);
    Juego juego2 = new Juego("Fornai", "epic", EGenero.TERROR, 12);
    Biblioteca<Juego> bibliotecaJuegos = new Biblioteca<>();
    GestorJSON<Juego> gestorJSON = new GestorJSON<>();


    bibliotecaJuegos.agregar(juego.getId(), juego);
    bibliotecaJuegos.agregar(juego2.getId(), juego2);

    gestorJSON.exportarDatos(bibliotecaJuegos.devolverTodos(), "juegos.json");

    System.out.println(gestorJSON.importarJuegos());

}
