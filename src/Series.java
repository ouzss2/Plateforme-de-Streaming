public class Series extends Content implements Playable, Rateable {

    private int episodes;

    public Series(String title, int duration, Genre genre, int episodes) {
        super(title, duration, genre);
        this.episodes = episodes;
    }

    public void play() {
        System.out.println("Playing series: " + title);
    }

    public void rate(int score) {
        System.out.println("Series rated: " + score + "/5");
    }

    public void displayDetails() {
        displayInfo();
        System.out.println("Episodes: " + episodes);
    }
}