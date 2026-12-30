
package techstore;

public class Element {
    private Article article;
    private long quantite;

    // Constructeur 1
    public Element(Article article, long quantite) {
        if (article == null || quantite < 0) {
            throw new IllegalArgumentException("Données invalides");
        }

        this.article = article;
        this.quantite = quantite;
    }

    // Constructeur 2
    public Element(String nom, double prix, long quantite) {
        this(new Article(nom, prix), quantite);
    }

    public Article getArticle() {
        return article;
    }

    public long getQuantite() {
        return quantite;
    }

    public String getReferenceArticle() {
        return article.getReference();
    }

    public String getNomArticle() {
        return article.getNom();
    }

    public double getPrixArticle() {
        return article.getPrix();
    }

    public void setArticle(Article article) {
        if (article == null) {
            throw new IllegalArgumentException("Article invalide");
        }
        this.article = article;
    }

    public void setQuantite(long quantite) {
        if (quantite < 0) {
            throw new IllegalArgumentException("Quantité négative");
        }
        this.quantite = quantite;
    }

    public void incrementerQuantite(long q) {
        if (q <= 0) {
            throw new IllegalArgumentException("Quantité invalide");
        }
        quantite += q;
    }

    public void decrementerQuantite(long q) {
        if (q <= 0 || q > quantite) {
            throw new IllegalArgumentException("Quantité insuffisante");
        }
        quantite -= q;
    }

    // Modifier l'article et la quantité
    public void modifier(String nom, double prix, long quantite) {
        if (quantite < 0) {
            throw new IllegalArgumentException("Quantité négative");
        }

        this.article = new Article(nom, prix);
        this.quantite = quantite;
    }

    // Comparaison avec une référence
    public boolean equals(String reference) {
        return article.getReference().equals(reference);
    }

    // Comparaison avec un autre article
    public boolean equals(Article autre) {
        return autre != null &&
               article.getReference().equals(autre.getReference());
    }

    @Override
    public String toString() {
        return "Element [article=" + article
                + ", quantite=" + quantite + "]";
    }
}
