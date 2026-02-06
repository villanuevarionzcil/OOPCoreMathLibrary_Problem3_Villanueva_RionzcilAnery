package problem3;

public class Problem3 {
    public static void main(String[] args) {
        // Test all analyzers
        PrimeChecker prime17 = new PrimeChecker(17);
        System.out.println("17: " + prime17.analyze());
        
        Factorial fact5 = new Factorial(5);
        System.out.println("5: " + fact5.analyze());
        
        EvenOddChecker even4 = new EvenOddChecker(4);
        System.out.println("4: " + even4.analyze());
        
        // ENCAPSULATION TEST
        System.out.println("\n=== Encapsulation Test ===");
        System.out.println("Before setNumber: " + prime17.analyze());
        prime17.setNumber(15);  // Use setter
        System.out.println("After setNumber(15): " + prime17.analyze());
    }
}
