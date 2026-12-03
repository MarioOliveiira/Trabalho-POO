package Entidades;

import java.util.ArrayList;
import java.util.List;

// Guarda e gerencia a lista de instrutores da academia.
//Segue a mesma ideia do GerenciaAluno: o Menu conversa com o usuário
//e esta classe cuida dos dados
public class GerenciaInstrutor {

	// Lista onde os instrutores ficam armazenados
	private List<Instrutor> instrutores = new ArrayList<>();

	// Adiciona um instrutor à lista.
	public void cadastrarInstrutor(Instrutor instrutor) {
		instrutores.add(instrutor);
	}

	// Remove um instrutor da lista.
	public void removerInstrutor(Instrutor instrutor) {
		instrutores.remove(instrutor);
	}

	// Procura um instrutor pelo CPF. Devolve null se ninguém tiver esse CPF.
	public Instrutor buscaPorCpf(String cpf) {
		for (Instrutor i : instrutores) {
			if (cpf.equals(i.getCpf())) {
				return i;
			}
		}
		return null;
	}

	// Imprime o cabeçalho da tabela de instrutores.
	public void cabecalhoInstrutores() {
		System.out.printf("%-10s %-10s %-5s %-11s %-12s%n", "Nome", "Sobrenome", "Idade", "CPF", "Salário");
	}

	// Imprime a linha de UM instrutor
	public void mostraDadosInstrutor(Instrutor i) {
		System.out.printf("%-10s %-10s %-5d %-11s %-12.2f%n", i.getNome(), i.getSobrenome(), i.getIdade(), i.getCpf(),
				i.calculaValorTotal());
	}

	// mostra os instrutores sem o cpf do Instrutor
	public void mostraInstrutoresParaAluno() {
		int codigo = 1;

		for (Instrutor instrutor : instrutores) {
			System.out.println("COD: " + codigo + " Nome: " + instrutor.getNome() + " " + instrutor.getSobrenome());
			codigo++;
		}
	}

	// realiza a busca do instrutor através do código
	public Instrutor buscaPorCodigo(int codigo) {
		if (codigo < 1 || codigo > instrutores.size()) {
			return null;
		}
		return instrutores.get(codigo - 1);
	}

	// Lista todos os instrutores
	public void mostraInstrutores() {
		System.out.println("TODOS OS INSTRUTORES:");
		cabecalhoInstrutores();
		for (Instrutor i : instrutores) {
			mostraDadosInstrutor(i);
		}
	}

	// se retornar verdadeiro quer dizer que precisa trocar a ordem, se não, não
	// precisa.
	private boolean precisaTrocar(Instrutor a, Instrutor b) {
		return a.getNome().compareToIgnoreCase(b.getNome()) > 0;
	}

	// Lista os instrutores em ordem alfabética de nome, sem alterar a ordem da
	// lista original.
	public void listaOrdenaNome() {
		// Trabalha numa cópia para preservar a ordem de cadastro
		List<Instrutor> copia = new ArrayList<>(instrutores);

		// gera uma lista ordenando os intrutores em ordem alfabética
		for (int i = 0; i < copia.size() - 1; i++) {
			// Cada passada compara pares vizinhos e troca os que estão fora de ordem
			for (int j = 0; j < copia.size() - 1; j++) {
				Instrutor atual = copia.get(j);
				Instrutor proximo = copia.get(j + 1);
				if (precisaTrocar(atual, proximo)) {
					copia.set(j, proximo);
					copia.set(j + 1, atual);
				}
			}
		}

		cabecalhoInstrutores();
		for (Instrutor i : copia) {
			mostraDadosInstrutor(i);
		}
	}
}