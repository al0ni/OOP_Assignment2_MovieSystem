public class PremiumFilm extends Film {

    public PremiumFilm(String title, String genre, int duration, int year, double price) {
        super(title, genre, duration, year, price + 800);
    }

    @Override
    public String toString() {
        return getTitle() + " (" + getYear() + "), " + getGenre() + ", " + getDuration() + " min, price: " + getPrice() + " (premium)";
    }
}
