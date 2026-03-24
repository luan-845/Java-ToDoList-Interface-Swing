package controller.action;

import controller.TodoController;

public class AcaoLimparTudo implements Acao {
	private TodoController controller;
	
	public AcaoLimparTudo(TodoController controller) {
		this.controller = controller;
	}
	@Override
	public void executar() {
		controller.limpar();
	}
}
