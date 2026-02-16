import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecommendationEngineTest {
    private RecommendationEngine engine;

    @BeforeEach
    void setUp() {
        engine = new RecommendationEngine();
    }

    @Test
    void testIdenticalVectors() {
        double[] v1 = {1.0, 0.5, 3.0};
        double[] v2 = {1.0, 0.5, 3.0};
        double weights[] = {1.0, 1.0, 1.0};
        assertEquals(1.0, engine.CalculateSimilarity(v1, v2, weights), 0.01);
    }

    @Test
    void testOrthogonalVectors() {
        double[] v1 = {1.0, 0.0, 0.0};
        double[] v2 = {0.0, 1.0, 0.0};
        double[] weights = {1.0, 1.0, 1.0};

        double result = engine.CalculateSimilarity(v1, v2, weights);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    void testWeightedSimilarity() {
        double[] v1 = {1.0, 1.0};
        double[] v2 = {1.0, 0.0};
        double[] w = {0.5, 0.5};
        assertEquals(0.7071, engine.CalculateSimilarity(v1, v2, w), 0.01);
    }

    @Test
    void testLengthMismatch() {
        double[] v1 = {1.0, 0.5};
        double[] v2 = {1.0, 2.0, 3.0};
        double[] weights = {1.0, 1.0};
        assertThrows(IllegalArgumentException.class, () -> {
            engine.CalculateSimilarity(v1, v2, weights);
        });
    }


}