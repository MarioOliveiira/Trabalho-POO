package Aplicacao;

import Entidades.Aluno;
import Entidades.GerenciaAluno;
import Entidades.Menu;
import Entidades.Plano;
import Entidades.TipoPlano;


public class Programa {

	public static void main(String[] args) {
		GerenciaAluno ga = new GerenciaAluno();
		Menu menu = new Menu(ga);
		cadastraAlunosIniciais(ga);
		menu.executaMenu();
		
		

	
	}
	
	private static void cadastraAlunosIniciais(GerenciaAluno ga) {
		ga.cadastrarAluno(new Aluno("Carlos", "Silva", 25, "11122233344", 78.5, new Plano(TipoPlano.BASICO, 1)));
		ga.cadastrarAluno(new Aluno("Ana", "Souza", 31, "22233344455", 62.0, new Plano(TipoPlano.BASICO, 3)));
		ga.cadastrarAluno(new Aluno("Bruno", "Lima", 28, "33344455566", 85.3, new Plano(TipoPlano.PRATA, 6)));
		ga.cadastrarAluno(new Aluno("Julia", "Costa", 22, "44455566677", 58.7, new Plano(TipoPlano.GOLD, 12)));
		ga.cadastrarAluno(new Aluno("Pedro", "Alves", 40, "55566677788", 92.1, new Plano(TipoPlano.PRATA, 1)));
		ga.cadastrarAluno(new Aluno("Marina", "Rocha", 35, "66677788899", 67.4, new Plano(TipoPlano.GOLD, 3)));
		ga.cadastrarAluno(new Aluno("Lucas", "Mendes", 19, "77788899900", 73.0, new Plano(TipoPlano.BASICO, 12)));
	}
	
	

}
