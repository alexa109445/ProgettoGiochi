package modello;

public abstract class Gioco {
    protected String id;
    protected String titolo;
    protected int annoPubblicazione;
    protected double prezzo;

    public Gioco(String id, String titolo, int annoPubblicazione, double prezzo) {
        this.id = id;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;

        if (prezzo > 0) {
            this.prezzo = prezzo;
        } else {
            this.prezzo = 1.0;
        }
    }

    public String getId() {
        return id;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public String getTitolo() {
        return titolo;
    }

    public String toString() {
        return "Gioco: " + titolo + "Prezzo:" + prezzo;
    }


}
