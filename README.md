📝 Java ToDoList — Interface Swing

Aplicação desktop de gerenciamento de tarefas desenvolvida em Java puro com interface gráfica Swing, seguindo o padrão arquitetural MVC.


📌 Sobre o Projeto
Este projeto foi desenvolvido como parte do aprendizado em Java no curso de Análise e Desenvolvimento de Sistemas. O objetivo foi construir uma aplicação desktop funcional de lista de tarefas (To-Do List), aplicando conceitos fundamentais de orientação a objetos e separação de responsabilidades com o padrão MVC (Model-View-Controller).

✅ Funcionalidades

➕ Adicionar novas tarefas
✏️ Editar tarefas existentes
🗑️ Remover tarefas
📋 Listar todas as tarefas cadastradas
🖥️ Interface gráfica desktop com Java Swing


🏗️ Arquitetura — Padrão MVC
O projeto segue o padrão MVC, organizando o código em camadas bem definidas:
Java-ToDoList-Interface-Swing/
│
├── model/          # Entidades e regras de negócio (ex: classe Tarefa)
├── view/           # Interface gráfica com Java Swing (telas e componentes visuais)
├── controller/     # Intermediário entre View e Model (lógica de controle)
├── repository/     # Acesso e persistência de dados (lista de tarefas em memória)
└── out/production/ # Arquivos compilados (.class)
Como as camadas se comunicam:
[Usuário] → [View] → [Controller] → [Repository] → [Model]
                  ←              ←               ←

🛠️ Tecnologias Utilizadas
TecnologiaUsoJavaLinguagem principalJava SwingInterface gráfica desktopIntelliJ IDEAIDE de desenvolvimentoGit & GitHubControle de versão

▶️ Como Executar
Pré-requisitos

Java JDK 21
IntelliJ IDEA (recomendado) ou qualquer IDE Java

Passos
bash# 1. Clone o repositório
git clone https://github.com/luan-845/Java-ToDoList-Interface-Swing.git

# 2. Abra o projeto no IntelliJ IDEA
# File > Open > selecione a pasta do projeto

# 3. Execute a classe principal na pasta view/
# Clique com botão direito > Run

📚 Aprendizados
Durante o desenvolvimento deste projeto, foram praticados:

Programação Orientada a Objetos (POO) em Java
Padrão arquitetural MVC — separação entre dados, lógica e interface
Command Pattern — cada ação da UI encapsulada em sua própria classe (AcaoAdicionar, AcaoRemover, AcaoLimparTudo, AcaoConcluir)
Interfaces e Polimorfismo — uso da interface Acao como contrato para todas as ações
Injeção de Dependência — TodoController injetado via construtor em cada classe de ação
Criação de interfaces gráficas com Java Swing
Organização de código em pacotes (packages)
Controle de versão com Git & GitHub


👨‍💻 Autor
Luan Gabriel

GitHub: @luan-845
Estudante de Análise e Desenvolvimento de Sistemas



💡 Projeto desenvolvido com fins educacionais, como parte da jornada de aprendizado em Java.
