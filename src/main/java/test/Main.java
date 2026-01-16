package test;

import modello.Genere;
import modello.GiocoDaTavolo;
import modello.Videogioco;

public class Main {
    public static void main(String[] args) {
        Videogioco myVideo = new Videogioco("V1", "Prova titolo", 2017, 19.99, "Pc", 100, Genere.AZIONE);
        GiocoDaTavolo myTavolo = new GiocoDaTavolo("B3", "Gioco da tavolo", 2, 30, 15.99, 2016);
        System.out.println("test per vedere se funziona");
        System.out.println(myVideo.toString());
        System.out.println(myTavolo.toString());
    }
}
