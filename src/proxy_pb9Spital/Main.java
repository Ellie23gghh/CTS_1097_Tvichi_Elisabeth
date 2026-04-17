package proxy_pb9Spital;

import facade.Pacient;

public class Main {
    public static void main(String[] args) {
        ISpital spital = new Spital();
        SpitalProxy spital2 = new SpitalProxy(spital);



    }
}
