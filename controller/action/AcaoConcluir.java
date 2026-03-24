package controller.action;

import controller.TodoController;

public class AcaoConcluir implements Acao{
	
	private TodoController controller;
	private int index;
	
	public AcaoConcluir(TodoController controller, int index) {
		this.controller = controller;
		this.index = index;
	}
	
	@Override
	public void executar() {
		controller.concluir(index);
	}
}

