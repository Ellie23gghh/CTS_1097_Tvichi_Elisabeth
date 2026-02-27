package cts.s02.principii_clean_code.clase;

import java.util.Arrays;

public class Angajat extends Aplicant{
	private String ocupatie;
	private int salariu;
	public static int sumaFinantata;

	public Angajat() {
		super();
	}

	public Angajat(String nume, String prenume, int varsta, int punctaj, int nr_proiecte, String[] denumiriProiecte, int salariu, String ocupatie) {
		super(nume, prenume, varsta, punctaj, nr_proiecte, denumiriProiecte);
		this.salariu = salariu;
		this.ocupatie = ocupatie;
	}

	public String getOcupatie() {
		return this.ocupatie;
	}
	public void setOcupatie(String ocupatie) {
		this.ocupatie = ocupatie;
	}
	public int getSalariu() {
		return this.salariu;
	}
	public void setSalariu(int salariu) {
		this.salariu = salariu;
	}

	
	
	@Override
	public String toString() {

		return super.toString()  +  "Ocupatie=" + ocupatie + ", salariu=" + salariu;
	}
	
	
	public void afisareFinantare() {
		int sumaFinantata=10;
		System.out.println("Angajatul" + getNume() + " " + getPrenume() + "primeste" +this.sumaFinantata + "Euro/zi in proiect.");
	}
	
}
