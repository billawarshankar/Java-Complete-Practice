package oops;

public class Student
{
    String name;
    int age;
    String address;

    // Constructor->A constructor is a special method that is called automatically when an object is created. We use it to give initial values to the object's data.
        public Student(String name, int age, String address) {
            this.name = name;
            this.age = age;
            this.address = address;
        }

        // Setter methods-->A setter is a method used to update or change the value of a private variable after the object is created.
        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        // Getter methods->A getter is a method used to access or read the value of a private variable.
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getAddress() {
            return address;
        }

        // toString() method
        @Override
        public String toString() {
            return ("Student name is " + this.getName()
                    + ", age is " + this.getAge()
                    + ", and address is " + this.getAddress());
        }

        // Main method
        public static void main(String[] args) {

            Student s1 = new Student("Shankar", 22, "Abdullapurmet");

            System.out.println(s1.getName());
            System.out.println(s1.getAge());
            System.out.println(s1.getAddress());

            // Calls toString() automatically
            System.out.println(s1);
        }
    }

    //<--------------------------------------------------------------------------------------------------------->
//JDK ->Java development kit
//JVM-->(Java Virtual Machine) is a software that runs Java programs by converting bytecode into machine code that the computer understands.
//JRE -->(Java Runtime Environment) is the software required to run Java programs.
//JDK
// └── JRE
//      └── JVM

