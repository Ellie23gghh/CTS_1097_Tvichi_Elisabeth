import java.util.List;



public class StudentReader extends AplicantReader {

     Scanner scanner = new Scanner (String numeFisier);
     scanner.useDelimiter('|\n')
     List<Aplicant> studenti = new ArrayList();
     Student student = new Student();
      ehile(scanner.hasNext()){
          super.citireAplicant(scanner, student );
          int anStudii = scanner.nextInt();
          String facultate = scanner.next();
      }
     studenti.add(student);
     return studenti;

     

}