package adapter;

// Nouveau composant existant : on ne veut pas le recoder
public class ComposantWord {

    public int wordFixeTexte(String texte) {
        System.out.println("[ComposantWord] wordFixeTexte : " + texte);
        return 0;
    }

    public int wordMiseEnPage() {
        System.out.println("[ComposantWord] wordMiseEnPage()");
        return 0;
    }

    public int wordActualise() {
        System.out.println("[ComposantWord] wordActualise()");
        return 0;
    }

    public int wordFermeDocument() {
        System.out.println("[ComposantWord] wordFermeDocument()");
        return 0;
    }

    public int wordEnvoieImprimante() {
        System.out.println("[ComposantWord] wordEnvoieImprimante()");
        return 0;
    }
}