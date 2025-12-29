import java.util.ArrayList;

public class Cinema {
    private String name;
    private ArrayList<Film> films;
    private ArrayList<Viewer> viewers;

    public Cinema(String name) {
        this.name = name;
        this.films = new ArrayList<>();
        this.viewers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void addFilm(Film film) {
        films.add(film);
    }

    public void removeFilm(int index) {
        if (index >= 0 && index < films.size()) {
            films.remove(index);
        } else {
            System.out.println("Invalid index.");
        }
    }

    public void addViewer(Viewer viewer) {
        viewers.add(viewer);
    }

    public ArrayList<Film> getFilms() {
        return films;
    }

    public ArrayList<Viewer> getViewers() {
        return viewers;
    }

    public Film findFilmByTitle(String title) {
        for (Film f : films) {
            if (f.getTitle().equalsIgnoreCase(title)) {
                return f;
            }
        }
        return null;
    }

    public ArrayList<Film> filterByGenre(String genre) {
        ArrayList<Film> result = new ArrayList<>();

        for (Film f : films) {
            if (f.getGenre().equalsIgnoreCase(genre)) {
                result.add(f);
            }
        }

        return result;
    }

    public void sortByDuration() {
        for (int i = 0; i < films.size() - 1; i++) {
            for (int j = i + 1; j < films.size(); j++) {
                if (films.get(i).getDuration() > films.get(j).getDuration()) {
                    Film temp = films.get(i);
                    films.set(i, films.get(j));
                    films.set(j, temp);
                }
            }
        }
    }

    public void printFilmsWithIndexes() {
        for (int i = 0; i < films.size(); i++) {
            System.out.println(i + ") " + films.get(i));
        }
    }

    public void printCinema() {
        System.out.println("Cinema: " + name);
        System.out.println("Now showing:");
        for (Film f : films) {
            f.printFilm();
        }
    }
}
