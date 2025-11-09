package tamagotchi;

public class Animal {

	int energia;
	int saude;
	int felicidade;
	int higiene;

	public int getEnergia() {
		return energia;
	}

	public void setEnergia(int energia) {
		this.energia = energia;

		if (energia > 100) {
			this.energia = 100;
		}
		if (energia == 0) {
			setSaude(getSaude() - 20);
		}
	}

	public int getSaude() {
		return saude;
	}

	public void setSaude(int saude) {
		this.saude = saude;

		if (saude > 100) {
			this.saude = 100;
		}
	}

	public int getFelicidade() {
		return felicidade;
	}

	public void setFelicidade(int felicidade) {
		this.felicidade = felicidade;
		
		if (felicidade > 100) {
			this.felicidade = 100;
		}
		if (felicidade == 0) {
			setSaude(getSaude() - 20);
		}
	}

	public int getHigiene() {
		return higiene;
	}

	public void setHigiene(int higiene) {
		this.higiene = higiene;

		if (higiene == 0) {
			setSaude(getSaude() - 20);
		}
		if (higiene > 100) {
			this.higiene = 100;
		}
	}

}
