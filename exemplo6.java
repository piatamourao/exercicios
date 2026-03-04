package aulasString;

public class exemplo6 {

	public static void main(String[] args) {

		String todosEspacos= "tedro tescava o teixe no tear";
		String tiraespacos = todosEspacos.replaceAll("t", "p");
		System.out.println("antes:"+ todosEspacos + " Depois:"+tiraespacos);


	}

}
