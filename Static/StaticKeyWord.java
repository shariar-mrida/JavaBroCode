public class StaticKeyWord{
    public static void main(String[] args) {
        //static = Makes a variable or method belong to the class
        //         rather than to any specific object
        //         Commonly used for utility method or shared resources.
        Friend friend1 = new Friend("Spongebob");
        Friend friend2 = new Friend("Patrick");
        Friend friend3 = new Friend("Squidward");

        // System.out.println(friend1.numOfFriends);//3 cause it's a static
        // System.out.println(friend2.numOfFriends);//3 every time we created one object it increased
        // System.out.println(friend3.numOfFriends);//3
        // System.out.println(Friend.numOfFriends);//static should be access by class name it also can be accessed by object name
        Friend.showFriends();
    }
}