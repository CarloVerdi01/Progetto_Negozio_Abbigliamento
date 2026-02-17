// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.


import java.util.ArrayList;

public class Main {
   public static void main(String[] args) {
      Negozio negozio = new Negozio();
      Magazzino magazzino = new Magazzino();
      Direttore direttore = new Direttore("Marco", "Donati");
      Commesso commesso = new Commesso("Luisella", "Bonchi");
      Magazziniere magazziniere = new Magazziniere ("Mattia", "Donati");
      direttore.printDirector();
      commesso.printClerk();
      magazziniere.printStore();
      //registro obsevers
      commesso.registerClerkObserver(magazziniere);
      magazziniere.registerStoreObserver(commesso);
      commesso.registerClientObserver(direttore);

      Prodotto jordan1 = new Shoes("Scarpe", "Air jordan 4", "44", "Nike", 450, "Brown", "Air Jordan edizione limitata in collaborazione con Travis Scott");
      Prodotto jordan2 = new Shoes("Scarpe", "Air jordan 4", "43", "Nike", 450, "Brown", "Air Jordan edizione limitata in collaborazione con Travis Scott");
      Prodotto jordan3 = new Shoes("Scarpe", "Air jordan 4", "47", "Nike", 450, "Brown", "Air Jordan edizione limitata in collaborazione con Travis Scott");
      Prodotto polo1 = new Abbigliamento("Abbigliamento", "Maglietta Polo", "M", "Ralph Lauren", 120, "Red", "Maglietta Paolo classica" );
      Prodotto polo2 = new Abbigliamento("Abbigliamento", "Maglietta Polo", "S", "Ralph Lauren", 120, "Red", "Maglietta Paolo classica" );
      Prodotto polo3 = new Abbigliamento("Abbigliamento", "Maglietta Polo", "L", "Ralph Lauren", 120, "Red", "Maglietta Paolo classica" );
      Prodotto cintura1 = new Accessori("Accessorio", "Cintura Hermes", "Unica", "Hermes", "Nero", "Cintura Hermes nera con fibbia con logo", 350);
      Prodotto cintura2 = new Accessori("Accessorio", "Cintura Hermes", "Unica", "Hermes", "Blu", "Cintura Hermes nera con fibbia con logo", 350);
      Prodotto cintura3 = new Accessori("Accessorio", "Cintura Hermes", "Unica", "Hermes", "Verde", "Cintura Hermes nera con fibbia con logo", 350);
      Prodotto cintura4 = new Accessori("Accessorio", "Cintura Hermes", "Unica", "Hermes", "Arancione", "Cintura Hermes nera con fibbia con logo", 350);
      Prodotto scarpa_mello = new Shoes("Scarpe", "McQueen", "43", "Alexander McQueen", 450, "White", "Scarpa Alexander McQueen bianca coon retro nero e lacci neri");
      Prodotto pantalone_mello = new Abbigliamento("Abbigliamento", "Pantalone 3/4", "M", "Cose da Pazzi", 250, "Black", "Pantalone nero 3/4 di Cose da Pazzi");
      Prodotto maglietta_mello = new Abbigliamento("Abbigliamento", "Maglietta Porsche 911", "M", "Cose da Pazzi", 25, "White", "Maglietta Porsche 911 di Cose da Pazzi");
      Prodotto collanina_mello = new Accessori("Accesorio", "Catenina con croce", "Unica", "Roba di Marco", "Gold", "Pendente dorato donato da Marco", 500);
      Prodotto occhiale_mello = new Accessori("Accessori", "Occhiale Matrix", "Unica", "Cose da Pazzi", "black", "Occhialo da mAtrix nero", 200);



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

      Cliente cliente = new Cliente("Mattia", "Donati", "3385685679");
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

      commesso.payCart(carrello1, "Mattia", "Donati", "337484748");

      direttore.printClientList();
      commesso.elencaProdottiCarrello(carrello1);










   }

}