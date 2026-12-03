package Aplicacao;

import Entidades.Aluno;
import Entidades.GerenciaAluno;
import Entidades.GerenciaInstrutor;
import Entidades.Instrutor;
import Entidades.Menu;
import Entidades.Plano;
import Entidades.TipoPlano;

public class Programa {

	public static void main(String[] args) {
		GerenciaAluno ga = new GerenciaAluno();
		GerenciaInstrutor gi = new GerenciaInstrutor();
		Menu menu = new Menu(ga, gi);
		cadastraAlunosIniciais(ga);
		cadastraInstrutoresIniciais(gi);
		vinculaInstrutoresIniciais(ga, gi);
		menu.executaMenu();

	}

	// Metodo para a criação dos dados prontos dos alunos
	private static void cadastraAlunosIniciais(GerenciaAluno ga) {
		ga.cadastrarAluno(new Aluno("Carlos", "Silva", 25, "11122233344", 78.5, new Plano(TipoPlano.BASICO, 1)));
		ga.cadastrarAluno(new Aluno("Ana", "Souza", 31, "22233344455", 62.0, new Plano(TipoPlano.BASICO, 3)));
		ga.cadastrarAluno(new Aluno("Bruno", "Lima", 28, "33344455566", 85.3, new Plano(TipoPlano.PRATA, 6)));
		ga.cadastrarAluno(new Aluno("Julia", "Costa", 22, "44455566677", 58.7, new Plano(TipoPlano.GOLD, 12)));
		ga.cadastrarAluno(new Aluno("Pedro", "Alves", 40, "55566677788", 92.1, new Plano(TipoPlano.PRATA, 1)));
		ga.cadastrarAluno(new Aluno("Marina", "Rocha", 35, "66677788899", 67.4, new Plano(TipoPlano.GOLD, 3)));
		ga.cadastrarAluno(new Aluno("Lucas", "Mendes", 19, "77788899900", 73.0, new Plano(TipoPlano.BASICO, 12)));
	}

	// Metodo para a criação dos dados prontos dos Instrutores
	private static void cadastraInstrutoresIniciais(GerenciaInstrutor gi) {
		gi.cadastrarInstrutor(new Instrutor("Rafael", "Santos", 34, "10120230340", 2800.0));
		gi.cadastrarInstrutor(new Instrutor("Camila", "Ferreira", 29, "20230340451", 3100.0));
		gi.cadastrarInstrutor(new Instrutor("Diego", "Oliveira", 41, "30340450562", 3500.0));
		gi.cadastrarInstrutor(new Instrutor("Fernanda", "Lima", 26, "40450560673", 2600.0));
		gi.cadastrarInstrutor(new Instrutor("Thiago", "Barros", 38, "50560670784", 3300.0));
		gi.cadastrarInstrutor(new Instrutor("Patrícia", "Gomes", 31, "60670780895", 2900.0));
		gi.cadastrarInstrutor(new Instrutor("Leandro", "Cardoso", 45, "70780890906", 3800.0));
	}

	// Metodo para vincular os alunos iniciais aos instrutores iniciais
	private static void vinculaInstrutoresIniciais(GerenciaAluno ga, GerenciaInstrutor gi) {
		ga.buscaPorCpf("11122233344").setInstrutor(gi.buscaPorCpf("10120230340"));
		ga.buscaPorCpf("22233344455").setInstrutor(gi.buscaPorCpf("20230340451"));
		ga.buscaPorCpf("33344455566").setInstrutor(gi.buscaPorCpf("30340450562"));
		ga.buscaPorCpf("44455566677").setInstrutor(gi.buscaPorCpf("40450560673"));
		ga.buscaPorCpf("55566677788").setInstrutor(gi.buscaPorCpf("10120230340"));
		ga.buscaPorCpf("66677788899").setInstrutor(gi.buscaPorCpf("20230340451"));
		// o Lucas fica sem instrutor de propósito
	}

}
