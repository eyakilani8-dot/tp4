
package techstore;

import java.util.ArrayList;

public class Test {

    public static void main(String[] args) {

        // =================================
        // PARTIE 1 : PERSONNES ET ADRESSES
        // =================================

        System.out.println("===== PARTIE 1 =====");

        Adresse a1 = new Adresse("Monastir", 5000);
        Adresse a2 = new Adresse("Ben Arous", 1133);
        Adresse a3 = new Adresse("Ben Arous", 1145);

        System.out.println("L'adresse a1 : " + a1);
        System.out.println("L'adresse a2 : " + a2);
        System.out.println("L'adresse a3 : " + a3);

        Personne p1 = new Personne(
            "01111111", "Kbayer", "Jasser",
            "Jendouba", 8160
        );

        Personne p2 = new Personne(
            "02222222", "Smida", "Ghayth", a1
        );

        System.out.println("La personne p1 : " + p1);
        System.out.println("La personne p2 : " + p2);

        p1.setNom("Ben Ali");
        p1.setPrenom("Ahmed");
        p1.setAdresse(a2);

        System.out.println("\nAprès modification :");
        System.out.println("p1 : " + p1);
        System.out.println("p2 : " + p2);


        // =================================
        // PARTIE 2 : GESTION DU STOCK
        // =================================

        System.out.println("\n===== PARTIE 2 =====");

        ArrayList<String> noms = new ArrayList<>();
        ArrayList<Double> prix = new ArrayList<>();
        ArrayList<Long> quantites = new ArrayList<>();

        noms.add("Micro Casque 588 Filaire");
        prix.add(120.0);
        quantites.add(10L);

        noms.add("Clavier Gaming");
        prix.add(85.0);
        quantites.add(15L);

        noms.add("Souris Gaming");
        prix.add(45.0);
        quantites.add(20L);

        Stock stock = new Stock(noms, prix, quantites);

        // 1. Ajouter Apple iPad
        stock.ajouterArticle(
            "Apple iPad 8e Génération", 1269.0, 8
        );

        System.out.println("\nAprès ajout :");
        System.out.println(stock);

        // Récupérer la référence de l'iPad
        String refIPad = null;

        for (Element e : stock.getArticleList()) {
            if (e.getNomArticle().equals("Apple iPad 8e Génération")) {
                refIPad = e.getReferenceArticle();
                break;
            }
        }

        // 2. Modifier le prix et le nom
        if (refIPad != null) {
            stock.modifierArticle(
                refIPad,
                "Apple iPad 8e Génération",
                1629.0,
                8
            );
        }

        System.out.println("\nAprès modification :");
        System.out.println(stock);

        // Récupérer la nouvelle référence après modification
        refIPad = null;

        for (Element e : stock.getArticleList()) {
            if (e.getNomArticle().equals("Apple iPad 8e Génération")) {
                refIPad = e.getReferenceArticle();
                break;
            }
        }

        // 3. Augmenter la quantité de 3
        if (refIPad != null) {
            stock.incrementerQuantiteArticle(refIPad, 3);
        }

        System.out.println("\nAprès augmentation :");
        System.out.println(stock);

        // 4. Supprimer Micro Casque
        String refCasque = null;

        for (Element e : stock.getArticleList()) {
            if (e.getNomArticle().equals("Micro Casque 588 Filaire")) {
                refCasque = e.getReferenceArticle();
                break;
            }
        }

        if (refCasque != null) {
            stock.supprimerArticle(refCasque);
        }

        // 5. Affichage final
        System.out.println("\n===== STOCK FINAL =====");
        System.out.println(stock);

        System.out.println("Nombre d'articles : "
                           + stock.getArticleNb());
    }
}

