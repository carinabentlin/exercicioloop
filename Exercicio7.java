package ListaExercícios;
import java.util.Scanner;
public class Exercicio7 {

	public static void main(String[] args) {
		float soma;
		float subtracao;
		float multiplicacao;
		float divisao;

		// 1. Cria um objeto Scanner para ler a entrada do usuário
		        Scanner scanner = new Scanner(System.in);

		// 2. Pede ao usuário para digitar o código do cargo
		System.out.print("Digite o 1º número: ");
		float numero1 = scanner.nextFloat();

		// 3. Pede ao usuário para digitar o código do cargo
		System.out.print("Digite o 2º número: ");
		float numero2 = scanner.nextFloat();

		// 3. Pede ao usuário para digitar o código do cargo
		System.out.print("Operação: ");
		int codigo = scanner.nextInt();

		switch(codigo){
		case 1:
		soma = numero1 + numero2;
		System.out.println(+numero1+" + "+numero2+ " = " +soma);
		break;
		case 2:
		subtracao = numero1 - numero2;
		System.out.println(+numero1+" - "+numero2+ " = " +subtracao);
		break;
		case 3:
		multiplicacao = numero1 * numero2;
		System.out.println(+numero1+" * "+numero2+ " = " +multiplicacao);
		break;
		case 4:
		divisao = numero1/numero2;
		System.out.println(+numero1+" / "+numero2+ " = " +divisao);
		break;
		default:
		System.out.println("Operação Inválida");
		}
		        // 5. Fecha o objeto Scanner
		        scanner.close();

	}

}
