package memento;

public class Main {
    public static void main(String[] args) {
        Autobuz a1 = new Autobuz("model1", 2002, 20, 15, "Vlad");
        Autobuz a2 = new Autobuz("model1", 1997, 20, 50, "Vasile");

        System.out.println(a1);

        AutobuzMemento autobuzMemento = a1.salvareMemento();

        a1.setNumeSofer("Ionel");
        a1.setConsumMediu(10.8);
        System.out.println(a1);

        a1.restaurareMemento(autobuzMemento);
        System.out.println(a1);
    }
}
