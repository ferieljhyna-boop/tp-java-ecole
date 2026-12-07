package ecole;

public class Main {

	public static void main(String[] args) {

		        Etudiant e1 = new Etudiant("Ben Ali", "Ahmed", "ahmed@isgb.tn", "E001");
		        e1.ajouterNote(14);
		        e1.ajouterNote(16);
		        e1.ajouterNote(12);

		        Etudiant e2 = new Etudiant("Trabelsi", "Sara", "sara@isgb.tn", "E002");
		        e2.ajouterNote(18);
		        e2.ajouterNote(15);

		        Enseignant p1 = new Enseignant("Neji", "Wafa", "wafa@isgb.tn", "Java", 120);
		        Enseignant p2 = new Enseignant("Gharbi", "Karim", "karim@isgb.tn", "Bases de données", 90);

		        personne[] personnes = { e1, e2, p1, p2 };

		        for (personne p : personnes) {
		            p.afficherInfos();
		            System.out.println("------------------------");
		        }
		    }
		}
