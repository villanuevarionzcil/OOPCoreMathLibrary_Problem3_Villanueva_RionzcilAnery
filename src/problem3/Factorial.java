package problem3;

public class Factorial extends NumberAnalyzer {
    public Factorial(int number) {
        super(number);
    }
    
    @Override
    public String analyze() {
        long result = 1;
        for (int i = 1; i <= getNumber(); i++) {
            result *= i;
        }
        return "Factorial = " + result;
    }
}
