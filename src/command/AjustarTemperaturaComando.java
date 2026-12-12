package command;

import composite.ArCondicionado;

public class AjustarTemperaturaComando implements Comando {
    private final ArCondicionado ar;
    private final int graus;
    private int temperaturaAnterior;

    public AjustarTemperaturaComando(ArCondicionado ar, int graus) {
        this.ar = ar;
        this.graus = graus;
        this.temperaturaAnterior = ar.temperatura();
    }

    @Override
    public void executar() {
        temperaturaAnterior = ar.temperatura();
        ar.definirTemperatura(graus);
    }

    @Override
    public void desfazer() {
        ar.definirTemperatura(temperaturaAnterior);
    }

    @Override
    public String descricao() {
        return "Ajustar " + ar.nome() + " para " + graus + " °C";
    }
}
