class Content {
    void show() { System.out.println("General Content"); }
}
class Movie extends Content {
    void show() { System.out.println("Movie with rating 8.5, duration 120 mins"); }
    void subtitles() { System.out.println("Subtitles enabled"); }
}
class Series extends Content {
    void show() { System.out.println("TV Series with 5 seasons"); }
    void nextEpisode() { System.out.println("Next episode suggestion"); }
}
public class Streaming {
    public static void main(String[] args) {
        Content c = new Movie();
        c.show();
        if (c instanceof Movie) {
            Movie m = (Movie)c;
            m.subtitles();
        }
    }
}
