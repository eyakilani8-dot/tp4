
package techstore;

public class Article {
    private static int compteur = 0;

    private int id;
    private String nom;
    private String reference;
    private double prix;

    public Article(String nom, double prix) {
        compteur++;
        this.id = compteur;
        this.nom = nom;
        this.prix = prix;
        this.reference = genererReference();
    }

    private String genererReference() {
        String nomSansEspaces = nom.replace(" ", "");
        String ref = "";

        for (int i = 0; i < nomSansEspaces.length(); i++) {
            if (i % 5 == 0) {
                ref += nomSansEspaces.charAt(i);
            }
        }

        return ref + id;
    }

    public int getId() {
        return id;
    }

    public String getReference() {
        return reference;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setNom(String nom) {
        this.nom = nom;
        this.reference = genererReference();
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    // Modifier seulement le nom
    public void modifier(String nom) {
        this.nom = nom;
        this.reference = genererReference();
    }

    // Modifier le nom et le prix
    public void modifier(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
        this.reference = genererReference();
    }

    @Override
    public String toString() {
        return "id=" + id + ", nom=" + nom
                + ", reference=" + reference
                + ", prix=" + prix;
    }
}
