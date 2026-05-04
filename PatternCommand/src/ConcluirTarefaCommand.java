public class ConcluirTarefaCommand implements Command {
    private GerenciadorTarefas gerenciador;
    private String descricao;
    private boolean estavaConcluida;

    public ConcluirTarefaCommand(GerenciadorTarefas gerenciador, String descricao) {
        this.gerenciador = gerenciador;
        this.descricao = descricao;
    }

    @Override
    public void execute() {
        estavaConcluida = false;
        gerenciador.concluirTarefa(descricao);
    }

    @Override
    public void undo() {
        gerenciador.desmarcarTarefa(descricao);
    }
}