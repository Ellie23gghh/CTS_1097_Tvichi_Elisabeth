import simplefactory.FactoryPersonal;
import simplefactory.PersonalSpital;
import simplefactory.TipPersonalSpital;
import singleton.BazaDeDateEnum;
import singleton.BazaDeDateLazy;


public class Main {
    public static void main(String[] args) {
        BazaDeDateLazy instanta = BazaDeDateLazy.getInstanta("BazdATE",3);
        System.out.println(instanta);

        //singleton.BazaDeDateLazy instanta2 = singleton.BazaDeDateLazy.getInstanta()
        BazaDeDateEnum instanta3 = BazaDeDateEnum.instanta;
        System.out.println(instanta3);

        PersonalSpital medic = FactoryPersonal.getPersonal(TipPersonalSpital.Medic);
        medic.afiseaza();

    }
}