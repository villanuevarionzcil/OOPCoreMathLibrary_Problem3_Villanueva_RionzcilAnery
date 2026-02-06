package problem3;

public abstract class NumberAnalyzer {
    private int number;  // Private - encapsulation
    
    // Constructor
    public NumberAnalyzer(int number) {
        this.number = number;
    }
    
    // Getters and setters - controlled access
    public int getNumber() { 
        return number; 
    }
    
    public void setNumber(int number) { 
        this.number = number; 
    }
    
    // Abstract method - common interface
    public abstract String analyze();
}
