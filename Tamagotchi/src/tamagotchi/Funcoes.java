package tamagotchi;

public class Funcoes{
	
	public static void brincar(Animal a) {
		a.setEnergia(a.getEnergia() - 10);
		a.setFelicidade(a.getFelicidade() + 30);
		a.setHigiene(a.getHigiene() - 20);
		a.setSaude(a.getSaude() + 5);
	}
	public static void dormir(Animal a) {
		a.setEnergia(a.getEnergia() + 50);
		a.setFelicidade(a.getFelicidade() + 10);
		a.setSaude(a.getSaude() + 10);
	}
	public static void higiene(Animal a) {
		a.setFelicidade(a.getFelicidade() + 5);
		a.setHigiene(a.getHigiene() + 50);
		a.setSaude(a.getSaude() + 20);
	}
	public static void saude(Animal a) {
		a.setEnergia(a.getEnergia() + 30);
		a.setFelicidade(a.getFelicidade() + 10);
		a.setHigiene(a.getHigiene() - 5);
		a.setSaude(a.getSaude() + 50);
	}
	public static void comer(Animal a) {
		a.setEnergia(a.getEnergia() + 20);
		a.setFelicidade(a.getFelicidade() + 10);
		a.setHigiene(a.getHigiene() - 5);
		a.setSaude(a.getSaude() + 20);
	}
	public static void morrer(Animal a) {
		a.setEnergia(a.getEnergia() - 100);
		a.setFelicidade(a.getFelicidade() - 100);
		a.setHigiene(a.getHigiene() - 100);
		a.setSaude(a.getSaude() - 100);
	}

}
