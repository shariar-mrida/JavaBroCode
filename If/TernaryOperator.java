public class TernaryOperator {
    public static void main(String[] args) {
        int score = 70;
        // variable = (condition)? ifTrue : ifFalse;
        String passOrFail = (score>=60)? "Passed" : "Failed";
        System.out.println(passOrFail);
    }
}
