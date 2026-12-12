package command;

import composite.ElementoCasa;

public class LigarComando extends ComandoDeEstado {

    public LigarComando(ElementoCasa alvo) {
        super(alvo);
    }

    @Override
    protected void aplicar() {
        alvo.ligar();
    }

    @Override
    public String descricao() {
        return "Ligar " + alvo.nome();
    }
}
