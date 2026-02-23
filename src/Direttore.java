import java.lang.reflect.Array;
import java.util.ArrayList;

public class Direttore implements ClientObserver{
    public Direttore(String n, String s){
        directorName = n;
        directorSurname = s;
        clienti_registrati = new ArrayList<>();
    }

    public void createCampionario() {
        Campionario campionario = Campionario.getInstance();
    }

    public void printDirector(){
        System.out.println("Direttore: " + directorName + " " + directorSurname);
    }



   public void aggiungiProdottoAlCampionario( Prodotto prodotto){
        Campionario campionario = Campionario.getInstance();
        campionario.addProduct(prodotto);
   }

   public void rimuoviProdottoDaCampionario(Prodotto prodotto){
        Campionario campionario = Campionario.getInstance();
        campionario.removeProduct(prodotto);
   }

   public void stampaCampionario(){
        Campionario campionario = Campionario.getInstance();
        campionario.stampaCampionario();
   }

   public ArrayList<Prodotto> trasferisciCampionarioAlMagazzino(){
        Campionario campionario = Campionario.getInstance();
        return campionario.trasferisciCampionario();
   }


    //meotod per l'observer nel caso in cui un commesso osservato dal direttore notifichi la registrazione di un nuovo cliente
   @Override
   public void UpdateListaClienti(Cliente cliente){
        registerClient(cliente);
    }

    public void registerClient(Cliente c){
        boolean found = false;
        for (Cliente cliente : clienti_registrati){ //if (clienti_registrati.contains(c)) alternativa
            if (cliente.getClientName().equals(c.getClientName()) && cliente.getClientSurname().equals(c.getClientSurname())
                    && cliente.getClientNumber().equals(c.getClientNumber())){
                found = true;
                break;
            }
        }
        if (found)
            System.out.println("Cliente già registrato!");
        else{
            clienti_registrati.add(c);
        }
    }

    public void printClientList(){
        System.out.println("Lista Clienti negozio: ");
        for (Cliente c : clienti_registrati){
            c.printClient();
        }
    }

    public void setDirectorName(String name){
        directorName = name;
    }

    public void setDirectorSurname(String surname){
        directorSurname = surname;
    }

    public String getDirectorName(){
        return directorName;
    }

    public String getDirectorSurname(){
        return directorSurname;
    }


    private String directorName;
    private String directorSurname;

    private ArrayList<Cliente> clienti_registrati;


}
