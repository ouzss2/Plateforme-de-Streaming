import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Platform platform = new Platform(10);

        System.out.print("Combien de contenus voulez-vous ajouter ? ");
        int n = sc.nextInt();
        sc.nextLine();

        int i = 0;

        while (i < n) {

            System.out.println("\nChoisir le type de contenu :");
            System.out.println("1. Movie");
            System.out.println("2. Series");
            System.out.println("3. LiveStream");

            int type = sc.nextInt();
            sc.nextLine();

            if (type < 1 || type > 3) {
                System.out.println("Choix invalide !");
                continue;
            }

            System.out.print("Titre : ");
            String title = sc.nextLine();

            System.out.print("Durée (minutes) : ");
            int duration = sc.nextInt();

            System.out.println("Choisir le genre :");
            System.out.println("1. ACTION");
            System.out.println("2. COMEDIE");
            System.out.println("3. DRAME");
            System.out.println("4. DOCUMENTAIRE");

            int g = sc.nextInt();
            sc.nextLine();

            if (g < 1 || g > 4) {
                System.out.println("Genre invalide !");
                continue;
            }

            Genre genre = Genre.values()[g - 1];

            if (type == 1) {

                System.out.print("Nom du réalisateur : ");
                String director = sc.nextLine();

                platform.addContent(new Movie(title, duration, genre, director));

            }

            else if (type == 2) {

                System.out.print("Nombre d'épisodes : ");
                int episodes = sc.nextInt();
                sc.nextLine();

                platform.addContent(new Series(title, duration, genre, episodes));

            }

            else if (type == 3) {

                System.out.print("Nom du streamer : ");
                String streamer = sc.nextLine();

                platform.addContent(new LiveStream(title, duration, genre, streamer));
            }

            i++;
        }

        System.out.println("\n=== Contenus disponibles ===");
        platform.showContents();

        System.out.println("\nLecture des contenus...");
        platform.playAll();

        System.out.print("\nChoisir l'index d'un contenu à noter : ");
        int index = sc.nextInt();

        System.out.print("Donner une note (1-5) : ");
        int score = sc.nextInt();

        platform.rateContent(index, score);

        sc.close();
    }
}