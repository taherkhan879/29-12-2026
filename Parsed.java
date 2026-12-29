// Note: Do not change the class name, method name, or method parameters.
// Do not write the main method as your code will be tested internally.
// Complete the method body.

class ParcelTracker {

    public String parseParcelId(String input) {
        // Use a StringBuilder
        // In the guarded block: parse input, append "Parsed: " + value on success
        // In the error block (format problem): append "Format error caught."
        // In the always-runs block: always append "\nDone."
        // Write your code here
        StringBuilder sb=new StringBuilder();
        try{
            int value=Integer.parseInt(input);
            sb.append("Parsed: " + value);
        }
        catch(Exception e){
            sb.append("Format error caught.");
        }
        finally{
            sb.append("\nDone.");
        }
        return sb.toString();
    }

}
