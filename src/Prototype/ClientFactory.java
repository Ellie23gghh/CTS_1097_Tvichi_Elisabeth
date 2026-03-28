package Prototype;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ClientFactory {
    Map<String, Client> clienti;

    public ClientFactory(){
        this.clienti = new HashMap<>();
    }

    public void adaugaClient(Client client){
        this.clienti.put(client.getNumarTelefon() , client);
    }

    public Client getClient(String numarTelefon) throws IllegalAccessException {
        Client client = clienti.get(numarTelefon);

        if(client == null){
            Scanner scanner = new Scanner(System.in);
            throw  new IllegalAccessException("Clientul nu exista");
        }
    }
}
