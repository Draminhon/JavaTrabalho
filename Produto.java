package Produto;

// Produto
class Carro {
    private String motor;
    private String cor;
    private int portas;

    public void setMotor(String motor) { this.motor = motor; }
    public void setCor(String cor) { this.cor = cor; }
    public void setPortas(int portas) { this.portas = portas; }

    public String toString() {
        return "Carro: motor=" + motor + ", cor=" + cor + ", portas=" + portas;
    }
} 

// Builder
interface CarroBuilder {
    void buildMotor();
    void buildCor();
    void buildPortas();
    Carro getCarro();
}

// ConcreteBuilder - Esportivo
class CarroEsportivoBuilder implements CarroBuilder {
    private Carro carro = new Carro();

    public void buildMotor() { carro.setMotor("V8"); }
    public void buildCor() { carro.setCor("Vermelho"); }
    public void buildPortas() { carro.setPortas(2); }
    public Carro getCarro() { return carro; }
}

// ConcreteBuilder - SUV
class CarroSUVBuilder implements CarroBuilder {
    private Carro carro = new Carro();

    public void buildMotor() { carro.setMotor("2.0 Turbo"); }
    public void buildCor() { carro.setCor("Cinza Escuro"); }
    public void buildPortas() { carro.setPortas(4); }
    public Carro getCarro() { return carro; }
}

// ConcreteBuilder - Luxo
class CarroLuxoBuilder implements CarroBuilder {
    private Carro carro = new Carro();

    public void buildMotor() { carro.setMotor("V6 híbrido"); }
    public void buildCor() { carro.setCor("Preto Metálico"); }
    public void buildPortas() { carro.setPortas(4); }
    public Carro getCarro() { return carro; }
}

// Diretor
class Diretor {
    private CarroBuilder builder;

    public Diretor(CarroBuilder builder) {
        this.builder = builder;
    }

    public Carro construirCarro() {
        builder.buildMotor();
        builder.buildCor();
        builder.buildPortas();
        return builder.getCarro();
    }
}

// Classe principal
public class Main {
    public static void main(String[] args) {
        Diretor diretor;

        diretor = new Diretor(new CarroEsportivoBuilder());
        Carro carroEsportivo = diretor.construirCarro();
        System.out.println("Esportivo: " + carroEsportivo);

        diretor = new Diretor(new CarroSUVBuilder());
        Carro carroSUV = diretor.construirCarro();
        System.out.println("SUV: " + carroSUV);

        diretor = new Diretor(new CarroLuxoBuilder());
        Carro carroLuxo = diretor.construirCarro();
        System.out.println("Luxo: " + carroLuxo);
    }
}
