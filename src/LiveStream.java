public class LiveStream extends Content implements Playable {

    private String streamer;

    public LiveStream(String title, int duration, Genre genre, String streamer) {
        super(title, duration, genre);
        this.streamer = streamer;
    }

    public void play() {
        System.out.println("Streaming live by: " + streamer);
    }

    public void displayDetails() {
        displayInfo();
        System.out.println("Streamer: " + streamer);
    }
}