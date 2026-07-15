package niccolosciucco.u5_w3_d3.ex2;

public class Pagina implements ElementoLibro {
    private int numeroPagina;
    private String contenuto;

    public Pagina(int numeroPagina, String contenuto) {
        this.numeroPagina = numeroPagina;
        this.contenuto = contenuto;
    }

    @Override
    public void stampa() {
        System.out.println("Pagina " + numeroPagina + ": " + contenuto);
    }

    @Override
    public int getNumeroPagine() {
        return 1;
    }
}