package industria;

public class MaquinaCorte extends Maquina {
	private String tipoCorte;

	public String getTipoCorte() {
		return tipoCorte;
	}

	public void setTipoCorte(String tipoCorte) {
		if (tipoCorte.isEmpty()) {
			System.out.println("Tipo de corte vázio");
		} else {
			this.tipoCorte = tipoCorte;
		}
	}

	@Override
	public void exibirDados() {
		System.out.println("Nome: " + getNome());
		System.out.println("Setor: " + getSetor());
		System.out.println("Status: " + getStatus());
		System.out.println("Tipo de corte: " + getTipoCorte());
	}

}
