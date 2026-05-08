package memento;

public class Autobuz {
    private String model;
    private int anFabricatie;
    private int nrLocuri;
    private String numeSofer;
    private double consumMediu;

    public Autobuz(String model, int anFabricatie, double consumMediu, int nrLocuri, String numeSofer) {
        this.model = model;
        this.anFabricatie = anFabricatie;
        this.consumMediu = consumMediu;
        this.nrLocuri = nrLocuri;
        this.numeSofer = numeSofer;
    }


    public String getNumeSofer() {
        return numeSofer;
    }

    public void setNumeSofer(String numeSofer) {
        this.numeSofer = numeSofer;
    }

    public double getConsumMediu() {
        return consumMediu;
    }

    public void setConsumMediu(double consumMediu) {
        this.consumMediu = consumMediu;
    }
}
