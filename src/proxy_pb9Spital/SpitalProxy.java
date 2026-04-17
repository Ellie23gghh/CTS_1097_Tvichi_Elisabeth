package proxy_pb9Spital;

public class SpitalProxy implements ISpital {
    private ISpital spital;

    public SpitalProxy(ISpital spital) {
        this.spital = spital;
    }

    @Override
    public void internare(Pacient pacient) {
        if(pacient.isAsigurareSanatate()){
            spital.internare(pacient);
        }else{
            System.out.println("pacientul nu are asigurare si nu a fost internat");
        }
    }
}
