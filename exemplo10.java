package aulasString;

import java.util.Scanner;

public class exemplo10 {

	public static void main(String[] args) {
		try (Scanner ler = new Scanner(System.in)) {
			System.out.println("digite sua palavra" );
			String user1 = ler.nextLine();
			System.out.println("digite sua palavra" );
			String user2 = ler.nextLine();
			
			int tamanho = user1.length();
			System.out.println("tamanho total da frase " + tamanho );
			
			System.out.println("digite o numero do carater que deseja obter menor " + tamanho );
			int posicao = ler.nextInt();
			
			char letra = user1.charAt(posicao);
			System.out.println("a letra na posicao é " + letra );

			if(user1.equals(user2) ){
		    	  System.out.println("olá mundo!");
			
			
				  
			  }
		}

}
}
