package memento;

public class AutobuzMemento {
    private String numeSofer;
    private double consumMediu;

    public AutobuzMemento(String numeSofer, double consumMediu) {
        this.numeSofer = numeSofer;
        this.consumMediu = consumMediu;
    }

    public String getNumeSofer() {
        return numeSofer;
    }

    public double getConsumMediu() {
        return consumMediu;
    }

    public AutobuzMemento salvareMememnto(){
        return new AutobuzMemento(this.numeSofer, this.consumMediu);
    }

    public void setNumeSofer(String numeSofer) {
        this.numeSofer = numeSofer;
    }

    public void setConsumMediu(double consumMediu) {
        this.consumMediu = consumMediu;
    }

    public void restaurareMemento(AutobuzMemento autobuzMemento){
        this.numeSofer = autobuzMemento.getNumeSofer();
        this.consumMediu = autobuzMemento.getConsumMediu();
    }


}
