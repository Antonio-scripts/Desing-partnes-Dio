package strategy;

public class ComportamentoEconomiaEnergia implements Comportamento {

	@Override
	public void mover() {
		System.out.println("Movendo-se delicadamente para economia de energia...");
	}

}