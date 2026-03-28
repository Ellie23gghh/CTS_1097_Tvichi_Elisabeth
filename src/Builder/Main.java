package Builder;

public class Main {
    public static void main(String[] args){
        BuilderRezervare builder = new BuilderRezervare();
        Rezervare rez = builder.build();

        System.out.println(rez);
    }
}
