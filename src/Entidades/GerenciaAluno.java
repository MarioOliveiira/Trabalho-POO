package Entidades;

import java.util.ArrayList;
import java.util.List;

public class GerenciaAluno {
	
	private List<Aluno> alunos = new ArrayList<>();
	
	public void cadastrarAluno (Aluno aluno) {
		
		alunos.add(aluno);
	}
	
	public void removerAluno(Aluno aluno) {
		alunos.remove(aluno);
	}
	
	public void mostraAlunos() {
		
		System.out.println("TODOS OS ALUNOS: ");
		System.out.printf("%-10s %-10s %-5s %-11s %-8s %-10s %-8s %-12s %-11s%n", "Nome", "Sobrenome", "Idade", "CPF", "Peso","Tipo Plano", "Duração", "Valor Mensal", "Valor total");
		
		for (Aluno a : alunos) {
		System.out.printf("%-10s %-10s %-5d %-11s %-8.2f %-10s %-8d %-12.2f %-11.2f%n", a.getNome(), a.getSobrenome(), a.getIdade(), a.getCpf(), a.getPeso(),a.getPlano().getTipo(),a.getPlano().getDuracao(), a.getPlano().getValorMensal(), a.calculaValorTotal());
		}
	}
	
	public Aluno buscaPorCpf(String cpf) {
		for (Aluno a : alunos) {
			if (cpf.equals(a.getCpf())) {
				return a;
			}
		}
		return null;
	}




}
