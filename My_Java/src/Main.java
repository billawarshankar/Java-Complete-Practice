import java.util.Scanner;
public class Main {
   // public static void printjava(){
      //  System.out.println("Hello Java Welcome To My World");
   // }
   // public static void printname(String name){
    //    System.out.println(name);
   // }
   // public static void sum(int a, int b){
   //     int sum = a+b;
  //      System.out.println(sum);
  //  }
   public static void main(String[] args) {

     //  printjava();
     //   printjava();
       // printname("shankar");
      //  sum(2,6);


        //int[] marks = {21,23,34};
   //     try{
      //      System.out.println(marks[5]);
    //    }catch (Exception exception){
    //        System.out.println("5 is not there in the marks set ");
     //   }
    //    System.out.println("this is shankar ");
        //<------------------------------------------------------------------>
        // methods/function
        //function = that perform something
        // if yo want to repeat that

       //<********mini project*********>


       Scanner sc = new Scanner(System.in);
       int number = (int)(Math.random()*10);
       int user = 0;
       do{
           System.out.println("guess the number");
            user= sc.nextInt();

           if(user == number){
               System.out.println("you say correct");
               break;
           } else if (user> number) {
               System.out.println("your number is large");
               
           }
           else{
               System.out.println("your number is small");
           }
       }while (user >=0);
       System.out.println("my number is: ");
       System.out.println(number);

















    }
}