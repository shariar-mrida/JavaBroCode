public class VariableScope{
    //local variables gets piyoritize
    static int x=3;
    public static void main(String[] args){
        int x=1;
        System.out.println(x);
        doSomeThing();
    }
    static void doSomeThing(){
        int x=2;
        System.out.println(x);
    }
}