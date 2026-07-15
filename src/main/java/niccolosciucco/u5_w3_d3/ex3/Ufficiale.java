package niccolosciucco.u5_w3_d3.ex3;

public abstract class Ufficiale {
    private String ruolo;
    private double stipendio;
    private Ufficiale superiore;

    public Ufficiale(String ruolo, double stipendio) {
        this.ruolo = ruolo;
        this.stipendio = stipendio;
    }

    public void setSuperiore(Ufficiale superiore) {
        this.superiore = superiore;
    }

    public String getRuolo() {
        return ruolo;
    }

    public double getStipendio() {
        return stipendio;
    }

    public void gestisciRichiestaStipendio(double importo) {
        if (this.stipendio >= importo) {
            System.out.println("L'ufficiale con ruolo [" + ruolo + "] ha uno stipendio di " + stipendio + " €, che è >= a " + importo + " €.");
        }

        if (superiore != null) {
            superiore.gestisciRichiestaStipendio(importo);
        }
    }
}
