package command;

import composite.ElementoCasa;

public class DesligarComando extends ComandoDeEstado {

    public DesligarComando(ElementoCasa alvo) {
        super(alvo);
    }

    @Override
    protected void aplicar() {
        alvo.desligar();
    }

    @Override
    public String descricao() {
        return "Desligar " + alvo.nome();
    }
}
