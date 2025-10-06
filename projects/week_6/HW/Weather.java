class Weather {
    Weather() {
        System.out.println("Weather created");
    }
    void forecast() {
        System.out.println("General weather forecast");
    }
}

class Storm extends Weather {
    Storm() {
        super();
        System.out.println("Storm created");
    }
    @Override
    void forecast() {
        System.out.println("Stormy weather ahead");
    }
}

class Thunderstorm extends Storm {
    Thunderstorm() {
        super();
        System.out.println("Thunderstorm created");
    }
    @Override
    void forecast() {
        System.out.println("Heavy thunderstorm expected");
    }
}

class Sunshine extends Weather {
    Sunshine() {
        super();
        System.out.println("Sunshine created");
    }
    @Override
    void forecast() {
        System.out.println("Bright sunny day");
    }
}

class WeatherTest {
    public static void main(String[] args) {
        Weather[] arr = {new Weather(), new Storm(), new Thunderstorm(), new Sunshine()};
        for (Weather w : arr) {
            w.forecast();
        }
    }
}
