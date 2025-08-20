package poo2;

public class Aviao {

	String companhia;
	String modelo;
	String tamanho;
	String capacidade;

	public String getCompanhia() {
		return companhia;
	}

	public void setCompanhia(String companhia) {
		this.companhia = companhia;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	public String getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(String capacidade) {
		this.capacidade = capacidade;
	}

	public String getVoar() {
		return "Esse avião pode voar 900Km/h!";
	}

	public String getDecolar() {
		return "Esse avião possui mecanismo de decolagem ágil!";
	}

	public String getAcelerar() {
		return "Esse avião pode acelerar!";
	}

	public String getDirecao() {
		return "Você pode mudar de direção quando quiser!";
	}

	public String getPousar() {
		return "Esse avião tem a opção de pouso facilitado!";

	}
}
