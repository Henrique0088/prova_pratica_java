package industria;

public class App {

	public static void main(String[] args) {
		MaquinaCorte maquinaCorte = new MaquinaCorte();
		
		maquinaCorte.setNome("Cortadora CNC 01");
		maquinaCorte.setSetor("Corte");
		maquinaCorte.setStatus("Em Operação");
		maquinaCorte.setTipoCorte("Plasma");
		
	    maquinaCorte.exibirDados();
	    
	    System.out.println();
		
		MaquinaSolda maquinaSolda = new MaquinaSolda();
		
		maquinaSolda.setNome("Soldadora MIG 02");
        maquinaSolda.setSetor("Soldagem");
        maquinaSolda.setStatus("Disponível");
        maquinaSolda.setTipoSolda("MIG");
        
        maquinaSolda.exibirDados();
		
				
	}

}
