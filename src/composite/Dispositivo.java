package composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import observer.ObservadorCasa;

public abstract class Dispositivo implements ElementoCasa {
    private final String nome;
    private final double potencia;
    private boolean ligado;
    private final List<ObservadorCasa> observadores = new ArrayList<>();

    protected Dispositivo(String nome, double potencia) {
        this.nome = nome;
        this.potencia = potencia;
    }

    @Override
    public String nome() {
        return nome;
    }

    public boolean estaLigado() {
        return ligado;
    }

    @Override
    public void ligar() {
        alterarEstado(true);
    }

    @Override
    public void desligar() {
        alterarEstado(false);
    }

    @Override
    public double consumoWatts() {
        return ligado ? potencia : 0;
    }

    @Override
    public void exibir(int nivel) {
        System.out.println(recuo(nivel) + nome + " [" + (ligado ? "ligado" : "desligado") + "]");
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa observadorCasa) {
        inscrever(observadorCasa);
    }

    @Override
    public List<Dispositivo> dispositivos() {
        return Collections.singletonList(this);
    }

    public void inscrever(ObservadorCasa o) {
        if (!observadores.contains(o)) {
            observadores.add(o);
        }
    }

    private void alterarEstado(boolean novoEstado) {
        if (ligado == novoEstado) {
            return;
        }
        ligado = novoEstado;
        notificar();
    }

    private void notificar() {
        for (ObservadorCasa o : new ArrayList<>(observadores)) {
            o.dispositivoMudou(this);
        }
    }

    static String recuo(int nivel) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nivel; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }
}
