import java.util.Scanner;


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] number = new int[row][col];

        // Input
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                number[i][j] = sc.nextInt();
            }
        }
        int x = sc.nextInt();

        // Output
      //  for (int i = 0; i < row; i++) {
          //  for (int j = 0; j < col; j++) {
        //        System.out.print(number[i][j] + " ");
       //     }
      //      System.out.println(); // new line after each row
     //   }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                //compare with x
                if(number[i][j] == x){
                    System.out.println("x is found the location ("+i+","+j+")");
                }
            }
        }
    }

