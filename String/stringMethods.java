public class stringMethods{
    public static void main(String[] args){
        String name = "Bro Code";
        int length = name.length();
        char letter = name.charAt(0);
        int index = name.indexOf(" ");
        int lastIndex = name.lastIndexOf("o");
        name = name.toUpperCase();
        name = name.toLowerCase();
        name = name.trim();// remove space
        name = name.replace("o","a");
        System.out.println(name.isEmpty());
        if(name.isEmpty()){
            System.out.println("Your name is empty");
        }
        else{
            System.out.println("Hello " + name );
        }

        if(name.contains(" ")){
            System.out.println("Your name contains a space.");
        }
        else{
            System.out.println("your name doesn't contains a space.");
        }
        if(name.equals("password")){//equalsIgnoreCase("password")){//ignores case sensitivity
            System.out.println("Your name can't be password.");
        }
        else{
            System.out.println("Hello "+ name);
        }

    }
}