package resources;

import java.util.Objects;

public class Cliente {
    public Cliente(String name, String surname, String telephone){
        clientName = name;
        clientSurname = surname;
        clientNumber = telephone;
    }

    public void printClient(){
        System.out.println("-resources.Cliente : " + clientName + " " + clientSurname + ", Numero di telefono: " + clientNumber);
    }

    public boolean equals(Cliente c){
        return Objects.equals(clientName, c.clientName) && Objects.equals(clientSurname, c.clientSurname) && Objects.equals(clientNumber, c.clientNumber);

    }

    public String getClientName(){
        return clientName;
    }

    public String getClientSurname(){
        return clientSurname;
    }

    public String getClientNumber(){
        return clientNumber;
    }

    public void setClientName(String n){
        clientName = n;
    }

    public void setClientSurname(String s){
        clientSurname = s;
    }

    public void setClientNumber(String number){
        clientNumber = number;
    }

    private String clientName;
    private String clientSurname;
    private String clientNumber;
}

