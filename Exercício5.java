package ListaExercícios;
import java.util.Scanner;
public class Exercício5 {
public static void main(String[] args) {
	
float valor_total;
// 1. Cria um objeto Scanner para ler a entrada do usuário
Scanner scanner = new Scanner(System.in);

// 2. Pede ao usuário para digitar o código do produto
System.out.print("Código do Produto: ");
int produto = scanner.nextInt();

// 3. Pede ao usuário para digitar a quantidade
System.out.print("Quantidade: ");
int quantidade = scanner.nextInt();

switch(produto){
case 1:
valor_total = quantidade * 10;
System.out.println("Produto: Cachorro Quente\nValor total: R$" +valor_total);
break;
case 2:
valor_total = quantidade * 15;
System.out.println("Produto: X-Salada\nValor total: R$" +valor_total);
break;
case 3:
valor_total = quantidade * 18;
System.out.println("Produto: X-Bacon\nValor total: R$" +valor_total);
break;
case 4:
valor_total = quantidade * 12;
System.out.println("Produto: Bauru\nValor total: R$" +valor_total);
break;
case 5:
valor_total = quantidade * 8;
System.out.println("Produto: Refrigerante\nValor total: R$" +valor_total);
break;
case 6:
valor_total = quantidade * 13;
System.out.println("Produto: Suco de laranja\nValor total: R$" +valor_total);
break;
default:
System.out.println("Código de Produto inválido, tente novamente");
}
        // 5. Fecha o objeto Scanner
        scanner.close();		

	}

}
