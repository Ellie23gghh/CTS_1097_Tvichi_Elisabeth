package Builder;

public class BuilderRezervare extends  Builder{
    private static BuilderRezervare instanta;

    private boolean areAsezareGeam;
    private boolean areScauneErgonomice;
    private boolean areMuzicaAmbientala;
    private boolean areMasaDecorata;
    private String genMuzica;


    private BuilderRezervare() {
        this.areAsezareGeam = false;
        this.areScauneErgonomice = false;
        this.areMuzicaAmbientala = false;
        this.areMasaDecorata = false;
        this.genMuzica = "necunoscut";
    }

    public BuilderRezervare setAreAsezareGeam(boolean areAsezareGeam) {
        this.areAsezareGeam = areAsezareGeam;
        return  this;
    }

    public BuilderRezervare setAreScauneErgonomice(boolean areScauneErgonomice) {
        this.areScauneErgonomice = areScauneErgonomice;
        return  this;
    }

    public BuilderRezervare setAreMuzicaAmbientala(boolean areMuzicaAmbientala) {
        this.areMuzicaAmbientala = areMuzicaAmbientala;
        return  this;
    }

    public BuilderRezervare setAreMasaDecorata(boolean areMasaDecorata) {
        this.areMasaDecorata = areMasaDecorata;
        return  this;
    }

    public BuilderRezervare setGenMuzica(String genMuzica) {
        this.genMuzica = genMuzica;
        return  this;
    }

    @Override
    public Rezervare build() {
        return new  Rezervare(this.areAsezareGeam, this.areScauneErgonomice ,this.areMuzicaAmbientala, this.areMasaDecorata, this.genMuzica);

    }

    public static BuilderRezervare getInstance(){
        if(BuilderRezervare.instanta == null){
           // BuilderRezervare instanta
        }
    }
}
