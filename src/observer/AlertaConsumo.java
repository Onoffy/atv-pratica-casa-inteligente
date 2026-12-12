package observer;

import composite.Dispositivo;
import composite.ElementoCasa;
import composite.Watts;

public class AlertaConsumo implements ObservadorCasa {
    private final ElementoCasa casa;
    private final double limite;
    private boolean acimaDoLimite;

    public AlertaConsumo(ElementoCasa casa, double limite) {
        this.casa = casa;
        this.limite = limite;
    }

    @Override
    public void dispositivoMudou(Dispositivo dispositivo) {
        double consumo = casa.consumoWatts();
        boolean acima = consumo > limite;
        if (acima && !acimaDoLimite) {
            System.out.println("ALERTA: consumo de " + Watts.formatar(consumo) + " W passou do limite de " + Watts.formatar(limite) + " W");
        }
        acimaDoLimite = acima;
    }
}
