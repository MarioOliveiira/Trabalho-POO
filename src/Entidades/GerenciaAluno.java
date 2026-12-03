package Entidades;

import java.util.ArrayList;
import java.util.List;

public class GerenciaAluno {

	private List<Aluno> alunos = new ArrayList<>();

	// inclui o aluno na Lista
	public void cadastrarAluno(Aluno aluno) {
		alunos.add(aluno);
	}

	// Remove o aluno da lista
	public void removerAluno(Aluno aluno) {
		alunos.remove(aluno);
	}

	// mostra o cabeçalho com as informações que serão mostradas
	public void cabecalhoAlunos() {
		System.out.printf("%-10s %-10s %-5s %-11s %-8s %-10s %-8s %-12s %-11s %-10s%n", "Nome", "Sobrenome", "Idade",
				"CPF", "Peso", "Tipo Plano", "Duração", "Valor Mensal", "Valor total", "Instrutor");
	}

	// mostra os dados com base no cabeçalho
	public void mostraDadosAluno(Aluno a) {
		String nomeInstrutor;
		if (a.getInstrutor() == null) {
			nomeInstrutor = "-";
		} else {
			nomeInstrutor = a.getInstrutor().getNome();
		}
		System.out.printf("%-10s %-10s %-5d %-11s %-8.2f %-10s %-8d %-12.2f %-11.2f %-10s%n", a.getNome(),
				a.getSobrenome(), a.getIdade(), a.getCpf(), a.getPeso(), a.getPlano().getTipo(),
				a.getPlano().getDuracao(), a.getPlano().getValorMensal(), a.calculaValorTotal(), nomeInstrutor);
	}

	// mostra os dados de todos os alunos cadastrados
	public void mostraAlunos() {
		cabecalhoAlunos();
		for (Aluno a : alunos) {
			mostraDadosAluno(a);
		}
	}

	// busca o aluno através do CPF
	public Aluno buscaPorCpf(String cpf) {
		for (Aluno a : alunos) {
			if (cpf.equals(a.getCpf())) {
				// compara se é igual ao CPF digitado
				return a;
			}
		}
		return null;
		// se não for, retorna null
	}

	private boolean precisaTrocar(Aluno a, Aluno b) {
		// se retornar verdadeiro quer dizer que precisa trocar a ordem, se não, não
		// precisa.
		if (a.getNome().compareToIgnoreCase(b.getNome()) > 0) {
			return true;
		} else {
			return false;
		}
	}

	// gera uma lista ordenando os alunos em ordem alfabética
	public void listaOrdenaNome() {
		List<Aluno> copia = new ArrayList<>(alunos);
		// faz uma cópia da lista principal para não realizar a alteração somente da
		// ordenação
		for (int i = 0; i < copia.size() - 1; i++) {
			// passagem da lista de cópida
			for (int j = 0; j < copia.size() - 1; j++) {
				Aluno atual = copia.get(j);
				// guarda o aluno atual
				Aluno proximoAluno = copia.get(j + 1);
				// guarda o proximo alunp
				if (precisaTrocar(atual, proximoAluno)) {
					// verifica se precisa trocar(true)
					copia.set(j, proximoAluno);
					// aluno da posição posterior passa a ser a atual
					copia.set(j + 1, atual);
					// aluno da posição atual passa a ser a posterior
				}
			}
		}
		// mostra a lista dos alunos formatados em ordem alfabetica
		cabecalhoAlunos();
		for (Aluno a : copia) {
			mostraDadosAluno(a);
		}
	}

	// quando um instrutor é excluído, os alunos dele ficam sem instrutor
	public void desvinculaInstrutor(Instrutor instrutor) {
		for (Aluno a : alunos) {
			if (a.getInstrutor() == instrutor) {
				a.setInstrutor(null);
			}
		}
	}
}
