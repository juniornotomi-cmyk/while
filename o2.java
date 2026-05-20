package exemplos;

import java.util.Scanner;

public class o2 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		double saldo = 1000.0;
		int opcao;
		
		do {
			
			System.out.println("Caixa eletrônico");
			
			System.out.println("1 Consultar saldo");
			
			System.out.println("2 Depositar dinheiro");
			
			System.out.println("3 Sacar dinheiro");
			
			System.out.println("4 Encerrar sistema");
			
			System.out.println("Escolha uma opção");
			
			opcao = ler.nextInt();
			
			switch (opcao) {
			case 1:
				System.out.println("Seu saldo atual é: R$" + saldo);
			break;
			case 2:
				System.out.println("Digite o valor para o depósito");
				double deposito = ler.nextDouble();
				saldo += deposito;
				break;
			case 3:
				System.out.println("Depósito realizado com sucesso");
				double saque = ler.nextDouble();
				if (saldo <= saldo) {
					saldo -= saque;
					System.out.println("Saque realizado com sucesso");
				} else {
					System.out.println("Saldo i insuficiente");
				}
				break;
				
			case 4:
				System.out.println("Encerrando o sistema... Até logo!");
				
				default:
					System.out.println("Opção inválida! Tente novamente.");
					break;
			}
		} while (opcao != 4);
		
	}
}
