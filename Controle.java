package controller;

public class Controle {
	public Controle() {
	super();
	}
	public int soma(int x, int y, int soma, int ct)
	{
		if (ct <= x && soma <= x)
		{
			soma = soma + 1;
			return soma(x, y, soma, ct + 1); //incrementa + 1 ao valor de ct
		}
		else
		{
			if (ct > x && soma == x)
			{
				ct = 1;
				soma = soma + 1;
				return soma(x, y, soma, ct + 1); //incrementa + 1 ao valor de ct 
			}
			else
			{
				if (ct <= y)
				{
					soma = soma + 1;
					return soma(x, y, soma, ct + 1); //incrementa + 1 ao valor de ct
				}
				else
				{
					return soma; //condição de parada ct > y
				}
			}
		}
	}

}
