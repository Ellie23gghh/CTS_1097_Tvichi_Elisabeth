package singleton;

public class BazaDeDateHelper{

    private String denumire;
    private int numarCampuri;

    private static class BazaDeDateInner{
        private static BazaDeDateHelper instanta = new BazaDeDateHelper();
    }

    private static BazaDeDateHelper instanta = null;

    public static synchronized BazaDeDateHelper getInstanta() {
       return BazaDeDateHelper.instanta;
    }

    public BazaDeDateHelper() {
        this.denumire = "BD";
        this.numarCampuri = 2;
    }

    @Override
    public String toString() {
        return "singleton.BazaDeDateHelper{" +
                "denumire='" + denumire + '\'' +
                ", numarCampuri=" + numarCampuri +
                '}';
    }
}
