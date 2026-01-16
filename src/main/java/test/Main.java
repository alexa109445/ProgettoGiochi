package test;

import modello.Collezione;
import modello.GiocoDaTavolo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Collezione archivio = new Collezione();
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("INSERIMENTO GIOCO DA TAVOLO");
            System.out.print("ID: ");
            String id = sc.nextLine();
            System.out.print("Titolo: ");
            String tit = sc.nextLine();
            System.out.print("Giocatori: ");
            int gio = sc.nextInt();
            System.out.print("Durata: ");
            int dur = sc.nextInt();
            System.out.print("Prezzo: ");
            double pr = sc.nextDouble();

            GiocoDaTavolo g = new GiocoDaTavolo(id, tit, gio, dur, pr, 2024);
            archivio.aggiungiGioco(g);
            System.out.println("CERCA GIOCO");
            sc.nextLine();
            System.out.print("Insersci ID da cercare: ");
            archivio.cercaPerCodice(sc.nextLine());
            System.out.println("STATISTICHE FINALI");
            archivio.mostraStatistiche();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
        sc.close();
    }
}