
package techstore;

import java.util.ArrayList;

public class Stock {
    private ArrayList<Element> articleList;

    // Constructeur sans paramètres
    public Stock() {
        articleList = new ArrayList<Element>();
    }

    // Constructeur avec une liste d'éléments
    public Stock(ArrayList<Element> articleList) {
        this.articleList = new ArrayList<Element>(articleList);
    }

    // Constructeur avec trois listes
    public Stock(ArrayList<String> noms,
                 ArrayList<Double> prix,
                 ArrayList<Long> quantites) {

        if (noms.size() != prix.size() ||
            noms.size() != quantites.size()) {
            throw new IllegalArgumentException("Listes incompatibles");
        }

        articleList = new ArrayList<Element>();

        for (int i = 0; i < noms.size(); i++) {
            ajouterArticle(noms.get(i), prix.get(i), quantites.get(i));
        }
    }

    public ArrayList<Element> getArticleList() {
        return articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public void setArticleList(ArrayList<Element> articleList) {
        if (articleList == null) {
            throw new IllegalArgumentException("Liste invalide");
        }
        this.articleList = new ArrayList<Element>(articleList);
    }

    // Ajouter un article existant
    public void ajouterArticle(Article article, long quantite) {
        if (article == null || quantite < 0) {
            throw new IllegalArgumentException("Données invalides");
        }

        Element element = new Element(article, quantite);
        articleList.add(element);
    }

    // Surcharge : créer et ajouter un article
    public void ajouterArticle(String nom, double prix, long quantite) {
        Element element = new Element(nom, prix, quantite);
        articleList.add(element);
    }

    // Rechercher un article par référence
    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if (e.equals(reference)) {
                return e;
            }
        }
        return null;
    }

    // Modifier un article
    public boolean modifierArticle(String reference,
                                   String nouveauNom,
                                   double nouveauPrix,
                                   long nouvelleQuantite) {

        Element e = trouverArticle(reference);

        if (e == null) {
            return false;
        }

        e.modifier(nouveauNom, nouveauPrix, nouvelleQuantite);
        return true;
    }

    // Supprimer un article
    public boolean supprimerArticle(String reference) {
        Element e = trouverArticle(reference);

        if (e == null) {
            return false;
        }

        articleList.remove(e);
        return true;
    }

    // Augmenter la quantité
    public boolean incrementerQuantiteArticle(String reference, long q) {
        Element e = trouverArticle(reference);

        if (e == null) {
            return false;
        }

        e.incrementerQuantite(q);
        return true;
    }

    // Diminuer la quantité
    public boolean decrementerQuantiteArticle(String reference, long q) {
        Element e = trouverArticle(reference);

        if (e == null) {
            return false;
        }

        e.decrementerQuantite(q);
        return true;
    }

    @Override
    public String toString() {
        String resultat = "";

        for (Element e : articleList) {
            resultat += e + "\n";
        }

        return resultat;
    }
}
