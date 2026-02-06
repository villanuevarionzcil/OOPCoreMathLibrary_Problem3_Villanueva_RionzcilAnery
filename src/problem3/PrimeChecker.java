package problem3;

public class PrimeChecker extends NumberAnalyzer {
    public PrimeChecker(int number) {
        super(number);
    }
    
    @Override
    public String analyze() {
        int n = getNumber();  // Uses getter
        if (n < 2) return "Not Prime";
        
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return "Not Prime";
        }
        return "Prime";
    }
}
