package exercice1;

import java.util.ArrayList;

public class Carte {
    private ArrayList<Plat> entrees = new ArrayList<>();
    private ArrayList<Plat> platsPrincipaux = new ArrayList<>();
    private ArrayList<Plat> desserts = new ArrayList<>();
    private ArrayList<MenuDeBase> menus = new ArrayList<>();

    public void addEntree(Plat entree) {
        this.entrees.add(entree);
    }

    public void addPlatPrincipal(Plat platPrincipal) {
        this.platsPrincipaux.add(platPrincipal);
    }

    public void addDessert(Plat dessert) {
        this.desserts.add(dessert);
    }

    /**
     * Méthode permettant d'ajouter un menu à la carte
     * @param menu
     */
    public void addMenu(MenuDeBase menu) {
        this.menus.add(menu);
    }



    public ArrayList<Plat> getEntrees() {
        return entrees;
    }

    public ArrayList<Plat> getPlatsPrincipaux() {
        return platsPrincipaux;
    }

    public ArrayList<Plat> getDesserts() {
        return desserts;
    }

    public ArrayList<MenuDeBase> getMenus() {
        return menus;
    }
}
