package adapter;

// Nouvel adaptateur : Document -> ComposantWord
public class DocumentWord implements Document {
    private ComposantWord outilWord;

    public DocumentWord() {
        outilWord = new ComposantWord();
    }

    @Override
    public int setContenu(String contenu) {
        return outilWord.wordFixeTexte(contenu);
    }

    @Override
    public int dessine() {
        outilWord.wordMiseEnPage();
        outilWord.wordActualise();
        return outilWord.wordFermeDocument();
    }

    @Override
    public int imprime() {
        return outilWord.wordEnvoieImprimante();
    }
}