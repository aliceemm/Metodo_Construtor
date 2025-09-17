package metodo_construtor;

public class Consulta {
	private String Data;
	private String NomePaciente;
	private String NomeDentista;

	public Consulta() {
	}

	public Consulta(String Data, String NomePaciente, String NomeDentista) {
		this.Data = Data;
		this.NomePaciente = NomePaciente;
		this.NomeDentista = NomeDentista;
	}

	public Consulta(String Data) {
		this.Data = Data;
	}

	// Getters e Setters
	public String getData() {
		return Data;
	}

	public void setData(String Data) {
		this.Data = Data;
	}

	public String getNomePaciente() {
		return NomePaciente;
	}

	public void setNomePaciente(String NomePaciente) {
		this.NomePaciente = NomePaciente;
	}

	public String getNomeDentista() {
		return NomeDentista;
	}

	public void setNomeDentista(String NomeDentista) {
		this.NomeDentista = NomeDentista;
	}
}