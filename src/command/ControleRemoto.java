package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class ControleRemoto {
    private static final int TOTAL_BOTOES = 6;

    private final Comando[] botoes = new Comando[TOTAL_BOTOES];
    private final Deque<Comando> historico = new ArrayDeque<>();
    private final Deque<Comando> refazer = new ArrayDeque<>();

    public void definirBotao(int numero, Comando comando) {
        validar(numero);
        botoes[numero] = comando;
    }

    public void pressionar(int numero) {
        validar(numero);
        Comando comando = botoes[numero];
        if (comando == null) {
            System.out.println("Aviso: o botão " + numero + " não tem comando.");
            return;
        }
        System.out.println("Executando: " + comando.descricao());
        comando.executar();
        historico.push(comando);
        refazer.clear();
    }

    public void desfazer() {
        if (historico.isEmpty()) {
            System.out.println("Aviso: não há nada para desfazer.");
            return;
        }
        Comando comando = historico.pop();
        System.out.println("Desfazendo: " + comando.descricao());
        comando.desfazer();
        refazer.push(comando);
    }

    public void refazer() {
        if (refazer.isEmpty()) {
            System.out.println("Aviso: não há nada para refazer.");
            return;
        }
        Comando comando = refazer.pop();
        System.out.println("Refazendo: " + comando.descricao());
        comando.executar();
        historico.push(comando);
    }

    private void validar(int numero) {
        if (numero < 0 || numero >= TOTAL_BOTOES) {
            throw new IllegalArgumentException("Botão inválido: " + numero);
        }
    }
}
