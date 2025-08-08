public class Friend {
    String name;
    static int numOfFriends;// when we use static it becomes the variable for whole class
    Friend(String name){
        this.name=name;
        numOfFriends++;
    }
    static void showFriends(){
        System.out.println("You have " + numOfFriends+ " total friends");
    }
}
