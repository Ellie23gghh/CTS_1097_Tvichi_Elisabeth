package cts.s02.principii_clean_code.clase;

import java.util.Arrays;

public class Elev extends Aplicant
{
	private int clasa;
	private String tutore;
	private static int sumaFinantare;


	public Elev() {
		super();
	}

	public Elev(String nume, String prenume, int varsta, int punctaj,
				int nr_proiecte, String[] denumireProiect, int clasa, String tutore)
	{
		super(nume,prenume,varsta,punctaj,nr_proiecte,denumireProiect);
		this.clasa = clasa;
		this.tutore = tutore;
	}


	public int getClasa() {
		return clasa;
	}
	public void setClasa(int clasa) {
		this.clasa = clasa;
	}
	public String getTutore() {
		return tutore;
	}
	public void setTutore(String tutore) {
		this.tutore = tutore;
	}
	@Override
	public String toString()
	{
		return "Elev: Nume=" + this.nume + ", Prenume=" + this.prenume + ", Varsta="
				+ this.varsta + ", Punctaj=" + this.punctaj + ", Nr_proiecte=" + this.nr_proiecte  + ", DenumireProiect="
				+ Arrays.toString(this.denumiriProiecte) + "Clasa=" + this.clasa + ", Tutore=" + this.tutore;
	}

	public void afisareFinantare() {
		System.out.println("Angajatul "+getNume()+" "+getPrenume()+" primeste"+sumaFinantare+" Euro/zi in proiect.");

	}
	
}
