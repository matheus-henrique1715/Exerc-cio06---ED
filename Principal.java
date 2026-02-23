package view;
import controller.Controle;
public class Principal {

	public static void main(String[] args) {
		int x = 8, y = 4, soma = 0, ct = 1;
		Controle controle = new Controle();
		System.out.print(controle.soma(x, y, soma, ct));
	}

}
