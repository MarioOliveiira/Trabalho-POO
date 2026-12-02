package Entidades;

import java.util.Scanner;

public class Menu {
	private GerenciaAluno ga;
	
	
	public Menu(GerenciaAluno ga) {
		this.ga = ga;
	}
	
	public void executaMenu() {
		Scanner sc = new Scanner(System.in);
		int opcao;
		
		do {
			mostraMenu();
			opcao = sc.nextInt();
			sc.nextLine();
			switch(opcao) {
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
				System.out.println("Volte sempre!");
			break;
			default:
				System.out.println("Selecione uma das opções acima: ");
			}
			
		} while (opcao != 5); 
		
	}


	public void mostraMenu() {
		System.out.println("================================");
		System.out.println("      ACADEMIA BE FITNESS       ");
		System.out.println("================================");
		System.out.println(" O que deseja fazer?");
		System.out.println(" (1) Realizar cadastro");
		System.out.println(" (2) Alterar cadastro");
		System.out.println(" (3) Excluir cadastro");
		System.out.println(" (4) Listar alunos");
		System.out.println(" (5) Sair");
	}
	
	private void mostraPlanos(){
		System.out.println("===================");
		System.out.println("      PLANOS       ");
		System.out.println("===================");
		
		System.out.printf("%-3s %-12s %-12s%n","COD", "NOME", "VALOR MENSAL ");
		int i = 1;
		for(TipoPlano tp : TipoPlano.values()) {
			System.out.printf("%-3d %-12s %-12.2f%n", i, tp.name(), tp.getValorMensal());
			i++;
		}
	}
	
	private void mostraDuracoes(){
		System.out.println("==========================");
		System.out.println("      DURACAO PLANOS      ");
		System.out.println("==========================");
		
		System.out.printf("%-3s %-12s %-12s%n","COD", "DURACAO", "DESCONTO");
		System.out.printf("%-3s %-12s %-12s%n", "1", "Mensal", "0%");
		System.out.printf("%-3s %-12s %-12s%n", "2", "Trimestral", "5%");
		System.out.printf("%-3s %-12s %-12s%n", "3", "Semestral", "10%");
		System.out.printf("%-3s %-12s %-12s%n", "4", "Anual", "15%");
	}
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
	
	private TipoPlano lerTipoPlano(Scanner sc) {
		mostraPlanos();
		System.out.println("Escolha um plano: ");
		int plano = sc.nextInt();
		while(plano < 1 || plano > 3) {
		System.out.println("Escolha uma das opções acima: ");
			plano = sc.nextInt();
		}
		return conversaoTipoPlano(plano);
	}
	
	private int lerDuracao(Scanner sc) {
		mostraDuracoes();
		System.out.println("Escolha um período: ");
		int duracao = sc.nextInt();
		while (duracao < 1 || duracao > 4) {
			System.out.println("Escolha uma das opções acima: ");
			duracao = sc.nextInt();
		}
		return conversaoDuracao(duracao);
		
	}
	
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
		System.out.println("Informe seu peso: ");
		double peso = sc.nextDouble();
		sc.nextLine();
		TipoPlano tp = lerTipoPlano(sc);
		int periodo = lerDuracao(sc);
		Plano plano = new Plano(tp, periodo);
		ga.cadastrarAluno(new Aluno(nome, sobrenome, idade, cpf, peso, plano));
		System.out.println("Cadastrado com sucesso!");
	}
	
	public void excluiPorCpf(Scanner sc) {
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
		executaMenu();
	}
	
	private void alteraDadoPorCpf(Scanner sc) {
		System.out.println("Digite o CPF do aluno a ser alterado: ");
		String cpf = sc.nextLine();
		Aluno aluno = ga.buscaPorCpf(cpf);
		int opcao = 0;
		if (aluno == null) {
			System.out.println("Aluno não encontrado.");
		} else {
			do {
				System.out.println(aluno);
				System.out.println(" (1) NOME\n (2) SOBRENOME\n (3) IDADE\n (4) PESO\n (5) Plano\n (6) SAIR");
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
					System.out.println("Saindo...");
				break;
				default:
					System.out.println("Digite uma das opções da tabela");
				} 
			} while(opcao != 6);
		}
	}
}
