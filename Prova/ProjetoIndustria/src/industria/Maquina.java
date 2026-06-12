package industria;

public class Maquina {
	private String nome;
	private String setor;
	private String status;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome.isEmpty()) {
			System.out.println("Nome vázio");
		} else {
			this.nome = nome;
		}
	}

	public String getSetor() {
		return setor;
	}

	public void setSetor(String setor) {
		if (setor.isEmpty()) {
			System.out.println("Setor vázio");
		} else {
			this.setor = setor;
		}
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		if (status.isEmpty()) {
			System.out.println("Status vázio");
		} else {
			this.status = status;
		}
	}

	public void exibirDados() {
		System.out.println("Nome: " + nome);
		System.out.println("Setor: " + setor);
		System.out.println("Status: " + status);
	}
}
