package ejecucion;

import dominio.Dificultad;
import dominio.Juegos;
import dominio.Personaje;
import dominio.TipoJuego;

public class Principal {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("App videojuegos!");

        Dificultad df = new Dificultad();
        Juegos juego = new Juegos();
        Personaje personaje = new Personaje();
        TipoJuego tipoJuego = new TipoJuego();


    }
}