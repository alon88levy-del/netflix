import java.io.*;
import java.util.*;

public class RecommendationEngine {
    private List<Movie> movies = new ArrayList<>();
    private double[] weights;
    private String[] featureNames;

    public void loadData(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String firstLine = br.readLine();
            if (firstLine != null) {
                String[] allHeadders = firstLine.split(",");
                featureNames = Arrays.copyOfRange(allHeadders, 1, allHeadders.length);
            }

            String secondLine = br.readLine();
            if (secondLine != null) {
                String[] weightStrings = secondLine.split(",");
                weights = new double[weightStrings.length - 1];
                for (int i = 1; i < weightStrings.length; i++) {
                    weights[i - 1] = Double.parseDouble(weightStrings[i]);
                }
            }

            String Line;
            while ((Line = br.readLine()) != null) {
                String[] values = Line.split(",");
                String movieName = values[0];

                double[] MovieFeatures = new double[values.length - 1];
                for (int i = 1; i < values.length; i++) {
                    MovieFeatures[i - 1] = Double.parseDouble(values[i]);
                }
                movies.add(new Movie(movieName, MovieFeatures));
            }

        } catch (IOException e) {
            System.out.println("Error in reading the file: " + e.getMessage());
        }
    }

    public double CalculateSimilarity(double[] v1, double[] v2, double[] weights) {
        if (v1 == null || v2 == null || weights == null ||
                v1.length != v2.length || v1.length != weights.length || v1.length == 0) {
            throw new IllegalArgumentException("Arrays must be non-empty" +
                    " and of equal length.");
        }

        double dotProd = 0;
        double NormA = 0;
        double NormB = 0;

        for (int i = 0; i < v1.length; i++) {
            double w = weights[i];
            dotProd += v1[i] * v2[i] * w;
            NormA += Math.pow(v1[i], 2) * w;
            NormB += Math.pow(v2[i], 2) * w;
        }

        if (NormA == 0 || NormB == 0) return 0;

        return dotProd / (Math.sqrt(NormA) * Math.sqrt(NormB));
    }

    public List<Movie> GetRecommendations(double[] targetFeatures, int count) {
        List<Movie> Recommended = new ArrayList<>(this.movies);

        Recommended.sort((m1, m2) -> {
            double sim1 = CalculateSimilarity(m1.getFeatures(), targetFeatures, this.weights);
            double sim2 = CalculateSimilarity(m2.getFeatures(), targetFeatures, this.weights);
            return Double.compare(sim2, sim1);
        });
        return Recommended.subList(0, count );
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public String[] getFeatureNames() {
        return featureNames;
    }
}
