import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RecommendationEngine engine = new RecommendationEngine();
        engine.loadData("movies.csv");
        Scanner scanner = new Scanner(System.in);
        boolean run = true;
        while (run) {
            System.out.println("1. Match by Movie\n" +
                    "2. Match by Preferences\n" +
                    "3. Exit");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Select a movie by index (1-"
                            + engine.getMovies().size() + ")");
                    for (int i = 0; i < engine.getMovies().size(); i++) {
                        System.out.println((i + 1) + ". " + engine.getMovies().get(i).getName());
                    }
                    int movieID;
                    boolean Valid = true;
                    do {
                        System.out.println("Enter Index: ");
                         movieID = scanner.nextInt() - 1;
                         if(movieID<0||movieID>engine.getMovies().size()){
                             Valid = false;
                             System.out.println("invalid input, try again");
                         }
                         else{
                             Valid = true;
                         }
                    }while (!Valid);
                    if (movieID >= 0 && movieID < engine.getMovies().size()) {
                        Movie selected = engine.getMovies().get(movieID);
                        List<Movie> Recommendations = engine.GetRecommendations(selected.getFeatures(),
                                4);
                        System.out.println("Since you liked " +
                                selected.getName() + ", you might like:");
                        for (Movie m : Recommendations) {
                            if (!m.getName().equals(selected.getName())) {
                                System.out.println("- " + m.getName());
                            }
                        }

                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;

                case 2:
                    double[] UserPref = new double[engine.getFeatureNames().length];

                    System.out.println("Please rate your " +
                            "prefences from 0 to 5 (0 - lowest,5 - highest) in the " +
                            "following:");

                    for (int i = 0; i < engine.getFeatureNames().length; i++) {
                        boolean valid;
                        int rating;
                        do {
                            valid = true;
                            System.out.print("Rate " + engine.getFeatureNames()[i] + ": ");
                            rating = scanner.nextInt();
                            if (rating < 0 || rating > 5) {
                                System.out.println("invalid input, try again");
                                valid = false;
                            }
                        } while (!valid);
                        UserPref[i] = rating / 5.0;
                    }
                    List<Movie> Recommendations = engine.GetRecommendations(UserPref,
                            3);
                    System.out.println("\n The top 3 recommended movies for you are: ");
                    for (Movie m : Recommendations) {
                        System.out.println("- " + m.getName());
                    }
                    break;

                case 3:
                    run = false;
                    System.out.println("Okay, Bye!");
                    break;
                default:
                    System.out.println("Invalid action, try again");
            }
        }
    }

}