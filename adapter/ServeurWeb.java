package adapter;

public class ServeurWeb {

    // Le serveur ne connait que l'interface Document
    private static void traiter(Document document, String contenu) {
        document.setContenu(contenu);
        document.dessine();
        document.imprime();
    }

    public static void main(String[] args) {
        System.out.println("=== Document HTML ===");
        traiter(new DocumentHtml(), "Facture 001");

        System.out.println();
        System.out.println("=== Document PDF ===");
        traiter(new DocumentPdf(), "Bon de livraison 002");

        System.out.println();
        System.out.println("=== Document Word ===");
        traiter(new DocumentWord(), "Devis 003");
    }
}