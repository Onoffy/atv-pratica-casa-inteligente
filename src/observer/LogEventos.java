package observer;

import java.util.ArrayList;
import java.util.List;

import composite.Dispositivo;

public class LogEventos implements ObservadorCasa {
    private final List<String> eventos = new ArrayList<>();

    @Override
    public void dispositivoMudou(Dispositivo dispositivo) {
        eventos.add(dispositivo.nome() + ": " + (dispositivo.estaLigado() ? "ligado" : "desligado"));
    }

    public void imprimir() {
        for (String evento : eventos) {
            System.out.println(evento);
        }
    }
}
