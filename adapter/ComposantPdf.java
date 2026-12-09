package adapter;

// Composant existant : on ne veut pas le recoder
public class ComposantPdf {

    public int pdfFixeContenu(String contenu) {
        System.out.println("[ComposantPdf] pdfFixeContenu : " + contenu);
        return 0;
    }

    public int pdfPrepareAffichage() {
        System.out.println("[ComposantPdf] pdfPrepareAffichage()");
        return 0;
    }

    public int pdfRafraichir() {
        System.out.println("[ComposantPdf] pdfRafraichir()");
        return 0;
    }

    public int pdfTermineAffichage() {
        System.out.println("[ComposantPdf] pdfTermineAffichage()");
        return 0;
    }

    public int pdfEnvoieImprimante() {
        System.out.println("[ComposantPdf] pdfEnvoieImprimante()");
        return 0;
    }
}