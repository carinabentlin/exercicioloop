package ListaExercícios;
import java.util.Scanner;
public class Exercicio2 {
	public static void main(String[] args) {
	
    // 1. Cria um objeto Scanner para ler a entrada do usuário
    Scanner scanner = new Scanner(System.in);

    // 2. Pede ao usuário para digitar um número
    System.out.print("Digite um número: ");

    // 3. Lê o número inteiro digitado pelo usuário
    int numero = scanner.nextInt();

    if (numero % 2 == 0 && numero > 0) {
    System.out.println("O Número " + numero + " é par e positivo!");
    }else if (numero % 2 != 0 && numero < 0){
    System.out.println("O Número " + numero + " é impar e negativo!");
    }else if (numero % 2 == 0 && numero < 0){
    System.out.println("O Número " + numero + " é par e negativo!");
    } else {
    System.out.println("O Número " + numero + " é impar e positivo!"); // Se o resto for 1, é ímpar
    }
    // 5. Fecha o objeto Scanner
    scanner.close();
	}

}
