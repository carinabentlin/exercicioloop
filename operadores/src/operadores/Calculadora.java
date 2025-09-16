package operadores;

import java.util.Scanner;

public class Calculadora {
	
	public static void main (String[] args) {  //void é metodo que inicia o programa - nao vai retornar nada - main sempre é void
		
		// Instanciar um objeto da Classe Scanner - criar um novo objeto Ex bolo-forma
		
		Scanner leia = new Scanner(System.in); //system in é o teclado e scanner é para abrir a opção do usuário digitar
		// Definir as variáveis
		
		double numero1, numero2;
		
		// entrada de dados
		
		System.out.println("Digite o primeiro número: ");
		numero1 = leia.nextDouble();
		
		System.out.println("Digite o segundo número: ");
		numero2 = leia.nextDouble();
		
		//Efetuar os cálculos
		
		System.out.printf("%.2f + %.2f = %.2f%n", numero1, numero2, numero1 + numero2);  //2f é para valor digitado
		System.out.printf("%.2f - %.2f = %.2f%n", numero1, numero2, numero1 - numero2);  //2f é para valor digitado
		System.out.printf("%.2f * %.2f = %.2f%n", numero1, numero2, numero1 * numero2);  //2f é para valor digitado
		System.out.printf("%.2f / %.2f = %.2f%n", numero1, numero2, numero1 / numero2);  //2f é para valor digitado  //printf nao pula linha
		
		System.out.printf("%.2f ^ %-2f = %.2f%n", numero1, numero2, Math.pow(numero1, numero2));
		System.out.printf("Raiz quadrada de %-2f = %.2f%n", numero1, Math.sqrt(numero1));  //math + operaçao que vc quer - pow é p potencia
		
		
		
	}

}
