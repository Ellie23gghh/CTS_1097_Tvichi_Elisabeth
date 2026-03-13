package factorymethod;

import simplefactory.Brancardier;
import simplefactory.PersonalSpital;
import simplefactory.TipPersonalSpital;

public class FactoryBrancardier  extends FactoryMethodPersonal{
    @Override
    public PersonalSpital getPersonal(TipPersonalSpital tipPersonalSpital) {
        return new Brancardier();
    }
}
