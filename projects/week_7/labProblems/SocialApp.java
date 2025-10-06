class Post {
    String author, content;
    Post(String a, String c) { author = a; content = c; }
    void display() { System.out.println(author + ": " + content); }
}
class Instagram extends Post {
    Instagram(String a, String c) { super(a, c); }
    void display() { System.out.println(author + " (Insta): " + content + " #fun [Likes:100]"); }
}
class Twitter extends Post {
    Twitter(String a, String c) { super(a, c); }
    void display() { System.out.println(author + " (Tweet): " + content + " [140 chars][Retweets:50]"); }
}
class LinkedIn extends Post {
    LinkedIn(String a, String c) { super(a, c); }
    void display() { System.out.println(author + " (LinkedIn): " + content + " | 500+ connections"); }
}
public class SocialApp {
    public static void main(String[] args) {
        Post p1 = new Instagram("Alice", "Holiday Vibes");
        Post p2 = new Twitter("Bob", "Coding in Java");
        Post p3 = new LinkedIn("Charlie", "Professional Growth");
        p1.display(); p2.display(); p3.display();
    }
}
