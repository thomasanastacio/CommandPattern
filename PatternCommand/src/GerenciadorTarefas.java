import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(String descricao) {
        tarefas.add(new Tarefa(descricao));
        System.out.println("Tarefa adicionada: " + descricao);
    }

    public void removerUltimaTarefa() {
        if (!tarefas.isEmpty()) {
            Tarefa removida = tarefas.remove(tarefas.size() - 1);
            System.out.println("Tarefa removida: " + removida.getDescricao());
        }
    }

    public void removerTarefaEspecifica(String descricao) {
        for (int i = 0; i < tarefas.size(); i++) {
            if (tarefas.get(i).getDescricao().equals(descricao)) {
                tarefas.remove(i);
                System.out.println("Tarefa removida no undo: " + descricao);
                return;
            }
        }
    }

    public Tarefa getUltimaTarefa() {
        if (!tarefas.isEmpty()) {
            return tarefas.get(tarefas.size() - 1);
        }
        return null;
    }

    public void concluirTarefa(String descricao) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getDescricao().equals(descricao)) {
                tarefa.setConcluida(true);
                System.out.println("Tarefa concluída: " + descricao);
                return;
            }
        }
        System.out.println("Tarefa não encontrada: " + descricao);
    }

    public void desmarcarTarefa(String descricao) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getDescricao().equals(descricao)) {
                tarefa.setConcluida(false);
                System.out.println("Tarefa voltou para pendente: " + descricao);
                return;
            }
        }
    }

    public void exibirTarefas() {
        System.out.println("\n Lista final de tarefas");
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
        } else {
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println((i + 1) + ". " + tarefas.get(i));
            }
        }
    }
}