package ListaExercícios;
import java.util.Scanner;
public class Exercicio8 {

public static void main(String[] args) {
float novo_saldo;

		// 1. Cria um objeto Scanner para ler a entrada do usuário
		Scanner scanner = new Scanner(System.in);

		// 2. Pede ao usuário para digitar o código do cargo
		System.out.print("Operação: ");
		
		int operacao = scanner.nextInt();

		switch(operacao){
		case 1:
		System.out.println("Operação - Saldo\nSaldo: R$ 1000.00");
		break;
		case 2:
			
		//3. Colocando o valor que deseja realizar o saque
		System.out.print("Valor: ");
		float saque = scanner.nextFloat();

		if (saque < 1000) {
		novo_saldo = 1000 - saque;
		System.out.println("Operação - Saque\nNovo Saldo: R$ "+novo_saldo);
		} else {
		System.out.println("Operação - Saque\nSaldo Insuficiente!");
		}
		break;
		
		case 3:
		//4. Colocando o valor que deseja realizar o saque
		System.out.print("Valor: ");
		float deposito = scanner.nextFloat();

		novo_saldo = 1000 + deposito;
		System.out.println("Operação - Depósito\nNovo Saldo: R$ "+novo_saldo);
		break;
		default:
		System.out.println("Operação Inválida");
		}
	    // 5. Fecha o objeto Scanner
		        scanner.close();
	}

}
