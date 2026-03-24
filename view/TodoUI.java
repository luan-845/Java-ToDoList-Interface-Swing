package view;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import controller.TodoController;
import controller.action.Acao;
import controller.action.AcaoAdicionar;
import controller.action.AcaoConcluir;
import controller.action.AcaoLimparTudo;
import controller.action.AcaoRemover;

public class TodoUI	extends JFrame {

	private TodoController controller = new TodoController();


	// componentes CREATE
	private JLabel labelNomeTarefa;
	private JTextField campoNomeTarefa;
	private JButton botaoAdicionar;

	// componentes READ
	private JTable tabelaTarefas;
	private JScrollPane scrollTabela;

	// componentes UPDATE / DELETE
	private JButton botaoConcluir;
	private JButton botaoRemover;
	private JButton botaoLimparTudo;
	private JButton botaoPendente;

	public TodoUI(){
		controller = new TodoController();

		configurarJanela();
		inicializarComponentes();
		montarLayout();
		configurarAcoes();
		atualizarTabela();
	}
	private void configurarJanela() {
		setTitle("To-Do List - Luan");
		setSize(600, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
	}
	private void inicializarComponentes() {
		labelNomeTarefa = new JLabel("Nome da Tarefa:");
		campoNomeTarefa = new JTextField(20);
		botaoAdicionar = new JButton("Adicionar");

		tabelaTarefas = new JTable();
		scrollTabela = new JScrollPane(tabelaTarefas);

		botaoConcluir = new JButton("Concluir");
		botaoPendente = new JButton("Pendente");
		botaoRemover = new JButton("Remover");
		botaoLimparTudo = new JButton("Limpar Tudo");

	}
	private void montarLayout() {
		//Painel superior (CREATE)
		JPanel painelFormulario = new JPanel();
		painelFormulario.add(labelNomeTarefa);
		painelFormulario.add(campoNomeTarefa);
		painelFormulario.add(botaoAdicionar);

		//Painel central (READ)
		JPanel painelTabela = new JPanel(new BorderLayout());
		painelTabela.add(scrollTabela, BorderLayout.CENTER);

		//Painel inferior (AÇÕES)
		JPanel painelAcoes = new JPanel();
		painelAcoes.add(botaoConcluir);
		painelAcoes.add(botaoPendente);
		painelAcoes.add(botaoRemover);
		painelAcoes.add(botaoLimparTudo);

		setLayout(new BorderLayout());
		add(painelFormulario, BorderLayout.NORTH);
		add(painelTabela, BorderLayout.CENTER);
		add(painelAcoes, BorderLayout.SOUTH);

	}
	private void configurarAcoes() {

		botaoAdicionar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				String nome = campoNomeTarefa.getText();
				Acao acaoAdicionar = new AcaoAdicionar(controller, nome);
				acaoAdicionar.executar();
				atualizarTabela();	
			}
		});
		botaoConcluir.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int index = tabelaTarefas.getSelectedRow();
				if (index >= 0) {
					Acao acaoConcluir = new AcaoConcluir(controller, index);
					acaoConcluir.executar();
					atualizarTabela();
				}

			}
		});
		botaoRemover.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int index = tabelaTarefas.getSelectedRow();
				if (index >= 0) {
					Acao acaoRemover = new AcaoRemover(controller, index);
					acaoRemover.executar();
					atualizarTabela();
				}

			}
		});
		botaoLimparTudo.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				Acao acaoLimparTudo = new AcaoLimparTudo(controller);
				acaoLimparTudo.executar();
				atualizarTabela();

			}
		});
	}
	private void atualizarTabela() {
		String[] colunasTabela = {
				"tarefa","conlcuída","pendente"
		};
		Object[][] dadosTabela = new Object[controller.listar().size()][3];

		for (int i = 0; i < controller.listar().size(); i++) {
			dadosTabela[i][0] = controller.listar().get(i).getNome();
			dadosTabela[i][1] = controller.listar().get(i).isConcluida() ? "Sim" : "Não";
			dadosTabela[i][2] = controller.listar().get(i).isPendente() ? "Sim" : "Não";
		}
		tabelaTarefas.setModel(new javax.swing.table.DefaultTableModel(dadosTabela, colunasTabela));
	}
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() ->{
			new TodoUI().setVisible(true);
		});			
	}
}
