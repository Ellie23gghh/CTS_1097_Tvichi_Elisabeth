package factorymethod;

import simplefactory.Medic;
import simplefactory.PersonalSpital;
import simplefactory.TipPersonalSpital;

public class FactoryMedic extends FactoryMethodPersonal{
    @Override
    public PersonalSpital getPersonal(TipPersonalSpital tipPersonalSpital) {
        return new Medic();
    }
}
