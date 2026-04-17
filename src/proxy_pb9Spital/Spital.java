package proxy_pb9Spital;

public class Spital implements  ISpital{
    @Override
    public void internare(Pacient pacient) {
        System.out.println("Pacient"+ pacient.getNume() + " a fost internat cu succes");
    }


}
