package singleton;

public enum BazaDeDateEnum {
    instanta;

    private String denumire;
    private int numarCampuri;


    BazaDeDateEnum() {
        this.denumire = "BD";
        this.numarCampuri = 2;
    }

    @Override
    public String toString() {
        return "singleton.BazaDeDateLazy{" +
                "denumire='" + denumire + '\'' +
                ", numarCampuri=" + numarCampuri +
                '}';
    }
}
