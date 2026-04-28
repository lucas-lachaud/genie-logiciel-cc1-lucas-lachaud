import java.util.ArrayList;
import java.util.List;

public class Question {
    private String titre;
    private List<Reponse> reponses;

    public Question(String titre) {
        this.titre = titre;
        this.reponses = new ArrayList<>();
    }

    public String getTitre() {
        return titre;
    }

    public List<Reponse> getReponses() {
        return reponses;
    }

    public void ajouterReponse(Reponse reponse) {
        if (reponses.size() < 4) {
            reponses.add(reponse);
        }
    }

    @Override
    public String toString() {
        return titre;
    }
}
