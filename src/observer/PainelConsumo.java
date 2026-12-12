package observer;

import composite.Dispositivo;
import composite.ElementoCasa;
import composite.Watts;

public class PainelConsumo implements ObservadorCasa {
    private final ElementoCasa casa;

    public PainelConsumo(ElementoCasa casa) {
        this.casa = casa;
    }

    @Override
    public void dispositivoMudou(Dispositivo dispositivo) {
        System.out.println("Painel: consumo total = " + Watts.formatar(casa.consumoWatts()) + " W");
    }
}
