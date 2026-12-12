import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Arrays;

import command.AjustarTemperaturaComando;
import command.Comando;
import command.ControleRemoto;
import command.DesligarComando;
import command.LigarComando;
import command.MacroComando;
import composite.ArCondicionado;
import composite.Grupo;
import composite.Lampada;
import composite.Televisao;
import observer.AlertaConsumo;
import observer.LogEventos;
import observer.PainelConsumo;

public class Main {

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, "UTF-8"));

        Grupo casa = new Grupo("Casa");
        Grupo terreo = new Grupo("Térreo");
        Grupo sala = new Grupo("Sala");
        Grupo cozinha = new Grupo("Cozinha");
        Grupo andarSuperior = new Grupo("Andar superior");
        Grupo quarto = new Grupo("Quarto");

        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        Televisao tvSala = new Televisao("TV da sala");
        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado arQuarto = new ArCondicionado("Ar do quarto");

        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);
        cozinha.adicionar(lampadaCozinha);
        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(arQuarto);
        terreo.adicionar(sala);
        terreo.adicionar(cozinha);
        andarSuperior.adicionar(quarto);
        casa.adicionar(terreo);
        casa.adicionar(andarSuperior);

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        AlertaConsumo alerta = new AlertaConsumo(casa, 1000);
        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        Comando boaNoite = new MacroComando("Cena Boa noite", Arrays.<Comando>asList(
                new DesligarComando(terreo),
                new DesligarComando(lampadaQuarto),
                new AjustarTemperaturaComando(arQuarto, 22),
                new LigarComando(arQuarto)));

        ControleRemoto controle = new ControleRemoto();
        controle.definirBotao(0, new LigarComando(sala));
        controle.definirBotao(1, new LigarComando(lampadaCozinha));
        controle.definirBotao(2, boaNoite);
        controle.definirBotao(3, new AjustarTemperaturaComando(arQuarto, 18));

        System.out.println("=== Estrutura inicial ===");
        casa.exibir(0);

        System.out.println();
        System.out.println("=== Uma noite na casa ===");

        passo(1, "Início", casa, arQuarto);

        System.out.println("-- Passo 2: pressionar(0)");
        controle.pressionar(0);
        resumo(casa, arQuarto);

        System.out.println("-- Passo 3: pressionar(1)");
        controle.pressionar(1);
        resumo(casa, arQuarto);

        System.out.println("-- Passo 4: pressionar(2)");
        controle.pressionar(2);
        resumo(casa, arQuarto);

        System.out.println("-- Passo 5: desfazer()");
        controle.desfazer();
        resumo(casa, arQuarto);

        System.out.println("-- Passo 6: refazer()");
        controle.refazer();
        resumo(casa, arQuarto);

        System.out.println("-- Passo 7: pressionar(3)");
        controle.pressionar(3);
        resumo(casa, arQuarto);
        controle.refazer();

        System.out.println("-- Passo 8: desfazer()");
        controle.desfazer();
        resumo(casa, arQuarto);

        System.out.println("-- Passo 9: desfazer()");
        controle.desfazer();
        resumo(casa, arQuarto);

        System.out.println("-- Passo 10: desfazer() duas vezes");
        controle.desfazer();
        controle.desfazer();
        resumo(casa, arQuarto);

        System.out.println("-- Passo 11: desfazer()");
        controle.desfazer();
        resumo(casa, arQuarto);

        System.out.println();
        System.out.println("=== Estrutura final ===");
        casa.exibir(0);

        System.out.println();
        System.out.println("=== Log de eventos ===");
        log.imprimir();
    }

    private static void passo(int numero, String acao, Grupo casa, ArCondicionado ar) {
        System.out.println("-- Passo " + numero + ": " + acao);
        resumo(casa, ar);
    }

    private static void resumo(Grupo casa, ArCondicionado ar) {
        System.out.println("Consumo total: " + composite.Watts.formatar(casa.consumoWatts())
                + " W | " + ar.nome() + ": " + ar.temperatura() + " °C");
    }
}
