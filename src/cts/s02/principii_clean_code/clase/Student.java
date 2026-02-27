package cts.s02.principii_clean_code.clase;

import java.util.Arrays;

public class Student extends Aplicant {
	protected String facultate;
	protected int anStudii;
	private static int sumaFinantata;

	public Student() {
		super();
	}

	public Student(String nume, String prenume, int varsta, int punctaj, int nr_proiecte, String[] denumireProiect, String facultate, int anStudii) {
		super(nume, prenume, varsta, punctaj, nr_proiecte, denumireProiect);
		this.facultate = facultate;
		this.anStudii = anStudii;
	}

	public String getFacultate() {
		return this.facultate;
	}

	public void setFacultate(String facultate) {
		this.facultate = facultate;
	}

	public int getAn_studii() {
		return this.anStudii;
	}

	public void setAn_studii(int anStudii) {
		this.anStudii = anStudii;
	}

	@Override
	public String toString() {
		return  super.toString() +  ", DenumireProiect=" + Arrays.toString(this.denumiriProiecte)
				+ "Facultate=" + this.facultate + ", An studii=" + this.anStudii ;
	}
	
	
	public void afisareFinantare() {
		sumaFinantata=20;
		System.out.println("Studentul"+ getNume()+ " " + getPrenume() +" primeste"+ sumaFinantata +" Euro/zi in proiect.");

	}
	
}
