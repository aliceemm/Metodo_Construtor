package metodo_construtor;

public class ConstrutorConsulta {

	public static void main(String[] args) {
		System.out.println("-----------------------------------------------------------------------------");

		Consulta consulta1 = new Consulta();
		consulta1.setData("14/09");
		consulta1.setNomePaciente("João");
		consulta1.setNomeDentista("Jorge");
		System.out.println("A consulta do paciente " + consulta1.getNomePaciente() + " está marcada para "
				+ consulta1.getData() + " com o dentista " + consulta1.getNomeDentista() + ".");

		System.out.println("-----------------------------------------------------------------------------");
		
		Consulta consulta2 = new Consulta("23/10", "Carlos", "Marcos");
		System.out.println("A consulta do paciente " + consulta2.getNomePaciente() + " está marcada para "
				+ consulta2.getData() + " com o dentista " + consulta2.getNomeDentista() + ".");

		System.out.println("-----------------------------------------------------------------------------");
		
		Consulta consulta3 = new Consulta("30/11");
		System.out.println("A consulta está marcada para o dia " + consulta3.getData() + ".");

		System.out.println("-----------------------------------------------------------------------------");
	}

}
