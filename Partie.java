public class Partie {
    private Joueur joueur;
    private Quiz quiz;
    private int score;

    public Partie(Joueur joueur, Quiz quiz, int score) {
        this.joueur = joueur;
        this.quiz = quiz;
        this.score = score;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "Partie : " + joueur + ", " + quiz.getNom() + ", score = " + score;
    }
}
