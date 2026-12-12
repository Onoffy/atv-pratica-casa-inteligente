package command;

import java.util.LinkedHashMap;
import java.util.Map;

import composite.Dispositivo;
import composite.ElementoCasa;

abstract class ComandoDeEstado implements Comando {
    protected final ElementoCasa alvo;
    private final Map<Dispositivo, Boolean> estadosAnteriores = new LinkedHashMap<>();

    protected ComandoDeEstado(ElementoCasa alvo) {
        this.alvo = alvo;
    }

    @Override
    public void executar() {
        estadosAnteriores.clear();
        for (Dispositivo d : alvo.dispositivos()) {
            estadosAnteriores.put(d, d.estaLigado());
        }
        aplicar();
    }

    @Override
    public void desfazer() {
        for (Map.Entry<Dispositivo, Boolean> entrada : estadosAnteriores.entrySet()) {
            if (entrada.getValue()) {
                entrada.getKey().ligar();
            } else {
                entrada.getKey().desligar();
            }
        }
    }

    protected abstract void aplicar();
}
