public abstract class Content {

    protected String title;
    protected int duration;
    protected Genre genre;

    public Content(String title, int duration, Genre genre) {
        this.title = title;
        this.duration = duration;
        this.genre = genre;
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Duration: " + duration);
        System.out.println("Genre: " + genre);
    }

    public abstract void displayDetails();
}