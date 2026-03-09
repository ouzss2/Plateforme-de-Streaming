public class Movie extends Content implements Playable, Rateable {

    private String director;

    public Movie(String title, int duration, Genre genre, String director) {
        super(title, duration, genre);
        this.director = director;
    }

    public void play() {
        System.out.println("Playing movie: " + title);
    }

    public void rate(int score) {
        System.out.println("Movie rated: " + score + "/5");
    }

    public void displayDetails() {
        displayInfo();
        System.out.println("Director: " + director);
    }
}