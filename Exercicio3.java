package ListaExercícios;
import java.util.Scanner;
public class Exercicio3 {

public static void main(String[] args) {
	
// 1. Cria um objeto Scanner para ler a entrada do usuário
Scanner scanner = new Scanner(System.in);

// 2. Pede ao usuário para digitar o nome do doador
System.out.print("Digite o nome do doador: ");
	        String nome_doador = scanner.nextLine();

	// 3. Pede ao usuário para digitar a idade do doador
	System.out.print("Digite a idade do doador: ");
	int idade = scanner.nextInt();

	// 4. Pede ao usuário para digitar se ja doou sangue antes
	System.out.print("Primeira doação de sangue? ");
	boolean primeira_doacao = scanner.nextBoolean();

	if (idade >= 18 && idade < 60) {
	System.out.println(nome_doador + " está apto para doar sangue!");
	}else if (idade >= 60 && idade <= 69 && primeira_doacao == false){
	System.out.println(nome_doador + " está apto para doar sangue!");
	}else {
	System.out.println(nome_doador + " não está apto para doar sangue!");
	        }

	        // 5. Fecha o objeto Scanner
	        scanner.close();
}
}
