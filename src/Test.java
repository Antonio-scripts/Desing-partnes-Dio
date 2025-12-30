import strategy.*;

/*
aplicação dos conceitos de design partners especificamente o Strategy
 */

public class Test {

	public static void main(String[] args) {

		Comportamento defensivo = new ComportamentoDefensivo();
		Comportamento normal = new ComportamentoNormal();
		Comportamento agressivo = new ComportamentoAgressivo();
		Comportamento cauteloso = new ComportamentoCauteloso();
		Comportamento economiaEnergia = new ComportamentoEconomiaEnergia();
		Comportamento Veloz = new ComportamentoVeloz();

		Robo robo = new Robo();
		robo.setComportamento(normal);
		robo.mover();
		robo.mover();
		robo.setComportamento(defensivo);
		robo.mover();
		robo.setComportamento(agressivo);
		robo.mover();
		robo.mover();
		robo.mover();
        robo.setComportamento(Veloz);
        robo.mover();
        robo.mover();
        robo.setComportamento(cauteloso);
        robo.mover();
        robo.mover();
        robo.mover();
        robo.setComportamento(economiaEnergia);

	}

}