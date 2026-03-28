package SimpleFactory;

import java.util.Arrays;
import java.util.List;

public class Main {
   static void(){
        FactorySupa factorySupa = FactorySupa.getInstanta();
        try {
            Supa supa1 = factorySupa.getSupa(TipSupa.LEGUME, "supa casei");
            Supa supa2 = factorySupa.getSupa(TipSupa.LEGUME, "supa1");
            Supa supa3 = factorySupa.getSupa(TipSupa.LEGUME, "supa 2");


            List<Supa> supe = Arrays.asList(supa1, supa2, supa3)
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
