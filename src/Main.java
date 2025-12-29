import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Film film1 = new Film("Avatar 3", "Sci-fi", 190, 2025, 2400);
        Film film2 = new Film("The Batman: Part II", "Action", 175, 2025, 2400);
        Film film3 = new Film("M3GAN 2.0", "Horror", 118, 2025, 2400);
        Film film4 = new PremiumFilm("Frozen 3", "Fantasy", 130, 2025, 2400);

        Viewer v1 = new Viewer("Jenny", 18, true);
        Viewer v2 = new Viewer("Alan", 19, false);
        Viewer v3 = new StudentViewer("Aloni", 18, "ST1023");

        Cinema cinema = new Cinema("Kinopark");

        cinema.addFilm(film1);
        cinema.addFilm(film2);
        cinema.addFilm(film3);
        cinema.addFilm(film4);

        cinema.addViewer(v1);
        cinema.addViewer(v2);
        cinema.addViewer(v3);

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 7) {
            System.out.println("\n===== CINEMA MENU =====");
            System.out.println("1) Display all films");
            System.out.println("2) Search film by title");
            System.out.println("3) Filter films by genre");
            System.out.println("4) Sort films by duration");
            System.out.println("5) Add film");
            System.out.println("6) Remove film");
            System.out.println("7) Exit");
            System.out.print("Your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                cinema.printCinema();
            }

            if (choice == 2) {
                System.out.print("Enter film title: ");
                String title = sc.nextLine();
                Film found = cinema.findFilmByTitle(title);

                if (found == null) {
                    System.out.println("Not found.");
                } else {
                    System.out.println(found);
                }
            }

            if (choice == 3) {
                System.out.print("Enter genre: ");
                String genre = sc.nextLine();

                for (Film f : cinema.filterByGenre(genre)) {
                    System.out.println(f);
                }
            }

            if (choice == 4) {
                cinema.sortByDuration();
                System.out.println("Films sorted by duration:");
                cinema.printCinema();
            }

            if (choice == 5) {
                System.out.print("Title: ");
                String title = sc.nextLine();

                System.out.print("Genre: ");
                String genre = sc.nextLine();

                System.out.print("Duration: ");
                int duration = sc.nextInt();

                System.out.print("Year: ");
                int year = sc.nextInt();

                System.out.print("Price: ");
                double price = sc.nextDouble();
                sc.nextLine();

                Film newFilm = new Film(title, genre, duration, year, price);
                cinema.addFilm(newFilm);

                System.out.println("Film added.");
            }

            if (choice == 6) {
                System.out.println("Current films:");
                cinema.printFilmsWithIndexes();

                System.out.print("Enter index to remove: ");
                int index = sc.nextInt();

                cinema.removeFilm(index);
            }
        }
    }
}
