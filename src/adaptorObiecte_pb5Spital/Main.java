package adaptorObiecte_pb5Spital;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        MedicamentSpital medicamentSpital = new MedicamentSpital("medicament");
        IMedicamentFarmacie medicamentFarmacie = new MedicamentFarmacie();

        IMedicamentFarmacie adaptor = new MedicamentFarmacie();

        //List<IMedicamentFarmacie> medicamente = List.of(medicamentSpital, medicamentFarmacie);
        adaptor.cumparaMedicament();
        //medicamente.forEach(IMedicamentFarmacie::cumparaMedicament);
    }
}
