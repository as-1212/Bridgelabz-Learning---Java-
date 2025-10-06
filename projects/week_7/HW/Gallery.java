class Artwork {
    void show() { 
        System.out.println("General artwork"); 
    }
}
class Painting extends Artwork {
    void show() { 
        System.out.println("Painting with brush techniques, framed"); 
    }
    void palette() { 
        System.out.println("Palette: Oil colors"); 
    }
}
class Sculpture extends Artwork {
    void show() { 
        System.out.println("Sculpture with marble composition"); 
    }
    void dimensions() { 
        System.out.println("Dimensions: 5ft tall"); 
    }
}
public class Gallery {
    public static void main(String[] args) {
        Artwork a = new Painting();
        a.show();
        if (a instanceof Painting) {
            Painting p = (Painting)a;
            p.palette();
        }
    }
}
