package poo2;

public class Animal {

	String nome;
	String raca;
	String sexo;
	String idade;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getIdade() {
		return idade;
	}

	public void setIdade(String idade) {
		this.idade = idade;
	}

	public String Alimentacao() {
		return "Esse animal deve se alimentar 3 vezes ao dia!";
	}

	public String Hidratacao() {
		return "Esse animal deve se manter hidratado ao longo do dia!";
	}

	public String Caminhar() {
		return "Esse animal deve caminhar as vezes!";
	}
}
