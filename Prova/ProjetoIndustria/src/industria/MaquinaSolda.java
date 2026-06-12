package industria;

public class MaquinaSolda extends Maquina {
	private String tipoSolda;

	public String getTipoSolda() {
		return tipoSolda;
	}

	public void setTipoSolda(String tipoSolda) {
		if (tipoSolda.isEmpty()) {
			System.out.println("Tipo de solda vázio");
		} else {
			this.tipoSolda = tipoSolda;
		}
	}
	
	@Override
    public void exibirDados() {	
   	 System.out.println("Nome: " + getNome());
   	 System.out.println("Setor: "+ getSetor());
   	 System.out.println("Status: "+ getStatus());
   	 System.out.println("Tipo de solda: "+ getTipoSolda());
    }
}
