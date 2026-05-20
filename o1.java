package exemplos;

import java.util.Scanner;

public class o1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int senha = 1234;
		int tentativas = 0;
		int senhaDigitada = 0;
		int cofreBloqueado;
		
		do {
			System.out.println("Digite a sua senha: ");
			senha = ler.nextInt();
			tentativas ++;
		}
		while (senha != 1234); {
			System.out.println("Senha incorreta!");
			System.out.println("Digite a senha novamente: ");
			senha = ler.nextInt();
			ler.close();
		}
		System.out.println("Acesso liberado");
		}	
	}





	


		
