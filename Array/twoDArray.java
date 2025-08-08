public class twoDArray {
    public static void main(String[] args) {
        //2D array = An array where each element is an array
        //           Useful for storing a matrix of date
        
        // String[] fruits = {"apple","orange","banana","coconut"};
        // String[] vegetables = {"potato","onion","carrot"};
        // String[] meats = {"chicken","beef","fish"};
        // String[][] groceries = {fruits,vegetables,meats};

        // String[][] groceries = {{"apple","orange","banana","coconut"},
        //                         {"potato","onion","carrot"},
        //                         {"chicken","beef","fish"}};

        // groceries[0][0] = "pineapple";
        // for(String[] foods : groceries){
        //     for(String food : foods){
        //         System.out.print(food+" ");
        //     }
        //     System.out.println();
        // }
        char[][] telephone = {{'1','2','3'},
                              {'4','5','6'},
                              {'7','8','9'},
                              {'*','0','#'}};
        for(char[] row : telephone){
            for(char number : row){
                System.out.print(number+" ");
            }
            System.out.println();
        }
    }
}
