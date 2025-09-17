package metodo_construtor;

public class ConstrutorPessoa {

	public static void main(String[] args) {

		System.out.println("------------------------------");

		Pessoa jogador1 = new Pessoa();
		jogador1.setNome("Cristiano Ronaldo");
		jogador1.setIdade(32);
		System.out.println(jogador1.getNome() + " tem " + jogador1.getIdade() + " anos.");

		System.out.println("------------------------------");

		Pessoa jogador2 = new Pessoa("Messi", 38);
		System.out.println(jogador2.getNome() + " tem " + jogador2.getIdade() + " anos.");

		System.out.println("-------------------");

		Pessoa jogador3 = new Pessoa("O nome é Ronaldinho");
		System.out.println(jogador3.getNome() + ".");

		System.out.println("-------------------");

		Pessoa jogador4 = new Pessoa(28);
		System.out.println("Fulano tem " + jogador4.getIdade() + " anos.");

		System.out.println("-------------------");

	}

}
