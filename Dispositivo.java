package Dispositivo;

interface Dispositivo {
    void ligar();
    void desligar();
    void setVolume(int volume);
}

// implementando os métodos da interface
class TV implements Dispositivo {
    public void ligar() { System.out.println("TV ligada."); }
    public void desligar() { System.out.println("TV desligada."); }
    public void setVolume(int volume) {
        System.out.println("Volume da TV: " + volume);
    } 
}

// guardando a referência ao Dispositivo
abstract class Controle {
    protected Dispositivo dispositivo;

    public Controle(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public abstract void ligar();
    public abstract void desligar();
}

// extendendo e adicionando funcionalidades extras
class ControleAvancado extends Controle {
    public ControleAvancado(Dispositivo dispositivo) {
        super(dispositivo);
    }

    public void ligar() { dispositivo.ligar(); }
    public void desligar() { dispositivo.desligar(); }
    public void mutar() { dispositivo.setVolume(0); }
}

public class Main {
    public static void main(String[] args) {
        Dispositivo tv = new TV();
        Controle controle = new ControleAvancado(tv);

        controle.ligar();                       // TV ligada.
        ((ControleAvancado) controle).mutar();  // Volume da TV: 0
        controle.desligar();                    // TV desligada.
    }
}
