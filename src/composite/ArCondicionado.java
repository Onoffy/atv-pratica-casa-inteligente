package composite;

public class ArCondicionado extends Dispositivo {
    private int temperatura = 24;

    public ArCondicionado(String nome) {
        super(nome, 1200);
    }

    public int temperatura() {
        return temperatura;
    }

    public void definirTemperatura(int graus) {
        this.temperatura = graus;
    }
}
