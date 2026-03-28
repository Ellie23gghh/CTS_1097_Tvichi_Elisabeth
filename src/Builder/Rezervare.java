package Builder;

public class Rezervare {
    private boolean areAsezareGeam;
    private boolean areScauneErgonomice;
    private boolean areMuzicaAmbientala;
    private boolean areMasaDecorata;
    private String genMuzica;

    protected Rezervare(boolean areAsezareGeam, boolean areScauneErgonomice, boolean areMuzicaAmbientala, boolean areMasaDecorata, String genMuzica) {
        this.areAsezareGeam = areAsezareGeam;
        this.areScauneErgonomice = areScauneErgonomice;
        this.areMuzicaAmbientala = areMuzicaAmbientala;
        this.areMasaDecorata = areMasaDecorata;
        this.genMuzica = genMuzica;
    }

    @Override
    public String toString() {
        return "Rezervare{" +
                "areAsezareGeam=" + areAsezareGeam +
                ", areScauneErgonomice=" + areScauneErgonomice +
                ", areMuzicaAmbientala=" + areMuzicaAmbientala +
                ", areMasaDecorata=" + areMasaDecorata +
                ", genMuzica='" + genMuzica + '\'' +
                '}';
    }
}
