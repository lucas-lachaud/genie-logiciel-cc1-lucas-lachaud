
public class Main {
    public static void main(String[] args) {

        Redacteur redacteur = new Redacteur("Lachaud", "Lucas");
        System.out.println("Redacteur : " + redacteur);

        Quiz quiz = new Quiz("Quiz Culture General", Categorie.CULTURE_GENERAL, redacteur);
        System.out.println("Quiz cree : " + quiz);

        Question q1 = new Question("Qu'elle est la capitale de la France ?");
        q1.ajouterReponse(new Reponse("Paris", true, Position.A));
        q1.ajouterReponse(new Reponse("Rome", false, Position.B));
        q1.ajouterReponse(new Reponse("Madrid", false, Position.C));
        q1.ajouterReponse(new Reponse("Berlin", false, Position.D));
        quiz.ajouterQuestion(q1);
        System.out.println("Question ajoutee : " + q1);

        Question q2 = new Question("La plus grande ville de Caledonie ?");
        q2.ajouterReponse(new Reponse("Noumea", true, Position.A));
        q2.ajouterReponse(new Reponse("Kone", false, Position.B));
        q2.ajouterReponse(new Reponse("Dumbea", false, Position.C));
        q2.ajouterReponse(new Reponse("Luengoni", false, Position.D));
        quiz.ajouterQuestion(q2);
        System.out.println("Question ajoutee : " + q2);

        Question q3 = new Question("Qu'elle est la limite de vitesse sur la RT1");
        q3.ajouterReponse(new Reponse("130 km/h", false, Position.A));
        q3.ajouterReponse(new Reponse("70 km/h", false, Position.B));
        q3.ajouterReponse(new Reponse("110 km/h", true, Position.C));
        q3.ajouterReponse(new Reponse("90 km/h", false, Position.D));
        quiz.ajouterQuestion(q3);
        System.out.println("Question ajoutee : " + q3);

        Question q4 = new Question("Qu'elle est l'etoile la plus proche de notre systeme solaire ?");
        q4.ajouterReponse(new Reponse("Sirius", false, Position.A));
        q4.ajouterReponse(new Reponse("Proxima du Centaure", true, Position.B));
        q4.ajouterReponse(new Reponse("Alpha du Centaure", false, Position.C));
        q4.ajouterReponse(new Reponse("L'etoile polaire", false, Position.D));
        quiz.ajouterQuestion(q4);
        System.out.println("Question ajoutee : " + q4);

        Question q5 = new Question("Qu'elle est la planete la plus proche du Soleil ?");
        q5.ajouterReponse(new Reponse("Venus", false, Position.A));
        q5.ajouterReponse(new Reponse("Mercure", true, Position.B));
        q5.ajouterReponse(new Reponse("Mars", false, Position.C));
        q5.ajouterReponse(new Reponse("La Terre", false, Position.D));
        quiz.ajouterQuestion(q5);
        System.out.println("Question ajoutee : " + q5);

        Question q6 = new Question("Qu'elle est le nom de notre galaxie ?");
        q6.ajouterReponse(new Reponse("La Voie lactee", true, Position.A));
        q6.ajouterReponse(new Reponse("Andromede", false, Position.B));
        q6.ajouterReponse(new Reponse("Le Grand Nuage de Magellan", false, Position.C));
        q6.ajouterReponse(new Reponse("Le Petit Nuage de Magellan", false, Position.D));
        quiz.ajouterQuestion(q6);
        System.out.println("Question ajoutee : " + q6);

        Question q7 = new Question("Qu'est-ce que la Croix du Sud ?");
        q7.ajouterReponse(new Reponse("Une constellation", true, Position.A));
        q7.ajouterReponse(new Reponse("Une planete", false, Position.B));
        q7.ajouterReponse(new Reponse("Une galaxie", false, Position.C));
        q7.ajouterReponse(new Reponse("Une etoile", false, Position.D));
        quiz.ajouterQuestion(q7);
        System.out.println("Question ajoutee : " + q7);

        System.out.println("Nombre total de questions dans le quiz : " + quiz.getQuestions().size());

        Joueur joueur1 = new Joueur("Avelot", "Yael");
        Joueur joueur2 = new Joueur("Guo", "Thierry");
        System.out.println("Joueur 1 : " + joueur1);
        System.out.println("Joueur 2 : " + joueur2);

        Partie partie1 = new Partie(joueur1, quiz, 4);
        Partie partie2 = new Partie(joueur2, quiz, 3);
        System.out.println(partie1);
        System.out.println(partie2);
    }
}
