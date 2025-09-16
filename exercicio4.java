package ListaExercícios;
import java.util.Scanner;
public class exercicio4 {

	public static void main(String[] args) {
	
		        Scanner sc = new Scanner(System.in);

		        // Entrada de dados
		        System.out.print("Digite a 1ª palavra (vertebrado ou invertebrado): ");
		        String palavra1 = sc.nextLine();

		        System.out.print("Digite a 2ª palavra (ave, mamifero, inseto ou anelideo): ");
		        String palavra2 = sc.nextLine();

		        System.out.print("Digite a 3ª palavra (carnivoro, onivoro, herbivoro ou hematofago): ");
		        String palavra3 = sc.nextLine();

		        // Estrutura condicional
		        if (palavra1.equalsIgnoreCase("vertebrado")) {
		            if (palavra2.equalsIgnoreCase("ave")) {
		                if (palavra3.equalsIgnoreCase("carnivoro")) {
		                    System.out.println("Águia");
		                } else if (palavra3.equalsIgnoreCase("onivoro")) {
		                    System.out.println("Pomba");
		                }
		            } else if (palavra2.equalsIgnoreCase("mamifero")) {
		                if (palavra3.equalsIgnoreCase("onivoro")) {
		                    System.out.println("Homem");
		                } else if (palavra3.equalsIgnoreCase("herbivoro")) {
		                    System.out.println("Vaca");
		                }
		            }
		        } else if (palavra1.equalsIgnoreCase("invertebrado")) {
		            if (palavra2.equalsIgnoreCase("inseto")) {
		                if (palavra3.equalsIgnoreCase("hematofago")) {
		                    System.out.println("Pulga");
		                } else if (palavra3.equalsIgnoreCase("herbivoro")) {
		                    System.out.println("Lagarta");
		                }
		            } else if (palavra2.equalsIgnoreCase("anelideo")) {
		                if (palavra3.equalsIgnoreCase("hematofago")) {
		                    System.out.println("Sanguessuga");
		                } else if (palavra3.equalsIgnoreCase("onivoro")) {
		                    System.out.println("Minhoca");
		                }
		            }
		        } else {
		            System.out.println("Combinação inválida!");
		        }

		        sc.close();
		    }
		}

