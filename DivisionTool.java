// Note: Do not change the class name, method name, or method parameters.
// Do not write the main method as your code will be tested internally.
// Complete the method body.

class DivisionTool {

    public String divide(int a, int b) {
        // Wrap the division in a guarded block
        // If a runtime arithmetic error occurs, catch it and return "Caught: " + e.getMessage()
        // Otherwise return "Result: " + result
        // Write your code here
        try{
           int c= a/b;
            return "Result: "+c;
        }
        catch(Exception e){
            return "Caught: " + e.getMessage();
        }
    }

}
