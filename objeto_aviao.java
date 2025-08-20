package poo2;

public class objeto_aviao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();

		aviao1.setCompanhia("Esse avião pertence a companhia America Airlines!");
		aviao1.setModelo("Esse avião é um Boeing 737!");
		aviao1.setTamanho("O tamanho desse avião é: 33,6m X42,1m");
		aviao1.setCapacidade("Possui capacidade de 220 pessoas!");

		aviao2.setCompanhia("Esse avião pertence a companhia Latam Airlines!");
		aviao2.setModelo("Esee avião é um Airbus A320!");
		aviao2.setTamanho("O tamanho desse avião é: 37,57m X 34,10m");
		aviao2.setCapacidade("Possui capacidade de 180 pessoas!");

		aviao3.setCompanhia("Esse avião pertence a companhia GOL Airlines!");
		aviao3.setModelo("Esse avião é um Boeing 787!");
		aviao3.setTamanho("O tamanho desse avião é: 56m X 36m");
		aviao3.setCapacidade("Possui capacidade de 336 pessoas!");

		aviao4.setCompanhia("Esse avião pertence a companhia Azul Brazilian Airlines!");
		aviao4.setModelo("Esse aviãoé um Airbus A350!");
		aviao4.setTamanho("O tamanho desse avião é: 66,8m X 64,75m");
		aviao4.setCapacidade("Possui capacidade de 410 pessoas!");

		System.out.println("----- Avião 1 -----");
		System.out.println(aviao1.getCompanhia());
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getTamanho());
		System.out.println(aviao1.getCapacidade());
		System.out.println(aviao1.getVoar());
		System.out.println(aviao1.getDecolar());
		System.out.println(aviao1.getAcelerar());
		System.out.println(aviao1.getDirecao());
		System.out.println(aviao1.getPousar());

		System.out.println(" ");

		System.out.println("----- Avião 2 -----");
		System.out.println(aviao2.getCompanhia());
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getTamanho());
		System.out.println(aviao2.getCapacidade());
		System.out.println(aviao2.getVoar());
		System.out.println(aviao2.getDecolar());
		System.out.println(aviao2.getAcelerar());
		System.out.println(aviao2.getDirecao());
		System.out.println(aviao2.getPousar());

		System.out.println(" ");

		System.out.println("----- Avião 3 -----");
		System.out.println(aviao3.getCompanhia());
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getTamanho());
		System.out.println(aviao3.getCapacidade());
		System.out.println(aviao3.getVoar());
		System.out.println(aviao3.getDecolar());
		System.out.println(aviao3.getAcelerar());
		System.out.println(aviao3.getDirecao());
		System.out.println(aviao3.getPousar());

		System.out.println(" ");

		System.out.println("----- Avião 4 -----");
		System.out.println(aviao4.getCompanhia());
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getTamanho());
		System.out.println(aviao4.getCapacidade());
		System.out.println(aviao4.getVoar());
		System.out.println(aviao4.getDecolar());
		System.out.println(aviao4.getAcelerar());
		System.out.println(aviao4.getDirecao());
		System.out.println(aviao4.getPousar());

	}

}
