package Builder;

public abstract class Builder {
    private boolean areAsezareGeam;
    private boolean areScauneErgonomice;
    private boolean areMuzicaAmbientala;
    private boolean areMasaDecorata;
    private String genMuzica;



    public abstract Rezervare build();

}
