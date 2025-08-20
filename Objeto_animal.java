package poo2;

public class Objeto_animal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Animal vaca = new Animal();
		Animal bezerro = new Animal();
		Animal cabra = new Animal();
		Animal cachorro = new Animal();
		Animal coelho = new Animal();
		Animal galinha = new Animal();
		Animal pintinho = new Animal();

		vaca.setNome("Bernabé");
		vaca.setRaca("Malhada");
		vaca.setSexo("Fêmea");
		vaca.setIdade("13 anos");

		bezerro.setNome("Marfim");
		bezerro.setRaca("Malhada");
		bezerro.setSexo("Fêmea");
		bezerro.setIdade("1 ano");

		cabra.setNome("Betty");
		cabra.setRaca("Canindé");
		cabra.setSexo("Fêmea");
		cabra.setIdade("15 anos");

		cachorro.setNome("Thor");
		cachorro.setRaca("Pastor Alemão");
		cachorro.setSexo("Macho");
		cachorro.setIdade("8 anos");

		coelho.setNome("Floquinho");
		coelho.setRaca("Netherland Dwarf");
		coelho.setSexo("Macho");
		coelho.setIdade("3 anos");

		galinha.setNome("Penélope");
		galinha.setRaca("Galinha da Angola");
		galinha.setSexo("Fêmea");
		galinha.setIdade("7 anos");

		pintinho.setNome("Rubi");
		pintinho.setRaca("Sedosa");
		pintinho.setSexo("Fêmea");
		pintinho.setIdade("2 messes");

		System.out.println("--- Animal 1 ---");
		System.out.println(vaca.getNome());
		System.out.println(vaca.getRaca());
		System.out.println(vaca.getSexo());
		System.out.println(vaca.getIdade());
		System.out.println(vaca.Alimentacao());
		System.out.println(vaca.Hidratacao());
		System.out.println(vaca.Caminhar());

		System.out.println(" ");

		System.out.println("--- Animal 2 ---");
		System.out.println(bezerro.getNome());
		System.out.println(bezerro.getRaca());
		System.out.println(bezerro.getSexo());
		System.out.println(bezerro.getIdade());
		System.out.println(bezerro.Alimentacao());
		System.out.println(bezerro.Hidratacao());
		System.out.println(bezerro.Caminhar());

		System.out.println(" ");

		System.out.println("--- Animal 3 ---");
		System.out.println(cabra.getNome());
		System.out.println(cabra.getRaca());
		System.out.println(cabra.getSexo());
		System.out.println(cabra.getIdade());
		System.out.println(cabra.Alimentacao());
		System.out.println(cabra.Hidratacao());
		System.out.println(cabra.Caminhar());

		System.out.println(" ");

		System.out.println("--- Animal 4 ---");
		System.out.println(cachorro.getNome());
		System.out.println(cachorro.getRaca());
		System.out.println(cachorro.getSexo());
		System.out.println(cachorro.getIdade());
		System.out.println(cachorro.Alimentacao());
		System.out.println(cachorro.Hidratacao());
		System.out.println(cachorro.Caminhar());

		System.out.println(" ");

		System.out.println("--- Animal 5 ---");
		System.out.println(coelho.getNome());
		System.out.println(coelho.getRaca());
		System.out.println(coelho.getSexo());
		System.out.println(coelho.getIdade());
		System.out.println(coelho.Alimentacao());
		System.out.println(coelho.Hidratacao());
		System.out.println(coelho.Caminhar());

		System.out.println(" ");

		System.out.println("--- Animal 6 ---");
		System.out.println(galinha.getNome());
		System.out.println(galinha.getRaca());
		System.out.println(galinha.getSexo());
		System.out.println(galinha.getIdade());
		System.out.println(galinha.Alimentacao());
		System.out.println(galinha.Hidratacao());
		System.out.println(galinha.Caminhar());

		System.out.println(" ");

		System.out.println("--- Animal 7 ---");
		System.out.println(pintinho.getNome());
		System.out.println(pintinho.getRaca());
		System.out.println(pintinho.getSexo());
		System.out.println(pintinho.getIdade());
		System.out.println(pintinho.Alimentacao());
		System.out.println(pintinho.Hidratacao());
		System.out.println(pintinho.Caminhar());

	}

}
