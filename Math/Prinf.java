public class Prinf {
    public static void main(String[] args){
        // printf specifier
        // %[flags][width][.presicion][specifier]

        // before format specifier
        // + shows a positive number
        // , comma grouping sparator
        // ( = negative numbers are enclosed in ()
        // space = display a minus if negative  space if positive
        // 0 zero padding
        // number right justified padding
        // - shows left justified padding
        // similar to c
        
        String name = "Spongebob";
        char letter = 'S';
        int age = 30;
        double height = 60.5;
        boolean isEmp = true;
        System.out.printf("Hello %s.\nYour name starts with %c.\nYou are %d Years old.\nYou are %.1f inches tall\n",name,letter,age,height);
        System.out.printf("Employed: %b.\n", isEmp);
    }
}
