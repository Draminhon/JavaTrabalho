package Casa;

class Casa {
    public String paredes;
    public String portas;
    public String janelas;
    public boolean temGaragem;
    public boolean temJardim;
    public boolean temPiscina;

    public String toString() {
        return "Casa.Casa {" +
               "paredes='" + paredes + '\\' +
               ", portas='" + portas + '\\' +
               ", janelas='" + janelas + '\\' +
               ", garagem=" + temGaragem +
               ", jardim=" + temJardim +
               ", piscina=" + temPiscina +
               '}'; 
    }
}

interface CasaBuilder {
    void construirParedes();
    void construirPortas();
    void construirJanelas();
    void construirGaragem();
    void construirJardim();
    void construirPiscina();
    Casa getResultado();
}

class CabanaBuilder implements CasaBuilder {
    private Casa casa = new Casa();

    public void construirParedes() { casa.paredes = "Madeira simples"; }
    public void construirPortas() { casa.portas = "Porta de madeira"; }
    public void construirJanelas() { casa.janelas = "Janelas pequenas de vidro"; }
    public void construirGaragem() { casa.temGaragem = false; }
    public void construirJardim() { casa.temJardim = false; }
    public void construirPiscina() { casa.temPiscina = false; }

    public Casa getResultado() { return casa; }
}

class PalacioBuilder implements CasaBuilder {
    private Casa casa = new Casa();

    public void construirParedes() { casa.paredes = "Pedra ornamentada"; }
    public void construirPortas() { casa.portas = "Portas duplas de carvalho"; }
    public void construirJanelas() { casa.janelas = "Grandes janelas com vitrais"; }
    public void construirGaragem() { casa.temGaragem = true; }
    public void construirJardim() { casa.temJardim = true; }
    public void construirPiscina() { casa.temPiscina = true; }

    public Casa getResultado() { return casa; }
}

class Engenheiro {
    private CasaBuilder builder;

    public Engenheiro(CasaBuilder builder) {
        this.builder = builder;
    }

    public void construirCasaPadrao() {
        builder.construirParedes();
        builder.construirPortas();
        builder.construirJanelas();
        builder.construirGaragem();
        builder.construirJardim();
        builder.construirPiscina();
    }

    public Casa getCasa() {
        return builder.getResultado();
    }
}

public class Main {
    public static void main(String[] args) {
        CasaBuilder cabanaBuilder = new CabanaBuilder();
        Engenheiro engenheiro1 = new Engenheiro(cabanaBuilder);
        engenheiro1.construirCasaPadrao();
        Casa cabana = engenheiro1.getCasa();
        System.out.println("Cabana: " + cabana);

        CasaBuilder palacioBuilder = new PalacioBuilder();
        Engenheiro engenheiro2 = new Engenheiro(palacioBuilder);
        engenheiro2.construirCasaPadrao();
        Casa palacio = engenheiro2.getCasa();
        System.out.println("Palácio: " + palacio);
    }
}

