public class Movie {
    private String Name;
    private double[] features;

    public Movie(String name, double[] features) {
        Name = name;
        this.features = features;
    }

    public String getName() {
        return Name;
    }

    public double[] getFeatures() {
        return features;
    }

    @Override
    public String toString() {
        return "Movie: " + Name;
    }
}
