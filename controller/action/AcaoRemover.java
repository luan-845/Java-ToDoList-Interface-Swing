package controller.action;

import controller.TodoController;

public class AcaoRemover implements Acao {
	
	private TodoController controller;
	private int index;
	
	public AcaoRemover(TodoController controller, int index) {
		this.controller = controller;
		this.index = index;
	}
	
	@Override
	public void executar() {
		controller.remover(index);
	}
}
