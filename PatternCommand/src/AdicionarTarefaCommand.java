public class AdicionarTarefaCommand implements Command {
    private GerenciadorTarefas gerenciador;
    private String descricao;
    private Tarefa tarefaAdicionada;

    public AdicionarTarefaCommand(GerenciadorTarefas gerenciador, String descricao) {
        this.gerenciador = gerenciador;
        this.descricao = descricao;
    }

    @Override
    public void execute() {
        tarefaAdicionada = new Tarefa(descricao);
        gerenciador.adicionarTarefa(descricao);
    }

    @Override
    public void undo() {
        if (tarefaAdicionada != null) {
            gerenciador.removerTarefaEspecifica(descricao);
            System.out.println("Desfazendo adição da tarefa: " + descricao);
        }
    }
}