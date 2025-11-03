package Week1;

public class Student extends People {
    private double grade;
    private String studentID;
    private String faculty;
    
    public Student (){
        this.grade=grade;
        this.studentID=studentID;
        this.faculty=faculty;
    }   
        public void printData(){
          super.setName("SD");
            System.out.println("Name : " + super.getName());
         super.age = 18 ;
         System.out.println("Age : " + super.age);
        }
        public static void main(String[] args) {
           Student stu = new Student() ;
           stu.printData();
        
    }
    }

