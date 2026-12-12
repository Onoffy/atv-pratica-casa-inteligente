package composite;

import java.util.ArrayList;
import java.util.List;

import observer.ObservadorCasa;

public class Grupo implements ElementoCasa {
    private final String nome;
    private final List<ElementoCasa> filhos = new ArrayList<>();

    public Grupo(String nome) {
        this.nome = nome;
    }

    @Override
    public String nome() {
        return nome;
    }

    public void adicionar(ElementoCasa elemento) {
        if (elemento == this) {
            throw new IllegalArgumentException("Um grupo não pode ser adicionado dentro de si mesmo.");
        }
        filhos.add(elemento);
    }

    @Override
    public void ligar() {
        for (ElementoCasa filho : new ArrayList<>(filhos)) {
            filho.ligar();
        }
    }

    @Override
    public void desligar() {
        for (ElementoCasa filho : new ArrayList<>(filhos)) {
            filho.desligar();
        }
    }

    @Override
    public double consumoWatts() {
        double total = 0;
        for (ElementoCasa filho : filhos) {
            total += filho.consumoWatts();
        }
        return total;
    }

    @Override
    public void exibir(int nivel) {
        System.out.println(Dispositivo.recuo(nivel) + nome + " (" + Watts.formatar(consumoWatts()) + " W)");
        for (ElementoCasa filho : filhos) {
            filho.exibir(nivel + 1);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa observadorCasa) {
        for (ElementoCasa filho : filhos) {
            filho.inscreverEmTodos(observadorCasa);
        }
    }

    @Override
    public List<Dispositivo> dispositivos() {
        List<Dispositivo> todos = new ArrayList<>();
        for (ElementoCasa filho : filhos) {
            todos.addAll(filho.dispositivos());
        }
        return todos;
    }
}
