package adapter;

public class DocumentHtml implements Document {
    private String contenu;

    @Override
    public int setContenu(String contenu) {
        this.contenu = contenu;
        System.out.println("[HTML] contenu fixe : " + contenu);
        return 0;
    }

    @Override
    public int dessine() {
        System.out.println("[HTML] dessin de la page : " + contenu);
        return 0;
    }

    @Override
    public int imprime() {
        System.out.println("[HTML] impression directe");
        return 0;
    }
}