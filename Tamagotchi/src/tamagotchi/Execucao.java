package tamagotchi;

import java.util.Scanner;

public class Execucao {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Animal a = new Animal();
		
		while (true) {
			System.out.println("Escolha o tipo do seu animal: \n1. Gato \n2. Cachorro \n3. Papagaio");
			int escolha = sc.nextInt();

			try {
				if (escolha == 1) {
					a = new Gato();
				} else if (escolha == 2) {
					a = new Cachorro();
				} else if (escolha == 3) {
					a = new Papagaio();
				} else {
					throw new Exception("Usuário não informou uma escolha válida");
				}
				break;
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
		
		System.out.println("Digite o nome do seu animal:");
		String nome = sc.next();

		while (a.getSaude() > 0) {

			System.out.println("1. Brincar \n2. Dormir \n3. Higiene \n4. Saúde \n5. Comer \n6. Morrer");
			int acao = sc.nextInt();
			
			try {
			if (acao == 1) {
				Funcoes.brincar(a);
			}
			else if (acao == 2) {
				Funcoes.dormir(a);
			}
			else if (acao == 3) {
				Funcoes.higiene(a);
			}
			else if (acao == 4) {
				Funcoes.saude(a);
			}
			else if (acao == 5) {
				Funcoes.comer(a);
			}
			else if (acao == 6) {
				Funcoes.morrer(a);
				break;
			} else {
				throw new Exception("Usuário não informou uma escolha válida");
			}
			}catch (Exception e) {
				System.out.println(e.getMessage());
			}	
			System.out.println(nome + " STATUS \nEnergia: " + a.getEnergia() + "\nFelicidade: " + a.getFelicidade()
					+ "\nHigiene: " + a.getHigiene() + "\nSaude: " + a.getSaude());
		}
		System.out.println(nome + " morreu!!!");
		}
	}
