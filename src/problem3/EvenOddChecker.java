package problem3;

public class EvenOddChecker extends NumberAnalyzer {
    public EvenOddChecker(int number) {
        super(number);
    }
    
    @Override
    public String analyze() {
        return (getNumber() % 2 == 0) ? "Even" : "Odd";
    }
}
