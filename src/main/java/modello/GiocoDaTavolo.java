package modello;

public class GiocoDaTavolo extends Gioco {
    int numGiocatori;
    int durataMinuti;

    public GiocoDaTavolo(String id, String titolo, int numGiocatori, int durataMinuti, double prezzo, int anno) {
        super(id, titolo, anno, prezzo);

        this.durataMinuti = durataMinuti;

        if (numGiocatori < 2) {
            this.numGiocatori = 2;
        } else if (numGiocatori > 10) {
            this.numGiocatori = 10;
        } else {
            this.numGiocatori = numGiocatori;
        }
    }

    public String toString() {
        return "Gioco da tavolo: " + titolo + "Numero di giocatori: " + numGiocatori + "Durata: " + durataMinuti + "minuti";
    }
}

