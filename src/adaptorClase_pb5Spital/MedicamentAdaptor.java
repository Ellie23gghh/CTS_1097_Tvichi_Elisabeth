package adaptorClase_pb5Spital;

public class MedicamentAdaptor extends MedicamentSpital implements IMedicamentFarmacie {

    public MedicamentAdaptor(String nume) {
        super(nume);
    }

    @Override
    public void cumparaMedicament() {
        System.out.println("Achizitia medicament se face prin interfata noua");
        super.achizitioneazaMedicament();
    }
}
