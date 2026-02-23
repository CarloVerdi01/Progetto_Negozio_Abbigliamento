// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.


import java.util.ArrayList;

public class Main {
   public static void main(String[] args) {
      Negozio negozio = new Negozio();
      Magazzino magazzino = new Magazzino();
      Direttore direttore = new Direttore("Nome_Direttore", "Cognome_Direttore");
      Commesso commesso = new Commesso("Nome_Commesso", "Cognome_Commesso");
      Magazziniere magazziniere = new Magazziniere ("Nome_Magazziniere", "Cognome_Magazziniere");
      direttore.printDirector();
      commesso.printClerk();
      magazziniere.printStore();
      //registro obsevers
      commesso.registerClerkObserver(magazziniere);
      magazziniere.registerStoreObserver(commesso);
      commesso.registerClientObserver(direttore);

      Prodotto jordan1 = new Shoes("Scarpe", "Sneakers", "44", "Nike", 100, "Brown", "Sneakers Nike");
      Prodotto jordan2 = new Shoes("Scarpe", "Sneakers", "43", "Nike", 100, "Brown", "Sneakers Nike");
      Prodotto jordan3 = new Shoes("Scarpe", "Sneakers", "47", "Nike", 100, "Brown", "Sneakers Nike");
      Prodotto polo1 = new Abbigliamento("Abbigliamento", "Maglietta", "M", "Adidas", 50, "Red", "Maglietta Adidas classica" );
      Prodotto polo2 = new Abbigliamento("Abbigliamento", "Maglietta", "S", "Adidas", 50, "Red", "Maglietta Adidas classica" );
      Prodotto polo3 = new Abbigliamento("Abbigliamento", "Maglietta", "L", "Adidas", 50, "Red", "Maglietta Adidas classica" );
      Prodotto cintura1 = new Accessori("Accessorio", "Cintura", "Unica", "Prada", "Nero", "Cintura Prada", 100);
      Prodotto cintura2 = new Accessori("Accessorio", "Cintura", "Unica", "Prada", "Blu", "Cintura Prada", 100);
      Prodotto cintura3 = new Accessori("Accessorio", "Cintura", "Unica", "Prada", "Verde", "Cintura Prada", 100);
      Prodotto cintura4 = new Accessori("Accessorio", "Cintura", "Unica", "Prada", "Arancione", "Cintura Prada", 100);
      Prodotto scarpa_mello = new Shoes("Scarpe", "McQueen", "43", "Alexander McQueen", 150, "White", "Scarpa Alexander McQueen bianca coon retro nero e lacci neri");
      Prodotto pantalone_mello = new Abbigliamento("Abbigliamento", "Pantalone cargo", "M", "Zara", 250, "Black", "Pantalone Cargo zara");
      Prodotto maglietta_mello = new Abbigliamento("Abbigliamento", "Maglietta", "M", "Zara", 25, "White", "Maglietta Zara");
      Prodotto collanina_mello = new Accessori("Accessorio", "Collana", "Unica", "Brand", "Gold", "Collana", 50);
      Prodotto occhiale_mello = new Accessori("Accessori", "Occhiali", "Unica", "Brand", "black", "Occhiali", 70);



      //Direttore crea campionario con vari prodotti
      direttore.createCampionario();
      direttore.aggiungiProdottoAlCampionario(jordan1);
      direttore.aggiungiProdottoAlCampionario(jordan2);
      direttore.aggiungiProdottoAlCampionario(jordan3);
      direttore.aggiungiProdottoAlCampionario(polo1);
      direttore.aggiungiProdottoAlCampionario(polo2);
      direttore.aggiungiProdottoAlCampionario(polo3);
      direttore.aggiungiProdottoAlCampionario(cintura1);
      direttore.aggiungiProdottoAlCampionario(cintura2);
      direttore.aggiungiProdottoAlCampionario(cintura3);
      direttore.aggiungiProdottoAlCampionario(scarpa_mello);
      direttore.aggiungiProdottoAlCampionario(pantalone_mello);
      direttore.aggiungiProdottoAlCampionario(maglietta_mello);
      direttore.aggiungiProdottoAlCampionario(collanina_mello);
      direttore.aggiungiProdottoAlCampionario(occhiale_mello);
      direttore.rimuoviProdottoDaCampionario(occhiale_mello);
      direttore.stampaCampionario();


      //I prodotti del camiopnario prima vengono inseriti nel magazzino
      magazziniere.inserisciCampionario(magazzino, direttore.trasferisciCampionarioAlMagazzino());
      magazziniere.printMagazzino(magazzino);

      //Poi un modello per prodotto viene portato nel negozio per allestirlo
      commesso.AllestisciNegozio(negozio, magazziniere.passaAlNegozio(magazzino));

      commesso.aggiungiAlNegozio(negozio, magazziniere.passaAlCommesso(magazzino, cintura3));
      commesso.rimuoviDaNegozio(negozio, cintura3);
      magazziniere.printMagazzino(magazzino);
      commesso.StampaCatalogoNegozio(negozio);


      Cliente cliente = new Cliente("Nome_Cliente", "Cognome_Cliente", "3385685679");
      Carrello carrello1 = commesso.creaCarrello();

      commesso.addProductToCart(negozio, magazzino, carrello1, jordan1);
      commesso.addProductToCart(negozio, magazzino, carrello1, cintura2);
      commesso.addProductToCart(negozio, magazzino, carrello1, cintura3);
      commesso.addProductToCart(negozio, magazzino, carrello1, polo1);
      commesso.addProductToCart(negozio, magazzino, carrello1, polo2);
      commesso.addProductToCart(negozio, magazzino, carrello1, cintura4);
      commesso.addProductToCart(negozio, magazzino, carrello1, scarpa_mello);
      commesso.addProductToCart(negozio, magazzino, carrello1, pantalone_mello);
      commesso.addProductToCart(negozio, magazzino, carrello1, maglietta_mello);
      commesso.addProductToCart(negozio, magazzino, carrello1, collanina_mello);
      commesso.addProductToCart(negozio, magazzino, carrello1, occhiale_mello);

      commesso.elencaProdottiCarrello(carrello1);
      commesso.StampaCatalogoNegozio(negozio);
      magazziniere.printMagazzino(magazzino);


      commesso.payCart(carrello1, cliente.getClientName(), cliente.getClientSurname(), cliente.getClientNumber());

      direttore.printClientList();
      commesso.elencaProdottiCarrello(carrello1);






   }

}