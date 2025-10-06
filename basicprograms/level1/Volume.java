class Volume {
    public static void main(String[] args) {
      
        double radiusKm = 6378.0;

        double kmToMiles = 0.621371;

        double volumeKm3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusKm, 3);
        double radiusMiles = radiusKm * kmToMiles;

      
        double volumeMiles3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusMiles, 3);

        System.out.println("The volume of the Earth is " + volumeKm3 + " km³.");
        System.out.println("The volume of the Earth is " + volumeMiles3 + " mi³.");
    }
}