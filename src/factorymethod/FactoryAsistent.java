package factorymethod;

import simplefactory.Asistent;
import simplefactory.PersonalSpital;
import simplefactory.TipPersonalSpital;

public class FactoryAsistent extends FactoryMethodPersonal{
    @Override
    public PersonalSpital getPersonal(TipPersonalSpital tipPersonalSpital) {
        return new Asistent();
    }
}
