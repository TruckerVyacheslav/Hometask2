package Strategy;

public class Division extends OperationStrategy{
    @Override
    public float calculate(float a, float b) {
        return a / b;
    }
}
