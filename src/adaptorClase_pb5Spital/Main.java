package adaptorClase_pb5Spital;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        IMedicamentFarmacie medicamentFarmacie = new MedicamentFarmacie();

        IMedicamentFarmacie adaptor = new MedicamentAdaptor("medicament spital");

        List<IMedicamentFarmacie> medicamente = List.of(medicamentFarmacie, adaptor);
        adaptor.cumparaMedicament();
        medicamente.forEach(IMedicamentFarmacie::cumparaMedicament);
    }
}
