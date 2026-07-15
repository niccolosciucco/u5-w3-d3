package niccolosciucco.u5_w3_d3.ex2;

import java.util.List;

public class Libro {
    private String titolo;
    private List<String> autori;
    private double prezzo;
    private Sezione contenutoPrincipale;

    public Libro(String titolo, List<String> autori, double prezzo, Sezione contenutoPrincipale) {
        this.titolo = titolo;
        this.autori = autori;
        this.prezzo = prezzo;
        this.contenutoPrincipale = contenutoPrincipale;
    }

    public void stampaLibro() {
        System.out.println("LIBRO: " + titolo);
        System.out.println("Autori: " + String.join(", ", autori));
        System.out.println("Prezzo: " + prezzo + "€");
        contenutoPrincipale.stampa();
    }

    public int getNumeroTotalePagine() {
        return contenutoPrincipale.getNumeroPagine();
    }

    public List<String> getAutori() {
        return autori;
    }

    public double getPrezzo() {
        return prezzo;
    }
}