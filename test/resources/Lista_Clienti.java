package resources;

import resources.Cliente;

import java.util.ArrayList;
public class Lista_Clienti {
    public Lista_Clienti(String name){
        listName = name;
        lista_clienti=new ArrayList<>();
    }

    public void addClient(Cliente c){
        lista_clienti.add(c);
    }

    public void printClientList(){
        System.out.println("Lista Clienti negozio: ");
        for (Cliente cliente : lista_clienti){
            cliente.printClient();
        }
    }


    private ArrayList<Cliente> lista_clienti;
    private String listName;

}

