class SmartDevice {
    protected String name;

    public SmartDevice(String name) {
        this.name = name;
    }

    public void activate() {
        System.out.println("Activating " + name);
    }
}

class SmartLight extends SmartDevice {
    public SmartLight(String name) {
        super(name);
    }

    public void changeColor(String color) {
        System.out.println(name + " changed color to " + color);
    }
}

class SmartSpeaker extends SmartDevice {
    public SmartSpeaker(String name) {
        super(name);
    }

    public void playMusic(String song) {
        System.out.println(name + " is playing: " + song);
    }
}

public class SmartHome {
    public static void main(String[] args) {
        SmartDevice d1 = new SmartLight("Living Room Light");
        SmartDevice d2 = new SmartSpeaker("Kitchen Speaker");

        d1.activate();
        d2.activate();

        if (d1 instanceof SmartLight) {
            SmartLight light = (SmartLight) d1;
            light.changeColor("Blue");
        }

        if (d2 instanceof SmartSpeaker) {
            SmartSpeaker speaker = (SmartSpeaker) d2;
            speaker.playMusic("Jazz Classics");
        }
    }
}
