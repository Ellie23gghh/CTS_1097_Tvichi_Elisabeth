package facade;

import java.util.List;

public class Main {
    public static void main(String[] args){
        Medic medic = new Medic("Popescu", List.of(new Pacient(12, "Elena", 1),
                                                            new Pacient(14,"Ion",3),
                                                            new Pacient(13,"Ion",2)));


        Salon salon = new Salon(2);
        SpitalFacade facade = new SpitalFacade(medic, salon);

        facade.internarePacient(12);
        facade.internarePacient(13);
        facade.internarePacient(14);



    }
}
