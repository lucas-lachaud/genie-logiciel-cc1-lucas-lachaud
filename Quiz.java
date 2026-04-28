import java.util.ArrayList;
import java.util.List;

public class Quiz {
    private String nom;
    private Categorie categorie;
    private Redacteur redacteur;
    private List<Question> questions;

    public Quiz(String nom, Categorie categorie, Redacteur redacteur) {
        this.nom = nom;
        this.categorie = categorie;
        this.redacteur = redacteur;
        this.questions = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public Redacteur getRedacteur() {
        return redacteur;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void ajouterQuestion(Question question) {
        questions.add(question);
    }

    @Override
    public String toString() {
        return nom + " " + categorie;
    }
}
