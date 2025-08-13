package DesenhoAPI;

interface DesenhoAPI {
    void desenharCirculo(double x, double y, double raio);
}

// Implementação concreta da API
class OpenGLAPI implements DesenhoAPI {
    public void desenharCirculo(double x, double y, double raio) {
        System.out.println("Desenhando círculo com OpenGL na posição (" + x + ", " + y + ") com raio " + raio);
    }
}
 
// Abstração
abstract class Forma {
    protected DesenhoAPI api;

    protected Forma(DesenhoAPI api) {
        this.api = api;
    }

    public abstract void desenhar();
}

// Abstração refinada
class Circulo extends Forma {
    private double x, y, raio;

    public Circulo(double x, double y, double raio, DesenhoAPI api) {
        super(api);
        this.x = x;
        this.y = y;
        this.raio = raio;
    }

    public void desenhar() {
        api.desenharCirculo(x, y, raio);
    }
}

public class Main {
    public static void main(String[] args) {
        DesenhoAPI api = new OpenGLAPI();
        Forma circulo = new Circulo(100, 200, 50, api);

        circulo.desenhar();
    }
}
