// Note: Do not change the class name, method name, or method parameters.
// Do not write the main method as your code will be tested internally.
// Complete the method body.

class QuizEngine {

    public String processScore(String numStr, String divisorStr) {
        // Use StringBuilder, int num = 0
        // First try-catch: parse numStr; on format error append "NumberFormatException caught.\n"
        // Second try-catch: parse divisorStr, divide num; on arithmetic error append "ArithmeticException caught."
        //   on success append "Arithmetic ok: " + result
        //   in always-runs block append "\nSession ended."
        // Write your code here
        StringBuilder sb=new StringBuilder();
        int num=0;
        try{
        num=Integer.parseInt(numStr);
        }
        catch(NumberFormatException e){
            sb.append("NumberFormatException caught.\n");
    }
    try{
        int divisor=Integer.parseInt(divisorStr);
        int result=num/divisor;
        sb.append("Arithmetic ok: "+result);
    }
    catch(ArithmeticException e){
    sb.append("ArithmeticException caught.");
        
    }
    finally{
        sb.append("\nSession ended.");
    }
    return sb.toString();
}
}
