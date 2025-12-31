// Boolean Toggle
// Write a function that takes a `boolean` and returns its negation.

public class Main {
    public static boolean negate(boolean bool){
        if(bool == true){
            return false;
        } else {
            return true ;
        }
    }
    public static void main(String[] args){
        System.out.println(negate(false));
    }
}
