package adaptorObiecte_pb5Spital;

public class MedicamentAdaptor implements IMedicamentFarmacie{
    private MedicamentSpital medicamentSpital;

    public MedicamentAdaptor(MedicamentSpital medicamentSpital) {
        this.medicamentSpital = medicamentSpital;
    }

    @Override
    public void cumparaMedicament() {
        System.out.println("Achizitia medicament ");
        this.medicamentSpital.achizitioneazaMedicament();
    }
}
