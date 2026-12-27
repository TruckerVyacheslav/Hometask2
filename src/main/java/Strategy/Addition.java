package Strategy;

public class Addition extends OperationStrategy {
    @Override
    public float calculate(float a, float b) {
        return a + b;
    }
}
