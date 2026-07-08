package oops;
 //<--------------------------Method --------------------------->
//A method is a block of code that performs a specific task and runs only when it is called.
// class computer{//define
//    public void playMusic(){
//        System.out.println("playing music");
//    }
//    public String getMeApen(int cost){
//        if(cost>=10)
//          return "pen";
//        else{
//            return "Nothing";
//        }
//    }
//}
//
//public class Demo {
//    //ctrl+i
//    public void main(String[] args) {
//        computer com = new computer();
//        com.playMusic();
//        String str= com.getMeApen(10);
//        System.out.println(str);
//    }
//}
//<----------------------Method overloading   --------------------------------------->
//Method overloading means having multiple methods with the same name but different parameters in the same class.
//class Calculator{
//     public int add(int n1,int n2,int n3){
//         return n1+n2+n3;
//     }
//    public int add1(int n1,int n2){
//        return n1+n2;
//    }
//    public double add(double n1,int n2){
//        return n1+n2;
//    }
//}
//public class Demo{
//    public static void main(String[] args){
//           Calculator obj =new Calculator();
//           int number=obj.add(2,4,8);
//        System.out.println(number);
//    }
//}
//<------------------------------------Stack and Heap ------------------------------------------------------------>
//Stack is the memory where method calls and local variables are stored.
//Heap is the memory where objects and instance variables are stored.
//class Calculator{
//    int num =6;
//    public int add(int n1,int n2){
//        System.out.println(num);
//        return n1+n2;
//    }
//}
//public class Demo{
//    public static void main(String[] arg){
//        int data= 10;//here the stack in that 10 is there but r1 having add method it's create a stack name
//        // add in that n1 =number,n2=number add that r1 store in stack
//        Calculator obj=new Calculator();//this is go in heap num5,add the memory store in stack their in link stack and heap
//        int number=obj.add(2,4);
//        System.out.println(number);
//    }
//}

//<----------------------------------------------Array-------------------------------------------------------------->
//An array is a collection of elements of the same data type stored in contiguous (continuous) memory locations.
//
//int a = 10;
//int b = 20;
//int c = 30;
//int d = 40;
//int e = 50;
//Instead of creating many variables, we use one array.
//int[] arr = {10, 20, 30, 40, 50};
//public class Demo{
//    public static void main(String[] args){
//       //int nums[] ={2,3,4,5};
//        int nums[]=new int[4];
//         nums[0]=1;
//         nums[1]=2;
//         nums[2]=3;
//for(int i=0; i<=3;i++){
//    System.out.println(nums[i]);
//}
//        nums[1]=7;//update the value
//       System.out.println(nums[1]);
//    }
//}
//public class Demo{
//    public static void main(String[] args){
//        int num[][]=new int[3][4];//three rows and 4 col
//        for(int i=0;i<3;i++){//this for loop in outer the side if we want go to inside loop we want another loop inside for loop
//          for(int j=0;j<4;j++){
//              System.out.print(num[i][j]+" ");// to make in box format println is next line the output will if remove that make it print
//          }
//            System.out.println();
//        }
//    }
//}
//<----------------------------------jagged array ----------------------------------------------------------->
//A jagged array is a 2D array in which each row can have a different number of columns.
//example-->1  2
           //3  4  5
          // 6
           //7  8  9  10
//public class Demo{
//    public static void main(String[] args){
//        int num[][]=new int[3][];//jagged array
//        num[0]=new int[]{1,3,4};//in square bracket it will give zero of number how much give that time print zero outside give it will print direct print
//        num[1]=new int[2];
//        num[2]=new int[4];
//        for(int i=0;i<num.length;i++){
//          for(int j=0;j<num[i].length;j++){
//              System.out.print(num[i][j]+" ");
//          }
//            System.out.println();
//        }
//    }
//}
//### Drawbacks of Array (Bullet Points)
//
//* Fixed size (cannot change after creation).
//* Stores only the same data type.
//* Insertion is slow (requires shifting elements).
//* Deletion is slow (requires shifting elements).
//* Memory may be wasted if the array is not fully used.
//* Cannot grow or shrink dynamically.
//* Searching is slow in an unsorted array (linear search takes O(n)).
//<----------------------------------------------String------------------------------------------------->
//A String is a sequence of characters used to store text in Java.
//public class Demo{
//    public static void main(String[] args){
        //String name=new String("shankar");
       // System.out.println("hello " +name);
       // System.out.println(name.charAt(3));//in java String is class.Because it provides many built in methods to store and manipulate text
      //  System.out.println(name.concat(" hero"));
//mutable string  -----> change
        //immutable string -> unchange string are unchange
//<---------------------------------StringBuffer and StringBuilder------------------------------------------------>
//StringBuffer and StringBuilder are Java classes used to store and modify strings.
//public class Demo{
//    public static void main(String[] args){
//        StringBuffer sb =new StringBuffer("shankar");
//        System.out.println(sb.capacity());
//
//    }
//}
//<-----------------------------Static------------------------------------------------------------------->
//class Mobile{
//    String brand;
//    int price;
//   static String name;//if use the static keyword it apply to all
//    public void show(){
//        System.out.println(brand+":"+price+":"+name);
//    }
//}
//public class Demo{
//    public static void main(String[] args){
//        Mobile obj = new Mobile();
//        obj.brand="Apple";
//        obj.price=1200;
//        obj.name="smartphone";
//
//        Mobile obj2=new Mobile();
//        obj2.brand="iq";
//        obj2.price=12003;
//        obj2.name="smartphone";
//
//        obj.name="phone";
//        System.out.println(obj.brand);
//        obj.show();
//        obj2.show();
//    }
//}
//<-------------------------------------- Encapsulation--------------------------------------->
//Encapsulation is the process of hiding data and providing controlled access to it using a class.
//class Human{
//    private int age;//this age variable is only access in that class only not outside of class
//    String name;
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//}
//public class Demo {
//    public static void main(String[] args){
//      Human obj=new Human();
//    obj.setAge(20);
//    obj.name="shankar";
//        System.out.println(obj.getAge());
//    }
//}
//<-------------------------------------Getters and Setters---------------------------->
//A getter is a method used to read or get the value of a private variable.
//A setter is a method used to update or set the value of a private variable.
//in place get and set we can write anything but professional way we write get and set it look good manner
//<--------------------------------------this keyword -------------------------------------------->
//class Human{
//    private String name;
//    private int age;
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;// this is a keyword it current obj calling the method
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {// inside the bracket age is local variable outside is instance  variable
//        this.age = age;
//    }
//}
//public class Demo{
//    public static void main(String[] args){
//      Human obj=new Human();
//      obj.setAge(21);
//      obj.setName("shankar");
//        System.out.println(obj.getAge()+":"+obj.getName());
//    }
//}
//<-------------------------------------Constructor---------------------------------------->
//class Human{
//    private String name;
//    private int age;
//   public Human(){
//       System.out.println("in constructor");//it not calling but it will run the code if two object is created then the constructor will also run two time
//   }
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;// this is a keyword it current obj calling the method
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {// inside the bracket age is local variable outside is instance  variable
//        this.age = age;
//    }
//}
//public class Demo {
//    public static void main(String[] args) {
//        Human obj = new Human();
//        obj.setAge(21);
//        obj.setName("shankar");
//        System.out.println(obj.getAge() + ":" + obj.getName());
//    }
//}
//<----------------------------------Naming convention---------------------------------------------->
//camel casing
//snake casing _
//class should be capital letter
//variable and method -small letter
//constants --PIE,BRAND
//easy to understand the code good way in coding manner
//if two word showMyMarks()
//<-------------------------------Anonymous Object------------------------------------------------->
//An anonymous object is an object that has no reference variable (no name). It is created and used only once.
//class A{//"It creates an object without creating a reference variable."
//    public A(){
//        System.out.println("hi shankar");
//    }
//    public void show(){
//        System.out.println("hi man how are you!
//        ");
//    }
//}
//public class Demo{
//    public static  void main(String[] args){
//        new A().show();//Anonymous Object
//    }
//}
//<----------------------Need of Inheritance--------------------------------------------->
//Inheritance is used to reuse the properties and methods of an existing class in a new class. This reduces code duplication and makes the code easier to maintain.

//import org.w3c.dom.ls.LSOutput;

//THIS is multilevel inheritance
//class A{
//in java their is not possible  ambiguity problem will come the child confuse which one i choose
//}
//class B{
//
//}
//class C{
//
//}
//public class Demo{
//    public static void main(String[] arg){
//       // Cal obj=new Cal();
//        VeryAdvCal obj2=new VeryAdvCal();
//        int number =obj2.add(2,5);
//        int number1=obj2.sub(3,1);
//        int number2=obj2.multi(2,4);
//        int number3=obj2.div(7,4);
//        double number4 = obj2.power(2,3);
//        System.out.println(number+" "+number1+" "+number2+" "+number3+" "+number4);
//
//    }
//}
//<-------------------------------------This and Super--------------------------------------->
//class A{
//     public A(){
//         super();//this super is visible but it their
//         System.out.println("in A");
//     }
//     public A(int n){
//         super();
//         System.out.println("in A int");
//     }
//}
//class B extends A{
//     public B(){
//         super();//in every constructor are having a super class it call to super call so,here the super call is A that why class A is printed first
//         System.out.println("in B");
//     }
//     public B(int n){
//         super(n);//this also in place of super//remove all super you get different output
//         System.out.println("in B int");
//     }
//}
//public class Demo {
//    public static void main(String[] args){
//        B obj =new B(2);//remove the int number first
//    }
//}
//<----------------------------Method Overriding----------------------------------------------------->
//Method overriding means the child class provides its own implementation of a method that already exists in the parent class.
//class A{//When a child class overrides a method, Java gives priority to the child class's method.
//    public int add(int n1,int n2){
//        return n1+n2;
//    }
//}
//class B extends A{
//    public int add(int n1,int n2){
//           return n1+n2+1;
//   }
//}
//public class Demo{
//    public static void main(String[] args) {
//        B obj = new B();
//        int number = obj.add(2,4);
//        System.out.println(number);
//    }
//}
//<------------------------------ Packages--------------------------------------------------------->
//A package in Java is a collection of related classes and interfaces used to organize code, avoid name conflicts, and provide access protection.
//Project
//│
//└── oops
//    │── Demo.java
//    │── Cal.java
//<-------------------------------Access Modifier----------------------------------------------------------->
//Access modifiers are keywords in Java that control the visibility and accessibility of classes, methods, variables, and constructors.
//public members can be accessed from anywhere in the program.
//private members can be accessed only within the same class.
//protected members can be accessed within the same package and by subclasses in other packages.
//If no access modifier is specified, it is called the default access modifier. Members are accessible only within the same package.
//<------------------------------- Polymorphism------------------------------------------------>
//Polymorphism means "one object or one method can have many forms or behaviors."
// two types of Polymorphism compile time and runtime
//<<----------------------------Final Keyword------------------------------------------------------>
//final is a keyword in Java used to prevent modification. It can be applied to variables, methods, and classes.
//A final variable can be assigned a value only once.
//A final method cannot be overridden by a child class.
//A final class cannot be inherited (extended).

// class Calc{
//    public  void show(){
//        System.out.println("Hi raa chadhuvuko ra beta");
//    }
//    public void add(int n1,int n2){
//        System.out.println(n1+n2);
//    }
//}
//class Adv extends Calc{ //we got error  because if we use final not
//        public void show(){
//            System.out.println("shankar");
//        }
//}
//public class Demo{
//    public static void main(String[] args){
//          // final int num =9;
//        Adv obj = new Adv();
//        obj.show();
//        obj.add(3,5);
//       // System.out.println(num);
//    }
//}
//<--------------------------------- Upcasting and Down casting --------------------------------------->
//Upcasting is the process of converting a child class object into a parent class reference.
//Downcasting is the process of converting a parent class reference back into a child class reference.
//class A
//{
//   public void show1(){
//       System.out.println("in A show");
//   }
//}
//class B extends A
//{
//  public void show2(){
//      System.out.println("in B show");
//  }
//}
//public class Demo{
//    public static void main(String[] args){
//         A obj= new B();
//         obj.show1();
//    }
//}
//<---------------------------------------------Wrapper Class------------------------------------------------------------------->
//A Wrapper Class is a class that converts a primitive data type into an object.
//public class Demo{
//    public static void main(String[] args){
//           int num =7;
//           Integer num1 =new Integer(3);//this is called autoboxing getting the primitive value
//        System.out.println(num1);
//    }
//}
//<--------------------------------------------------Abstract------------------------------------------------------->
//An abstract class is a class that cannot be instantiated (an object cannot be created). It is used as a blueprint for other classes.
//abstract class Car{
//    public abstract void drive();//you dont want create a abstract class
//
//    public void playMusic(){
//        System.out.println("play music");
//    }
//}
//class B extends Car{
//    public void drive(){
//        System.out.println("driving car");
//    }
//}
//public class Demo {
//    public static void main(String[] args){
//           Car obj = new B();
//           obj.playMusic();
//           obj.drive();
//    }
//}
//<-----------------------------------------------Inner class------------------------------------------------------------------------->
//class A{
//    int age;
//    public void show(){
//        System.out.println("i am in show");
//    }
//    class B{
//        public void show1(){
//            System.out.println("i am in show 2");
//        }
//    }
//}
//public class Demo {
//            public static void main(String[] args){
//                 A obj =new A();
//                 obj.show();
//                 A.B obj1 = obj.new B();//when we put static keyword to class b the we can give object new A.B();.And you can't give the outer class as static it give error
//                 obj1.show1();
//            }
//}
//<------------------------------------Interface --------------------------------------------------------->
//types of interface
//1.normal---A normal interface contains two or more abstract methods.
//2.function /SAM --A functional interface contains exactly one abstract method.
//3.marker--A marker interface is an interface with no methods or fields. It is used to provide metadata (mark a class for special behavior).
//Serialization is the process of converting an object into a byte stream so that it can be stored in a file or sent over a network.
//Deserialization is the process of converting a byte stream back into an object.
//-------function interface----
//interface A{
//    void show(int i);//function interface  .lambda expression can use only functional expression
//}
//
//public class Demo {
//    public static void main(String[] args){
//        A obj= (i)->//A Lambda Expression is a short way of writing an implementation for a functional interface.
//                //new A() i am remove this add lambda
////        {
////            public void show()
//            {
//            System.out.println("in show"+i);
//
//        };
//          obj.show(5);
//    }
//}
//<-----------------------------------------------------------------Lambda Expression---------------------------------------------------------------------------------->
//interface A{
//    int add(int n1,int n2);
//}
//public class Demo {
//         public static void main(String[] args){
//                A obj = (n1,n2)-> n1+n2;
//
//             //new A() {

//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStream;
//import java.io.InputStreamReader;
//import java.time.Duration;
//import java.util.*;
//import java.util.function.Consumer;
//import java.util.stream.Stream;


////                    @Override
////                    public int add(int n1, int n2) {
////                        return n1+n2;
////                    }
//
//                int result = obj.add(3,4);
//             System.out.println(result);
//}
//}
//<------------------------------------------------------exception---------------------------------------------------------------------------->
//An exception is an event that occurs during program execution and interrupts the normal flow of the program.
//compile time error ----
//run time error
//logical error
//<------------------------------------------------------Exception hierarchy ------------------------------------------------------------>
//exception that we csn handle the error like example runtime exception sqlexception Ioexception . runtime exception in having many arthimathiceexception
//arrayindix  null pointer
 //error---> they are not handle th error in that thread death,ioerror,virtual machine error out of memory
//Ducking an exception means passing the responsibility of handling an exception from one method to the calling method using the throws keyword.
//ఎప్పుడు వాడాలి?: ఇది ఎక్కువగా 'Checked Exceptions' (ఉదాహరణకు: IOException, ClassNotFoundException) కోసం వాడతారు. ఈ రకమైన ఎర్రర్స్ వచ్చినప్పుడు కచ్చితంగా ఏదో ఒక పరిష్కారం చూపాలి.
//సూచన: ఎప్పుడైనా ఎర్రర్ ఎక్కడ పుట్టిందో అక్కడే 'try-catch' తో హ్యాండిల్ చేయడం ఉత్తమం. 'throws' ని కేవలం అవసరమైనప్పుడు మాత్రమే వాడాలి.
//class A{
//    public void show() throws ClassNotFoundException;
//
//            Class.forName("Calc");
//
//
//    }
//
//public class Demo {
//    public static void main(String[] args) throws ClassNotFoundException {
//                   A obj=new A();
//                   obj.show();
//       // System.out.println("your write demo class there");
//    }
//}
//<--------------------------------------------------------------------- User Input using BufferedReader and Scanner -----------------------------------------------
//public class Demo {
//    public static  void main(String[] args){
////        try {
//            System.out.println("Enter a number");
////            int num = System.in.read();//when i enter the number 6 the automatically it print 32 how mean System.in.read() reads the first character from the keyboard and returns its ASCII value.
//             System.out.println(num -48);//if we don't that value you want minus num - 48.there will be it only give the signal value they dont give double value it print the signal value if you want large number read their bufferReader class use it
////        }
////        catch (IOException e){
////            e.printStackTrace();
////        }
//
//    }
//}

//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//
//public class Demo {
//
//    public static void main(String[] args) {
//
//        try {
//            System.out.println("Enter a number");
//
//            InputStreamReader in = new InputStreamReader(System.in);//InputStreamReader converts keyboard input from bytes to characters, BufferedReader reads the complete line efficiently, and Integer.parseInt() converts the input String into an integer.
//            BufferedReader bf = new BufferedReader(in);
//
//            int num = Integer.parseInt(bf.readLine());
//
//            System.out.println(num);
//
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//    }
//}
//<-----------------------------------------------------------try with resources-------------------------------------------------------------->
//public class Demo {
//    public static void main(String[] args){
//        int i =2;
//        int j = 0;
//        try{// there is no compulsory try with catch
//                 j=18/i;
//           // System.out.println("byeeeeee");//it's not printing byeeee it jumping direct to catch so we put in the catch
//        }
//        catch (Exception e){
//            System.out.println("something is happened");
//            System.out.println("byeeeeee");//here it working correct it printing but if not having any exception then if you add i place 2 number then check it try block it printing the byeeee but in real time it want print that why we use finally
//        }
//        finally {//The finally block is used to execute code that should always run, whether an exception occurs or not.
//            System.out.println("byeeeeee");
//        }
//    }
//}
//<--------------------------------------------------------Threads----------------------------------------------------------------------------->
//A thread is the smallest unit of execution in a program. It allows multiple tasks to run concurrently.
//Hardware is the physical part of a computer that we can see and touch.
//Software is a set of programs or instructions that tells the hardware what to do.
//An Operating System is system software that acts as an interface between the user and the computer hardware. It manages hardware and software resources.
//User
//   ↓
//Operating System (Windows/Linux)
//   ↓
//Software (Chrome, Java, VS Code)
//   ↓
//Hardware (CPU, RAM, Keyboard, Monitor)
//<--------------------------------------------------------multiple Threads----------------------------------------------------------------------------->
    //A Thread Scheduler is a part of the Java Virtual Machine (JVM) that decides which thread should run next and for how long.
//i want execute simultaneously both
//class A extends Thread//so this not normal class it know it thread class
//{
//    public void run(){
//        for(int i=0;i<=10;i++) {
//            System.out.println("hi");
//           try{
//               Thread.sleep(Duration.ofMillis(10));
//           }
//           catch (InterruptedException e){
//               e.printStackTrace();
//           }
//        }
//    }
//}
//class B extends Thread{
//    public void run(){
//        for(int i=0;i<=10;i++) { //place 100 we see parallel some are high and some are low
//            System.out.println("hello");
//            try{
//                Thread.sleep(Duration.ofMillis(10));
//            }
//            catch (InterruptedException e){
//                e.printStackTrace();
//            }
//        }
//    }
//}
//public class Demo {
//    public static void main(String[] args){
//        A obj = new A();
//        //in place of show we write start is method belongs to a thread class .in thread method having run
//        B obj1 = new B();
//
//        obj.start();
//        try{
//            Thread.sleep(Duration.ofMillis(5));
//        }
//        catch (InterruptedException e){
//            e.printStackTrace();
//        }
//        obj1.start();
//
////        System.out.println(obj1.getPriority());//you can see the Priority 5 normal
//    }
//}
//<---------------------------------------------------------------------Runnable vs Thread----------------------------------------------------->
//Runnable is an interface, while Thread is a class. Runnable is preferred because it allows a class to extend another class while still creating a thread, making the code more flexible and reusable.
//class MyThread implements Runnable {
//    public void run() {
//        System.out.println("Thread is running");
//    }
//}
//
//public class Demo {
//    public static void main(String[] args) {
//        MyThread obj = new MyThread();
//        Thread t = new Thread(obj);//we are passing obj to thread
//        t.start();
//    }
//}
//<------------------------------------------------------ Race Condition ------------------------------------------------
//A race condition occurs when two or more threads access and modify the same shared data at the same time, causing incorrect or unpredictable results.
//Mutation means changing something from its original state
//class Counter {
//
//    int count;
//
//    public synchronized void increment() {// it use more number of iteration synchronized
//        count++;
//    }
//}
//public class Demo {
//
//    public static void main(String[] args) throws Exception {
//
//        Counter c = new Counter();
//
//        Thread t1 = new Thread(() -> {
//            for (int i = 1; i <= 10000; i++) {
//                c.increment();
//            }
//        });
//
//        Thread t2 = new Thread(() -> {
//            for (int i = 1; i <= 10000; i++) {//here if we add more than 1000 number like 10000 it will not consistency if we want make it use synchronized
//                c.increment();
//            }
//        });
//
//        t1.start();
//        t2.start();
//
//        t1.join();//join() is used to make one thread wait until another thread finishes its execution.
//        t2.join();
//
//        System.out.println(c.count);
//    }
//}
//<------------------------------------------------------ thread states------------------------------------------------
//A thread state represents the current stage of a thread during its lifecycle.
//NEW-->The thread is created but has not started yet.
//RUNNABLE -->The thread is ready to run or is currently running after start() is called.
//BLOCKED -->The thread is waiting to acquire a lock held by another thread.EX:Two threads try to enter the same synchronized method.
//WAITING-->The thread waits indefinitely until another thread wakes it up.
//TIMED WAITING-->The thread waits for a specified amount of time.
//TERMINATED-->The thread has completed its execution.
//NEW
//   │
//start()
//   │
//RUNNABLE
//   │
//   ├── BLOCKED
//   ├── WAITING
//   ├── TIMED_WAITING
//   │
//   ▼
//TERMINATED
//<------------------------------------------------------ COLLECTION API -----------------------------------------------------------------------
//collection API-->The Collection API (Collection Framework) is a set of interfaces and classes used to store, retrieve, and manipulate groups of objects efficiently.
//collection->Collection is an interface in Java used to store and manipulate a group of objects.ex:ArrayList,LinkedList,HashSet,PriorityQueue
//collections-->Collections is a utility class that provides static methods to perform operations on collection objects.ex:sort(),reverse(),shuffle(),max(),min()
//Collection Framework
//       │
//       ├── List
//       │      ├── ArrayList
//       │      ├── LinkedList
//       │
//       ├── Set
//       │      ├── HashSet
//       │      ├── TreeSet
//       │
//       └── Queue
//              ├── PriorityQueue
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.List;

//public class Demo {
//    public static void main(String[] args){
//        List<Integer> num = new ArrayList<Integer>();//Because Java Collections can store only objects, not primitive data types int → Primitive ❌ .Integer → Object (Wrapper Class) ✅
//        num.add(6);//these are all object not number
//        num.add(5);
//        num.add(0);
//        num.add(1);
//        num.add(6);//List → Duplicates allowed Set → Duplicates not allowed.
//        for(int n: num){
//            System.out.println(num);
//        }
//
//    }//if you want index make it List in place collection you can print System.out.println(num.get(2);  you find the index value of given number System.out.println(num.index of(2)
//}
//<--------------------------------------------------------Set------------------------------------------------------------------->
//import java.util.HashSet;
//import java.util.Set;
//
//public class Demo {
//    public static void main(String[] args){
//        Set<Integer> num = new HashSet<Integer>();//if you want sort that tree set
//        num.add(6);
//        num.add(5);
//        num.add(0);
//        num.add(1);
//        num.add(6);
//        for(int n: num){
//            System.out.println(num);
//        }
//
//    }
//}
//<--------------------------------------------------------map------------------------------------------------------------------->
//A Map is used to store data in the form of key-value pairs.
//Shankar
//Rahul
//Priya  How will you directly find Shankar using roll number 101
//101 → Shankar  You can directly access the value using its key.
//public class Demo {
//    public static void main(String[] args){
//        Map<String,Integer> student =new HashMap<>();//Both HashMap and Hashtable implement the Map interface, so both can be used. However, HashMap is faster and allows null keys and values, while Hashtable is synchronized (thread-safe) and does not allow null keys or null values.
//        student.put("shankar",21);
//        student.put("manikanta",57);
//        student.put("goutham",51);
//        student.put("sudheer",3);
//        student.put("shankar",33);//"I already have the key shankar. I won't create another one. I'll just update its value."
//        System.out.println(student.get("shankar"));
//        System.out.println(student);
//        System.out.println(student.keySet());//it give all keys
//    }
//}
//<--------------------------------------------------------Comparator vs Comparable------------------------------------------------------------------->
//Comparable is an interface used to sort objects in their natural order using the compareTo() method.
//Comparator is an interface used to define a custom sorting order using the compare() method.

//public class Demo {
//    public static void main(String[] args){
//        Comparator<Integer>com =new Comparator<Integer>(){
//            public int compare( Integer i,Integer j){//here we use Integer because collection wrapper classes
//                if(i%10>j%10)
//                    return 1;
//                else
//                    return -1;
//
//            }
//        };
//        List<Integer> nums = new ArrayList<>();
//        nums.add(94);
//        nums.add(41);
//        nums.add(19);
//        nums.add(66);
//
//        Collections.sort(nums,com);//here the sort the number but i want based on last number it will sort the number
//        System.out.println(nums);
//
//    }
//}
//<--------------------------------------------------string------------------------------------------------------------
//
//class Classroom{
//    int age;
//    String name;
//
//    public Classroom(int age,String name) {
//        this.age = age;
//        this.name=name;
//    }
//
//    public String toString() {
//        return "Student{" +
//                "age=" + age +
//                ", name='" + name + '\'' +
//                '}';
//    }
//}
//public class Demo {
//    public static void main(String[] args){
//        Comparator<Classroom>com =new Comparator<Classroom>(){
//            public int compare( Classroom i,Classroom j){//here we use Integer because collection wrapper classes
//                if(i.age>j.age)
//                    return 1;
//                else
//                    return -1;
//
//            }
//        };
//        List<Classroom> studs = new ArrayList<>();
//        studs.add(new Classroom(42,"shankar"));
//        studs.add(new Classroom(22,"venu"));
//        studs.add(new Classroom(24,"sudheer"));
//        studs.add(new Classroom(25,"ram"));
//
//        Collections.sort(studs,com);//here the sort the number but i want based on last number it will sort the number
//      for(Classroom s : studs) {
//          System.out.println(s);
//      }
//    }
//}
//<--------------------------------------------------Need of Stream API ------------------------------------------------------------
//Stream API is used to process collections in a simple, efficient, and readable way.
//public class Demo {
//    public static void main(String[] args) {
//        List<Integer> nums = Arrays.asList(2, 3, 4, 5);
//
//
//
//nums.forEach(n-> System.out.println(n));//this is for each method.

//1        int sum=0;
//        for(int n: nums){//The enhanced for loop is simpler and is used when we only need to iterate through elements. The normal for loop is used when we need the index or want to access elements by position.
//            if(n%2==0){
//                n=n*2;
//
//                sum=sum+n;
//            }
//        }
//            System.out.println(sum);//the output is 12 mean the even multiple add all even number


//  }
//}
// Is commonly used with Lambda Expressions and the Stream API.
////forEach() is a method used to iterate through every element in a collection. It executes the given lambda expression once for each element.
////<--------------------------------------------------Stream API ------------------------------------------------------------
//An interface is a blueprint of a class that contains method declarations. The implementing class must provide the implementation of those methods.
//public class Demo {
//    public static void main(String[] args) {
//        List<Integer> nums = Arrays.asList(2, 3, 4, 5);
//        Stream<Integer> s1=nums.stream();//A Stream is a sequence of elements used to process data from collections efficiently without modifying the original collection.
//        Stream<Integer>s2=s1.filter(n->n%2==0);//it will return stream
//        Stream<Integer>s3=s2.map(n->n*2);
//        s3.forEach(n-> System.out.println(n));//it print only even number
//    }
//}












