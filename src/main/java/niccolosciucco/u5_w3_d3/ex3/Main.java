package niccolosciucco.u5_w3_d3.ex3;

public class Main {
    public static void main(String[] args) {
        Ufficiale tenente = new Tenente();
        Ufficiale capitano = new Capitano();
        Ufficiale maggiore = new Maggiore();
        Ufficiale colonnello = new Colonnello();
        Ufficiale generale = new Generale();

        tenente.setSuperiore(capitano);
        capitano.setSuperiore(maggiore);
        maggiore.setSuperiore(colonnello);
        colonnello.setSuperiore(generale);

        System.out.println("--- Richiesta per stipendi di almeno 2500 € ---");
        tenente.gestisciRichiestaStipendio(2500.0);

        System.out.println("\n--- Richiesta per stipendi di almeno 4500 € ---");
        tenente.gestisciRichiestaStipendio(4500.0);

        System.out.println("\n--- Richiesta per stipendi di almeno 500 € ---");
        tenente.gestisciRichiestaStipendio(500.0);
    }
}
