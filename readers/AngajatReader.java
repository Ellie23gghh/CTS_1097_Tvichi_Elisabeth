public class AngajatReader extends AplicantReader{
 
  public List<Aplicant> citireAplicanti (String numeFisier) throws FileNotFoundException {
       Scanner scanner = new Scanner (new File(numeFisier));
       scanner.useDelimiter(",");
       List<Aplicant> angajati = new ArrayList<>();

       while(scanner.hasNext()){
        Angajat angajat = new Angajat();
        super.citireAplicant(scanner, angajat);
        
       }








  }




}

