package repository;

import java.util.ArrayList;
import java.util.List;
import model.Tarefa;

public class TarefaRepository {
	private List<Tarefa> tarefas = new ArrayList<>();
	
	// CREATE 
	public void adicionar(Tarefa tarefa) {
		tarefas.add(tarefa);
	}
	// READ 
	public List<Tarefa> listar(){
		return tarefas;
	}
	// UPDATE
	public void marcarComoConcluida(int index) {
		tarefas.get(index).setConcluida(true);
	}
	//DELETE
	public void remover(int index) {
		tarefas.remove(index);
	}
	//CLEAN ALL
	public void limparTudo() {
		tarefas.clear();
	}
	
}

