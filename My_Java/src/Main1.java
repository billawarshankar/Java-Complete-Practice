import java.util.Scanner;

public static void main(String[] array) {
    System.out.println("hello");
    // *****************collection framework ***************
   // Instead of writing your own code to store and search objects, Collection Framework does it for you.
    //string in java
    ///string is class used store the character example i am a good boy
    //not only text also number
   // String s1 = "shankar";
   // String person ="sudheer";
 //   System.out.println(s1+person); //concatenation
//<**********************************  Arrays   ****************************************>
//int[] marks = new int[3];
 //   marks[0] = 93;
  //  marks[1] = 89;
 //   marks[2] = 98;
 //   System.out.println(marks[2]);

    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    int number[] = new int [size];

    //input
    for(int i=0;i<size;i++){
        number[i] = sc.nextInt();
    }
    int x = sc.nextInt();

//output
// for(int i=0;i<size;i++){ //this line complete print the size of array if we enter 3 then array is 3 defaults remaining 0
    for(int i=0;i<number.length; i++){
   if(number[i] == x){
       System.out.println("x is found index :"+i);
   }
 }



}