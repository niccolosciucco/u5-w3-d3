package niccolosciucco.u5_w3_d3.ex2;

import java.util.ArrayList;
import java.util.List;

public class Sezione implements ElementoLibro {
    private String titolo;
    private List<ElementoLibro> sottoElementi = new ArrayList<>();

    public Sezione(String titolo) {
        this.titolo = titolo;
    }

    public void aggiungi(ElementoLibro elemento) {
        sottoElementi.add(elemento);
    }

    public void rimuovi(ElementoLibro elemento) {
        sottoElementi.remove(elemento);
    }

    @Override
    public void stampa() {
        System.out.println("\n--- Inizio Sezione: " + titolo + " ---");
        for (ElementoLibro el : sottoElementi) {
            el.stampa();
        }
        System.out.println("--- Fine Sezione: " + titolo + " ---\n");
    }

    @Override
    public int getNumeroPagine() {
        int totalePagine = 0;
        for (ElementoLibro el : sottoElementi) {
            totalePagine += el.getNumeroPagine();
        }
        return totalePagine;
    }
}
