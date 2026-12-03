package Entidades;

import java.util.Scanner;

public class Menu {
	private GerenciaAluno ga;
	private GerenciaInstrutor gi;

	// instanciação das classes para utilização dos metodos
	public Menu(GerenciaAluno ga, GerenciaInstrutor gi) {
		this.ga = ga;
		this.gi = gi;
	}

	// execução do Menu Principal chamando os métodos
	public void executaMenu() {
		Scanner sc = new Scanner(System.in);
		int opInicial;
		do {
			mostraMenuInicial();
			opInicial = sc.nextInt();
			sc.nextLine();
			switch (opInicial) {
			case 1:
				menuAlunos(sc);
				break;
			case 2:
				menuInstrutores(sc);
				break;
			case 3:
				System.out.println("Volte sempre!");
				break;
			default:
				System.out.println("Selecione uma das três opções");
			}
		} while (opInicial != 3);

	}

	// executa as operações de instrutores
	private void menuInstrutores(Scanner sc) {
		int opcao;
		do {
			mostraMenu();
			opcao = sc.nextInt();
			sc.nextLine();
			switch (opcao) {
			case 1:
				cadastraInstrutor(sc);
				break;
			case 2:
				alteraDadoPorCpfInstrutor(sc);
				break;
			case 3:
				excluiPorCpfInstrutor(sc);
				break;
			case 4:
				gi.mostraInstrutores();
				break;
			case 5:
				consultaPorCpfInstrutor(sc);
				break;
			case 6:
				gi.listaOrdenaNome();
				break;
			case 7:
				System.out.println("Saindo...");
				break;
			default:
				System.out.println("Selecione uma das opções acima: ");
			}
		} while (opcao != 7);
	}

	// executa as operações de alunos
	private void menuAlunos(Scanner sc) {
		int opcao;
		do {
			mostraMenu();
			opcao = sc.nextInt();
			sc.nextLine();
			switch (opcao) {
			case 1:
				cadastraAluno(sc);
				break;
			case 2:
				alteraDadoPorCpf(sc);
				break;
			case 3:
				excluiPorCpf(sc);
				break;
			case 4:
				ga.mostraAlunos();
				break;
			case 5:
				consultaPorCpf(sc);
				break;
			case 6:
				ga.listaOrdenaNome();
				break;
			case 7:
				System.out.println("Saindo...");
				break;
			default:
				System.out.println("Selecione uma das opções acima: ");
			}

		} while (opcao != 7);
	}

	// mostra o menu inicial
	public void mostraMenuInicial() {
		System.out.println("=========================");
		System.out.println("       MENU INICIAL      ");
		System.out.println("=========================");
		System.out.println("Selecione qual deseja gerenciar: ");
		System.out.println("(1) Alunos");
		System.out.println("(2) Instrutores");
		System.out.println("(3) Sair");
	}

	// menu principal
	public void mostraMenu() {
		System.out.println("================================");
		System.out.println("      ACADEMIA BE FITNESS       ");
		System.out.println("================================");
		System.out.println(" O que deseja fazer?");
		System.out.println(" (1) Realizar cadastro");
		System.out.println(" (2) Alterar cadastro");
		System.out.println(" (3) Excluir cadastro");
		System.out.println(" (4) Listagem cadastros");
		System.out.println(" (5) Buscar por CPF");
		System.out.println(" (6) Listagem ordenada");
		System.out.println(" (7) Sair");
	}

	// mostra os planos com os valores disponíveis
	private void mostraPlanos() {
		System.out.println("===================");
		System.out.println("      PLANOS       ");
		System.out.println("===================");

		System.out.printf("%-3s %-12s %-12s%n", "COD", "NOME", "VALOR MENSAL ");
		int i = 1;
		for (TipoPlano tp : TipoPlano.values()) {
			System.out.printf("%-3d %-12s %-12.2f%n", i, tp.name(), tp.getValorMensal());
			i++;
		}
	}

	// mostra os períodos dos planos
	private void mostraDuracoes() {
		System.out.println("==========================");
		System.out.println("      DURACAO PLANOS      ");
		System.out.println("==========================");

		System.out.printf("%-3s %-12s %-12s%n", "COD", "DURACAO", "DESCONTO");
		System.out.printf("%-3s %-12s %-12s%n", "1", "Mensal", "0%");
		System.out.printf("%-3s %-12s %-12s%n", "2", "Trimestral", "5%");
		System.out.printf("%-3s %-12s %-12s%n", "3", "Semestral", "10%");
		System.out.printf("%-3s %-12s %-12s%n", "4", "Anual", "15%");
	}

	// realiza a conversão da opção selecionada do período para a quantidade de
	// meses
	private int conversaoDuracao(int opcao) {
		switch (opcao) {
		case 1:
			return 1;
		case 2:
			return 3;
		case 3:
			return 6;
		case 4:
			return 12;
		default:
			throw new IllegalArgumentException("Valor digitado incorretamente.");
		}
	}

	// converte a opção do plano em um enum que retorna os planos cadastrado
	private TipoPlano conversaoTipoPlano(int opcao) {
		switch (opcao) {
		case 1:
			return TipoPlano.BASICO;
		case 2:
			return TipoPlano.PRATA;
		case 3:
			return TipoPlano.GOLD;
		default:
			throw new IllegalArgumentException("Valor inválido");
		}
	}

	// faz a leitura do plano selecionado e chama o metodo de coversão de plano
	private TipoPlano lerTipoPlano(Scanner sc) {
		mostraPlanos();
		System.out.println("Escolha um plano: ");
		int plano = sc.nextInt();
		while (plano < 1 || plano > 3) {
			System.out.println("Escolha uma das opções acima: ");
			plano = sc.nextInt();
		}
		return conversaoTipoPlano(plano);
	}

	// faz a leitura do período selecionado e chama o metodo de coversão de período
	private int lerDuracao(Scanner sc) {
		mostraDuracoes();
		System.out.println("Escolha um período: ");
		int duracao = sc.nextInt();
		sc.nextLine();
		while (duracao < 1 || duracao > 4) {
			System.out.println("Escolha uma das opções acima: ");
			duracao = sc.nextInt();
			sc.nextLine();
		}
		return conversaoDuracao(duracao);

	}

	// pede o CPF do instrutor e devolve o instrutor encontrado (ou null se não
	// houver)
	private Instrutor lerInstrutor(Scanner sc) {
		gi.mostraInstrutoresParaAluno();

		System.out.println("Informe o código do instrutor (0 para nenhum): ");
		int codigo = sc.nextInt();
		sc.nextLine();

		if (codigo == 0) {
			return null;
		}

		Instrutor instrutor = gi.buscaPorCodigo(codigo);

		if (instrutor == null) {
			System.out.println("Código inválido!");
		}

		return instrutor;
	}

	// método para cadastrar o aluno
	public void cadastraAluno(Scanner sc) {
		System.out.print("Informe o nome: ");
		String nome = sc.nextLine();
		System.out.print("Informe o sobrenome: ");
		String sobrenome = sc.nextLine();
		System.out.print("Informe a idade:");
		int idade = sc.nextInt();
		sc.nextLine();
		System.out.print("Informe o cpf: ");
		String cpf = sc.nextLine();
		System.out.print("Informe seu peso: ");
		double peso = sc.nextDouble();
		sc.nextLine();
		TipoPlano tp = lerTipoPlano(sc);
		int periodo = lerDuracao(sc);
		Plano plano = new Plano(tp, periodo);
		Aluno aluno = new Aluno(nome, sobrenome, idade, cpf, peso, plano);
		aluno.setInstrutor(lerInstrutor(sc));
		ga.cadastrarAluno(aluno);
		System.out.println("Cadastrado com sucesso!");
	}

	// método para cadastrar o instrutor
	private void cadastraInstrutor(Scanner sc) {
		System.out.print("Informe o nome: ");
		String nome = sc.nextLine();
		System.out.print("Informe o sobrenome: ");
		String sobrenome = sc.nextLine();
		System.out.print("Informe a idade:");
		int idade = sc.nextInt();
		sc.nextLine();
		System.out.print("Informe o cpf: ");
		String cpf = sc.nextLine();
		System.out.print("Informe o salário: ");
		double salario = sc.nextDouble();
		sc.nextLine();
		gi.cadastrarInstrutor(new Instrutor(nome, sobrenome, idade, cpf, salario));
		System.out.println("Cadastrado com sucesso!");
	}

	// método para excluir os dados do aluno pelo CPF
	private void excluiPorCpf(Scanner sc) {
		System.out.print("Informe o CPF do aluno a ser excluído: ");
		String cpf = sc.nextLine();
		Aluno aluno = ga.buscaPorCpf(cpf);
		if (aluno == null) {
			System.out.println("Aluno não encontrado.");
		} else {
			System.out.println(aluno);
			System.out.print("Tem certeza que deseja excluir? (S/N) ");
			String decisao = sc.nextLine();
			if (decisao.equalsIgnoreCase("S")) {
				ga.removerAluno(aluno);
				System.out.println("Cadastro excluído com sucesso.");
			} else {
				System.out.println("Operação cancelada");
			}
		}
	}

	// método para excluir os dados do instrutor pelo CPF
	private void excluiPorCpfInstrutor(Scanner sc) {
		System.out.print("Informe o CPF do instrutor a ser excluído: ");
		String cpf = sc.nextLine();
		Instrutor instrutor = gi.buscaPorCpf(cpf);
		if (instrutor == null) {
			System.out.println("Instrutor não encontrado.");
		} else {
			System.out.println(instrutor);
			System.out.print("Tem certeza que deseja excluir? (S/N) ");
			String decisao = sc.nextLine();
			if (decisao.equalsIgnoreCase("S")) {
				gi.removerInstrutor(instrutor);
				ga.desvinculaInstrutor(instrutor);
				System.out.println("Cadastro excluído com sucesso.");
			} else {
				System.out.println("Operação cancelada");
			}
		}
	}

	// método para consultar o aluno pelo CPF
	private void consultaPorCpf(Scanner sc) {
		System.out.println("Digite o CPF do aluno:");
		String cpf = sc.nextLine();
		Aluno aluno = ga.buscaPorCpf(cpf);
		if (aluno == null) {
			System.out.println("Aluno não encontrado.");
		} else {
			ga.cabecalhoAlunos();
			ga.mostraDadosAluno(aluno);
		}
	}

	// método para consultar o Instrutor pelo CPF
	private void consultaPorCpfInstrutor(Scanner sc) {
		System.out.println("Digite o CPF do Instrutor:");
		String cpf = sc.nextLine();
		Instrutor instrutor = gi.buscaPorCpf(cpf);
		if (instrutor == null) {
			System.out.println("Instrutor não encontrado.");
		} else {
			gi.cabecalhoInstrutores();
			gi.mostraDadosInstrutor(instrutor);
		}
	}

	// método para realizar a alteração do dado do instrutor por cpf
	private void alteraDadoPorCpfInstrutor(Scanner sc) {
		System.out.println("Digite o CPF do Instrutor a ser alterado: ");
		String cpf = sc.nextLine();
		Instrutor instrutor = gi.buscaPorCpf(cpf);
		int opcao = 0;
		if (instrutor == null) {
			System.out.println("Instrutor não encontrado.");
		} else {
			do {
				gi.cabecalhoInstrutores();
				gi.mostraDadosInstrutor(instrutor);
				System.out.println(" (1) NOME\n (2) SOBRENOME\n (3) IDADE\n (4) SALARIO\n (5) SAIR");
				System.out.println("Escolha o dado a ser alterado: ");
				opcao = sc.nextInt();
				sc.nextLine();
				switch (opcao) {
				case 1:
					System.out.print("Digite o novo nome: ");
					String nome = sc.nextLine();
					instrutor.setNome(nome);
					System.out.println("Nome alterado!");
					break;
				case 2:
					System.out.print("Digite o novo sobrenome: ");
					String sobrenome = sc.nextLine();
					instrutor.setSobrenome(sobrenome);
					System.out.println("Sobrenome alterado!");
					break;
				case 3:
					System.out.print("Digite a nova idade: ");
					int idade = sc.nextInt();
					sc.nextLine();
					instrutor.setIdade(idade);
					System.out.println("Idade alterada!");
					break;
				case 4:
					System.out.print("Digite o novo salário: ");
					double salario = sc.nextDouble();
					sc.nextLine();
					instrutor.setSalario(salario);
					System.out.println("Salario alterado!");
					break;
				case 5:
					System.out.println("Saindo...");
					break;
				default:
					System.out.println("Digite uma das opções da tabela.");
				}
			} while (opcao != 5);
		}
	}

	// método para realizar a alteração do dado do aluno por cpf
	private void alteraDadoPorCpf(Scanner sc) {
		System.out.println("Digite o CPF do aluno a ser alterado: ");
		String cpf = sc.nextLine();
		Aluno aluno = ga.buscaPorCpf(cpf);
		int opcao = 0;
		if (aluno == null) {
			System.out.println("Aluno não encontrado.");
		} else {
			do {
				ga.cabecalhoAlunos();
				ga.mostraDadosAluno(aluno);
				System.out.println(
						" (1) NOME\n (2) SOBRENOME\n (3) IDADE\n (4) PESO\n (5) PLANO\n (6) INSTRUTOR\n (7) SAIR");
				System.out.println("Escolha o dado a ser alterado: ");
				opcao = sc.nextInt();
				sc.nextLine();
				switch (opcao) {
				case 1:
					System.out.print("Digite o novo nome: ");
					String nome = sc.nextLine();
					aluno.setNome(nome);
					System.out.println("Nome alterado!");
					break;
				case 2:
					System.out.print("Digite o novo sobrenome: ");
					String sobrenome = sc.nextLine();
					aluno.setSobrenome(sobrenome);
					System.out.println("Sobrenome alterado!");
					break;
				case 3:
					System.out.print("Digite a nova idade: ");
					int idade = sc.nextInt();
					sc.nextLine();
					aluno.setIdade(idade);
					System.out.println("Idade alterada!");
					break;
				case 4:
					System.out.print("Digite o novo peso: ");
					double peso = sc.nextDouble();
					sc.nextLine();
					aluno.setPeso(peso);
					System.out.println("Peso alterado!");
					break;
				case 5:
					TipoPlano tp = lerTipoPlano(sc);
					int periodo = lerDuracao(sc);
					Plano plano = new Plano(tp, periodo);
					aluno.setPlano(plano);
					System.out.println("Plano alterado!");
					break;
				case 6:
					aluno.setInstrutor(lerInstrutor(sc));
					System.out.println("Instrutor alterado!");
					break;
				case 7:
					System.out.println("Saindo...");
					break;
				default:
					System.out.println("Digite uma das opções da tabela.");
				}
			} while (opcao != 7);
		}
	}
}