package niccolosciucco.u5_w3_d3.ex2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Pagina p1 = new Pagina(1, "Introduzione");
        Pagina p2 = new Pagina(2, "Il pattern Composite serve a...");
        Pagina p3 = new Pagina(3, "Esempio pratico");
        Pagina p4 = new Pagina(4, "Conclusioni e saluti.");

        Sezione sottoSezione = new Sezione("Sottosezione 1.1: Approfondimento");
        sottoSezione.aggiungi(p2);
        sottoSezione.aggiungi(p3);

        Sezione sezionePrincipale = new Sezione("Capitolo 1");
        sezionePrincipale.aggiungi(p1);
        sezionePrincipale.aggiungi(sottoSezione);
        sezionePrincipale.aggiungi(p4);

        Libro mioLibro = new Libro(
                "Java from 0 to 100",
                List.of("Erich Gamma", "Richard Helm"),
                39.99,
                sezionePrincipale
        );

        mioLibro.stampaLibro();
        System.out.println("Numero totale di pagine nel libro: " + mioLibro.getNumeroTotalePagine());
    }
}