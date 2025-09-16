package ListaExercícios;
import java.util.Scanner;
public class Exercicio1 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Digite o número A: ");
	        int numero1 = scanner.nextInt();

	        System.out.print("Digite o número B: ");
	        int numero2 = scanner.nextInt();

	System.out.print("Digite o número C: ");
	        int numero3 = scanner.nextInt();

	        if (numero1 + numero2 > numero3) {
	            System.out.println("A soma de A + B é Maior que C");
	        } else if (numero1 + numero2 < numero3) {
	            System.out.println("A soma de A + B é Menor que C");
	        } else {
	            System.out.println("A soma de A + B é igual a C");
	        }

	        scanner.close();
	    }
	

	}


