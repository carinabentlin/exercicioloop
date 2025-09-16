package ListaExercícios;
import java.util.Scanner;
public class Exercicio6 {

	public static void main(String[] args) {

		float novo_salario;
        // 1. Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // 2. Pede ao usuário para digitar o nome do colaborador
        System.out.print("Nome do colaborador: ");
        String nome = scanner.nextLine();

// 3. Pede ao usuário para digitar o código do cargo
System.out.print("Cargo: ");
int cargo = scanner.nextInt();
// 4. Pede ao usuário para digitar o salário
System.out.print("Salário: ");
float salario = scanner.nextFloat();

switch(cargo){
case 1:
novo_salario = salario + (0.1f*salario);
System.out.println("Nome do colaborador: " + nome + "\nCargo: Gerente\nSalário: " +novo_salario);
break;
case 2:
novo_salario = salario + (0.07f*salario);
System.out.println("Nome do colaborador: " + nome + "\nCargo: Vendedor\nSalário: " +novo_salario);
break;
case 3:
novo_salario = salario + (0.09f*salario);
System.out.println("Nome do colaborador: " + nome + "\nCargo: Supervisor\nSalário: " +novo_salario);
break;
case 4:
novo_salario = salario + (0.06f*salario);
System.out.println("Nome do colaborador: " + nome + "\nCargo: Motorista\nSalário: " +novo_salario);
break;
case 5:
novo_salario = salario + (0.05f*salario);
System.out.println("Nome do colaborador: " + nome + "\nCargo: Estoquista\nSalário: " +novo_salario);
break;
case 6:
novo_salario = salario + (0.08f*salario);
System.out.println("Nome do colaborador: " + nome + "\nCargo: Técnico de TI\nSalário: " +novo_salario);
break;
default:
System.out.println("Código de cargo inválido, tente novamente");
}
        // 5. Fecha o objeto Scanner
        scanner.close();

	}

}
