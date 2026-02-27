package cts.s02.principii_clean_code.clase;

import java.util.Arrays;

public abstract class Aplicant{
	protected String nume;
	protected String prenume;
	protected int varsta;
	protected int punctaj;
	protected int nr_proiecte;
	protected String[] denumiriProiecte;


    public Aplicant()
	{
		super();
	}
	public Aplicant(String nume, String prenume, int varsta, int punctaj, int nr_proiecte, String[] denumiriProiecte)
	{
		super();
		this.nume = nume;
		this.prenume = prenume;
		this.varsta = varsta;
		this.punctaj = punctaj;
		this.nr_proiecte = nr_proiecte;
		this.denumiriProiecte = denumiriProiecte;
	}
	
	public String getNume() {
		return nume;
	}
	public void setNume(String nume) {
		this.nume = nume;
	}

	public String getPrenume() {
		return prenume;
	}
	public void setPrenume(String prenume) {
		this.prenume = prenume;
	}

	public int getVarsta() {
		return varsta;
	}
	public void setVarsta(int varsta) {
		this.varsta = varsta;
	}

	public void statut(){
		if(punctaj>80)
			System.out.println("Aplicantul "+nume+" "+prenume+" a fost acceptat.");
		else
			System.out.println("Aplicantul "+nume+" "+prenume+" nu a fost acceptat.");
		}

	public int getPunctaj() {
		return punctaj;
	}
	public void setPunctaj(int punctaj) {
		this.punctaj = punctaj;
	}

	public int getNr_proiecte() {
		return nr_proiecte;
	}
	public void setNr_proiecte(int nr_proiecte , String[] denumiriProiecte) {

		this.nr_proiecte = nr_proiecte;
		this.denumiriProiecte = new String[nr_proiecte];
		for( int i = 0; i < nr_proiecte; i++)
		{

		}
	}

	public void statutAplicant () {
        int pragAcceptare = 80;
        System.out.println("Aplicantul" + this.nume + " " + this.prenume + (this.punctaj > pragAcceptare ? "" : "nu") +" nu a fost acceptat ");
	}

	@Override
	public String toString() {
		return "Aplicant{" +
				"nume='" + nume + '\'' +
				", prenume='" + prenume + '\'' +
				", varsta=" + varsta +
				", punctaj=" + punctaj +
				", nr_proiecte=" + nr_proiecte +
				", denumiriProiecte=" + Arrays.toString(denumiriProiecte) +
				'}';
	}
}
