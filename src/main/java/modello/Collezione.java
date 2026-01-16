package modello;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Collezione {
    private List<Gioco> lista = new ArrayList<>();

    public void aggiungiGioco(Gioco g) throws Exception {
        if (lista.stream().anyMatch(item -> item.getId().equals(g.getId()))) {
            throw new Exception("ID gia presente.");
        }
        lista.add(g);
    }

    public void eliminaGioco(String codice) {
        lista.removeIf(item -> item.getId().equals(codice));
    }

    public void cercaPerCodice(String codice) {
        lista.stream()
                .filter(item -> item.getId().equals(codice))
                .findFirst()
                .ifPresentOrElse(System.out::println, () -> System.out.println("Giocp non trovato."));
    }

    public void mostraStatistiche() {
        long nVideo = lista.stream().filter(g -> g instanceof Videogioco).count();
        long nTavolo = lista.stream().filter(g -> g instanceof GiocoDaTavolo).count();
        double media = lista.stream().mapToDouble(g -> g.getPrezzo()).average().orElse(0);

        System.out.println("Videogiochi: " + nVideo + " Tavolo: " + nTavolo);
        System.out.println("Media prezzi: " + media);

        lista.stream()
                .max(Comparator.comparingDouble(g -> g.getPrezzo()))
                .ifPresent(max -> System.out.println("Piu costoso: " + max.getTitolo()));
    }
}