public class BreakContinue{
    public static void main(String[] args){
        // break = break out of a loop
        // continue = skip current iteration of a loop(skip) skips part after continue
        // for(int i=0;i<10;i++){
        //     if(i==5){
        //         break;
        //     }
        //     System.out.println(i + " ");
        // }
        for(int i=0;i<10;i++){
            if(i==5){
                continue;
            }
            System.out.println(i + " ");
        }
    }
}