package Strategy;

public class Multiplication extends OperationStrategy{
    @Override
    public float calculate(float a, float b) {
        return a * b;
    }
}
