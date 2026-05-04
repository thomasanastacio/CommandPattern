public class Main {
    public static void main(String[] args) {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        PainelControle painel = new PainelControle();

        System.out.println(" Etapa 1 — execução imediata ");
        Command cmd1 = new AdicionarTarefaCommand(gerenciador, "Estudar Command");
        Command cmd2 = new AdicionarTarefaCommand(gerenciador, "Implementar exercício");
        Command cmd3 = new ConcluirTarefaCommand(gerenciador, "Estudar Command");

        painel.executarComando(cmd1);
        painel.executarComando(cmd2);
        painel.executarComando(cmd3);

        System.out.println("\n Etapa 2 — desfazer");
        painel.desfazerUltimoComando();

        System.out.println("\n Etapa 3 — fila ");
        Command cmd4 = new AdicionarTarefaCommand(gerenciador, "Revisar Observer");
        Command cmd5 = new AdicionarTarefaCommand(gerenciador, "Estudar Chain of Responsibility");
        Command cmd6 = new ConcluirTarefaCommand(gerenciador, "Implementar exercício");

        painel.adicionarNaFila(cmd4);
        painel.adicionarNaFila(cmd5);
        painel.adicionarNaFila(cmd6);
        painel.processarFila();

        System.out.println("\n Etapa 4 — exibição final ");
        gerenciador.exibirTarefas();
    }
}