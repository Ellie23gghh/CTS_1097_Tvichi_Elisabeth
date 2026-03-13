package simplefactory;

public class FactoryPersonal {
    public static PersonalSpital getPersonal (TipPersonalSpital tipPersonalSpital){
        //System.out.println();
        switch(tipPersonalSpital){
            case TipPersonalSpital.Asistent -> {
                return new Asistent();
            }
            case TipPersonalSpital.Medic -> {
                return new Medic();
            }
            case TipPersonalSpital.Brancardier -> {
                return new Brancardier();
            }

        }
        return null;
    }
}
