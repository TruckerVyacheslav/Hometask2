package Strategy;

public class Calculator {
    public Calculator(OperationStrategy operation) {
        this.operation = operation;
    }

    private final OperationStrategy operation;

    public float calculate(float a, float b) {
        return operation.calculate(a, b);
    }
}
