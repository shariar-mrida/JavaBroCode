public class nestedIf {
    public static void main(String[] args){
        boolean isStudent=false,isSenior=true;
        double price=9.99;
        if(isStudent){
            if(isSenior){
                System.out.println("You get a student discount of 10% and additional senior discount of 20%.");
                price*=0.7;
            
            }
            else{
                System.out.println("You get a student discount of 10%.");
                price*=0.9;
            }
        }
        else{
            if(isSenior){
                System.out.println("You get a senior discount of 20%.");
                price*=0.8;
            }
            else{
                System.out.println("You won't get a discount.");
                price*=1;
            }
        }
        System.out.println("The price of the ticket is : "+ price);
    }
}
