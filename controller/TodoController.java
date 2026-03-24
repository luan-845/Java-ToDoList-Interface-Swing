package controller;

import model.Tarefa;
import repository.TarefaRepository;

public class TodoController {
	private TarefaRepository repository = new TarefaRepository(); 
	
	public void adicionar(String nome) {
		if (!nome.isEmpty()) {
			repository.adicionar(new Tarefa(nome));
		}
	}
	public void concluir(int index) {	
		repository.marcarComoConcluida(index);
	}
	public void remover(int index) {
		repository.remover(index);
	}
	public void limpar() {
		repository.limparTudo();
	}
	public java.util.List<Tarefa> listar(){
		return repository.listar();
	}
}
