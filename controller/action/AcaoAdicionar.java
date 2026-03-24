package controller.action;

import controller.TodoController;

public class AcaoAdicionar implements Acao{
	
	private TodoController controller;
	private String nome;
	
	public AcaoAdicionar(TodoController controller, String nome) {
		this.controller = controller;
		this.nome = nome;
	}
	
	@Override
	public void executar() {
		controller.adicionar(nome);
	}
	
}
