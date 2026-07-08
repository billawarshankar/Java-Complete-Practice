import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

public class hello
{
    public static void main (
            String[] args)
    {
        System.out.println("hello Java");
        System.out.println();// short cut of System.out.println() we write in sout +tap//
        //data types in that have 1)primitive and 2) no primitive  //
        // primitive used store simple value//
        //byte -1 [-128 to 127]
        //short -2
        //int -4
        //long -8
        //float -3.12
        //char - a,d
        //boolean -true or false
       // byte age = 30;
     //   int phone = 23;
      //  float pi= 3.23F;
      //  char letter = '@';
      //  boolean result = pass;
        //non primitive used store  value//
        // have operations performed on them, often using functions or methods.
       // String name ="shankar";
      //  System.out.println(name.length());
       // <--------------------------------------------------------------->
        // string
        //Strings are immutable, meaning once created, they cannot be changed.
        //Any modification (like replace, substring, concat) creates a new String, not changing the original one.
        //in that concatenate
      //  String name1 ="shankar";
      //  String name2 ="sudheer";
        //String name3 = name1 + " and "+name2;
      //  System.out.println(name3);
      //  System.out.println(name1.charAt(1));//charAT
        //replace
      //  String name ="shankar";
        //String name4 =  name.replace('a','b');
     //   System.out.println(name4);
      // String hero = "superman";
      // System.out.println(hero.substring(0,8));
        // <-------------------------------------------------------------------------------->

      //Arrays
     // int age = 21;
     // int maths = 89;
     // int phy = 56;
     // int chem = 99;
     // int eng = 100 ;

      int[] marks = new int[3];
      marks[0]= 89;
      marks[1]= 56;
      marks[2]= 99;
        System.out.println(marks[2]);
        System.out.println(marks.length);// find length in array
        System.out.println(marks[0]);
      Arrays.sort(marks);
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        int[] mark ={98,97,92};

        int[][] result={{95,96,92},{98,92,91}}; // it like checking the row and coloums
        System.out.println(result[1][1]);
        //casting = is overflow
        //implicit casting
         double price = 100;
         double main = price +12;// in this example a glass of water is adding in another bucket  is okkk
        System.out.println(main);
        //This happens when you put a small value into a large box.
        // explicit casting

        int p = 100;
        int pf = p+(int)12.3;// we want add int before the number it become int value
        System.out.println(pf);//in this example a bucket of water is adding glass is overflow in java we do like this
//This happens when you try to force a large value into a small box. Because you might lose data
// (like chopping off the decimals of a number), Java makes you explicitly confirm:
// "Yes, I know what I'm doing." You do this by putting the target type in parentheses (type).
//
//Example: Converting a double to an int.
       // <---------------------------------------------------------------------------------------------------------------------->


        // constant the value will constant not changed
        //<-------------------------------------------------------->

        //operator in that we have
        //Arithmetic operator
        //assignment operator
        // logical operator
        //comparison operator
       // <----------------------------------->
        //maths class
        System.out.println(Math.max(4,7));// same like min
        System.out.println((int)(Math.random()*100));// pick the randomly in number
        //<----------------------------------------------------------------------------->

        //how to take input
       // Scanner sc = new Scanner(System.in);
      //  System.out.println("input your age :");
       // int age = sc.nextInt();
        //System.out.println(age);
      //  System.out.println("input your name:");
      //  String name  = sc.nextLine();//without use the Line the output will print just name only print
       // System.out.println(name);

        //<------------------------------------------------------------------------------------------------------------->
        //comparison operator
        //a ==b equal to
        // a!=b
        //a>b,a<b,a<=b,a>=b

        //condition statement switch

       // int day =2;

        //switch(day) {
          //  case 1:
        //    System.out.println("monday");
       //     break;
       //     case 2:
        //        System.out.println("tuesday");
        //        break;
        //    default:
        //        System.out.println("wed - sat");
       // }
     //  for(int i = 1 ;i<=10;i=i+1){
         //  System.out.println("good boy");
      // }
       // <--------------------------------------------------->
        //break continue

      int i = 1;
      while (true){
          if (i == 3){
              i=i+1;
              continue;
          }
              System.out.println(i);
              i=i+1;
              if(i > 5){
                  break;
              }
          }

         }
    }
//<**********************************************************************************************>
              //exception handling in that try - catch






