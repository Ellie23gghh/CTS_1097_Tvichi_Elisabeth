package cts.s02.principii_clean_code.main;

import java.io.FileNotFoundException;
import java.util.List;

import cts.s02.principii_clean_code.clase.Angajat;
import cts.s02.principii_clean_code.clase.Utils;

public class Program {

	public static void main(String[] args) {
		List<Aplicant> listaStudenti;
		try {
			listaStudenti = Utils.readAngajati("studenti.txt");
			for(Aplicant aplicant:listaStudenti)
				System.out.println(aplicant.toString());

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
