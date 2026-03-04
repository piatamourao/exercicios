package aulasString;

public class exemplo5 {

	public static void main(String[] args) {
		String espacos = "ispaços";
		String corrigir = espacos.replace("i", "e");
		String todosEspacos= "e s p a ç o";
		String tiraespacos = todosEspacos.replaceAll(" ", "");
		System.out.println("antes:"+ espacos + " depois:"+corrigir);
		System.out.println("antes:"+ todosEspacos + "depois:"+tiraespacos);

	}

}
