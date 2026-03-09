public class Platform {

    private Content[] contents;
    private int count;

    public Platform(int size) {
        contents = new Content[size];
        count = 0;
    }

    public void addContent(Content c) {
        if (count < contents.length) {
            contents[count++] = c;
        }
    }

    public void showContents() {
        for (int i = 0; i < count; i++) {
            contents[i].displayDetails();
            System.out.println("----------------");
        }
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            if (contents[i] instanceof Playable) {
                Playable p = (Playable) contents[i];
                p.play();
            }
        }
    }

    public void rateContent(int index, int score) {
        if (contents[index] instanceof Rateable) {
            Rateable r = (Rateable) contents[index];
            r.rate(score);
        } else {
            System.out.println("This content cannot be rated.");
        }
    }
}