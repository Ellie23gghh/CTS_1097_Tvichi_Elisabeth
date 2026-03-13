package factorymethod;

import simplefactory.PersonalSpital;
import simplefactory.TipPersonalSpital;

public abstract class FactoryMethodPersonal {
    public abstract  PersonalSpital getPersonal(TipPersonalSpital tipPersonalSpital);



}
