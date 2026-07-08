public class array {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,4};
        int n = arr.length;
        int largest = arr[0];
        for(int i=0;i < n;i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        System.out.println(largest);
    }
    }
      // int a = 10;
  //     int b = 0;
       // int c = 0;
   //    try{
   //       c = a/b; // here this line code is coming error that we kept in try if error come catch it execute
 //      }
 //       catch (ArithmeticException e){//here that type only catch if we enter string the ArithmeticException not handle so handling are having types
    //       System.out.println("it not defined ");
  //      }
   //     finally{
  //         System.out.println("exception is there are not i will execute");
  //     }
  //     System.out.println("by dividing 🫢zero is not possible it undefined");
  //  }
