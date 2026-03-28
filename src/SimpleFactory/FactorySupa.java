package SimpleFactory;

public class FactorySupa {
    private static FactorySupa instanta;

    public FactorySupa() {

    }

    public static FactorySupa getInstanta(){
        if(FactorySupa.instanta==null){
            FactorySupa.instanta = new FactorySupa();
        }
        return FactorySupa.instanta;
    }

    public Supa getSupa(TipSupa tipSupa, String denumrie) throws Exception {
        switch (tipSupa){
            case TipSupa.LEGUME ->return new SupaLegume(denumire);
            case TipSupa.CIUPERCI ->return new SupaCiuperci(denumire);
            default-> throw new Exception("Tip invalid de supa");
        }
    }
    public Supa getSupa(TipSupa tipSupa, String denumrie, Double gramaj) throws Exception {
        switch (tipSupa){
            case TipSupa.VITA ->return new SupaVita(denumire, gramaj);
            default-> this.getSupa(tipSupa, denumrie);
        }
    }
}
