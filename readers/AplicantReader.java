public abstract class AplicantReader {
    public void citireAplicant (Scanner input, Aplicant ){
             input.useDelimiter(",|\n")

            while(input.hasNext()){
                String nume= input.next();
                String prenume = input.next();
                int varsta = input.nextInt();
                int punctaj = input.nextInt();
                int numeProiecte = input.nextInt();
                String[] denumiriProiecte = innput.nextInt();
                for(int i =0 ; i< denumiriProiecte ; i++)
                    denumiriProiecte[i]=input.next();
                
            }

    }

   public static List<Aplicant> citireAplicant()


}