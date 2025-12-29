public class Film {
    private String title;
    private String genre;
    private int duration;
    private int year;
    private double price;

    public Film(String title, String genre, int duration, int year, double price) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.year = year;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public void printFilm() {
        System.out.println(title + " (" + year + "), " + genre + ", " + duration + " min, price: " + price);
    }

    @Override
    public String toString() {
        return title + " (" + year + "), " + genre + ", " + duration + " min, price: " + price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Film)) {
            return false;
        }

        Film other = (Film) obj;
        return title.equalsIgnoreCase(other.title) && year == other.year;
    }

    @Override
    public int hashCode() {
        return (title.toLowerCase() + year).hashCode();
    }
}
