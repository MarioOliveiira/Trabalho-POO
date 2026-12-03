package Entidades;

public abstract class Pessoa {
	private String nome, sobrenome;
	private Integer idade;
	private String cpf;

	public Pessoa(String nome, String sobrenome, Integer idade, String cpf) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.idade = idade;
		this.cpf = cpf;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public String getSobrenome() {
		return sobrenome;
	}

	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}

	@Override
	public String toString() {
		return "Nome: " + nome + " Sobrenome: " + sobrenome + " idade: " + idade + " CPF " + cpf + " ";
	}

}
