package modello;

public class Videogioco extends Gioco {
    String piattaforma;
    int durataOre;
    Genere genere;

    public Videogioco(String id, String titolo, int anno, double prezzo, String piattaforma, int durata, Genere genere) {
        super(id, titolo, anno, prezzo);
        this.piattaforma = piattaforma;
        this.durataOre = durata;
        this.genere = genere;
    }

    public String toString() {
        return "Videogioco: " + titolo + "Piattaforma: " + piattaforma;
    }
}