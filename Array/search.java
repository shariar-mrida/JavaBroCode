

public class search {
    public static void main(String[] args){
        int[] num = {1,9,2,8,3,5,4};
        int target = 2;
        boolean isFound = false;
        for(int i=0;i<num.length;i++){
            if(target==num[i]){
                System.out.println("Number found at index : " + i);
                isFound=true;
                break;
            }
        }
        if(!isFound){
            System.out.println("Element couldn't be found.");
        }
    }
}
