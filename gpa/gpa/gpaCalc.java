package gpa;
import java.util.*;

public class gpaCalc {
int totalMarks;
Scanner sc = new Scanner(System.in);
ArrayList<gpaCalc> subjects = new ArrayList<>();
static int x, x1, x2, x3;
String course_name;
int t1;
int t2;
int ese;
int grade;
int creditScored;
gpaCalc(String name, int t1, int t2, int totalMarks, int grade, int creditScored){
course_name = name;
this.t1 = t1;
this.t2 = t2;
this.totalMarks = totalMarks;
this.grade = grade;
this.creditScored = creditScored;
}
gpaCalc(){

}


  void coreC(){
    for(int i = 0; i < x1 ; i++){
       System.out.println("Enter the course (4 Credit): ");
        course_name = sc.nextLine(); 
       
       System.out.println("Enter your T1 marks /25: ");
        t1 = sc.nextInt();
    
       System.out.println("Enter your T2 marks /25: ");
        t2 = sc.nextInt();

       System.out.println("Estimate your ESE marks /50: ");
        ese = sc.nextInt();
       
        sc.nextLine();

        totalMarks = t1+t2+ese;
if (totalMarks >= 90 && totalMarks <= 100) {
    grade = 10;
} 
else if (totalMarks >= 80 && totalMarks <= 89) {
    grade = 9;
} 
else if (totalMarks >= 70 && totalMarks <= 79) {
    grade = 8;
} 
else if (totalMarks >= 60 && totalMarks <= 69) {
    grade = 7;
} 
else if (totalMarks >= 50 && totalMarks <= 59) {
    grade = 6;
} 
else {
    grade = 0;
}
creditScored = grade*4;
       subjects.add(new gpaCalc(course_name,t1,t2,totalMarks, grade,creditScored));
    }
     
        for(gpaCalc subject : subjects){
        System.out.println("Let's see how cooked you are in " + subject.course_name);
        int marks = subject.t1 + subject.t2;
        int forO = 90 - marks;
        if( forO < 50){
        System.out.println("You need "+ forO + " marks to get an O grade");
        }else{
            System.out.println("Jeez child you can't get an O this time \n let's check what else w got");
        System.out.println("Enter your estimated grade");
        String g = sc.nextLine();
        if( g == "A+"){
             int forAP = 80 - marks;     
        System.out.println("You need "+ forAP + " marks to get an A+ grade");
        }
        else if( g == "A"){
             int forA = 80 - marks;     
        System.out.println("You need "+ forA + " marks to get an A grade");
        }
    }
    }
   }

    void coreCredit(){
    for(int i = 0; i < x1 ; i++){
       System.out.println("Enter the course (3 Credit): ");
        course_name = sc.nextLine(); 
       
       System.out.println("Enter your T1 marks /25: ");
        t1 = sc.nextInt();
    
       System.out.println("Enter your T2 marks /25: ");
        t2 = sc.nextInt();

       System.out.println("Estimate your ESE marks /50: ");
        ese = sc.nextInt();
       
        sc.nextLine();

    totalMarks = t1+t2+ese;
if (totalMarks >= 90 && totalMarks <= 100) {
    grade = 10;
} 
else if (totalMarks >= 80 && totalMarks <= 89) {
    grade = 9;
} 
else if (totalMarks >= 70 && totalMarks <= 79) {
    grade = 8;
} 
else if (totalMarks >= 60 && totalMarks <= 69) {
    grade = 7;
} 
else if (totalMarks >= 50 && totalMarks <= 59) {
    grade = 6;
} 
else {
    grade = 0;
}
creditScored = grade*3;
       subjects.add(new gpaCalc(course_name,t1,t2,totalMarks, grade,creditScored));
    }
    
        for(gpaCalc subject : subjects){
        System.out.println("Let's see how cooked you are in " + subject.course_name);
        int marks = subject.t1 + subject.t2;
        int forO = 90 - marks;
        if( forO < 50){
        System.out.println("You need "+ forO + " marks to get an O grade");
        }else{
            System.out.println("Jeez child you can't get an O this time \n let's check what else w got");
        System.out.println("Enter your estimated grade");
        String g = sc.nextLine();
        if( g.equals("A+")){
             int forAP = 80 - marks;     
        System.out.println("You need "+ forAP + " marks to get an A+ grade");
        }
        else if(  g.equals("A")){
             int forA = 70 - marks;     
        System.out.println("You need "+ forA + " marks to get an A grade");
        }
    }
    }
   }

    void elective(){
     for(int i = 0; i < x2 ; i++){
       System.out.println("Enter the 2 credit course: ");
        course_name = sc.nextLine(); 

       System.out.println("Estimate your ISE marks out of 50: ");
        ese = sc.nextInt();
       sc.nextLine();
        t1 = 0;
        t2 = 0;
        totalMarks = ese;
if (ese >= 45 && ese <= 50) {
    grade = 10;
} 
else if (ese >= 40 && ese < 45) {
    grade = 9;
} 
else if (ese >= 35 && ese < 40) {
    grade = 8;
} 
else if (ese >= 30 && ese < 35) {
    grade = 7;
} 
else if (ese >= 25 && ese < 30) {
    grade = 6;
} 
else {
    grade = 0;
}


creditScored = grade*2;
       subjects.add(new gpaCalc(course_name,t1,t2, totalMarks, grade,creditScored));
    }
        for(gpaCalc subject : subjects){
        System.out.println("Let's see how cooked you are in " + subject.course_name);
        int marks = subject.ese;
        int forO = 50 - marks;
        if( forO < 25){
        System.out.println("You need "+ forO + " marks to get an O grade");
        }else{
            System.out.println("Jeez child you can't get an O this time \n let's check what else w got");
        System.out.println("Enter your estimated grade");
        String g = sc.nextLine();
        if(g.equals("A+")){
             int forAP = 40 - marks;     
        System.out.println("You need "+ forAP + " marks to get an A+ grade");
        }
        else if(g.equals("A")){
             int forA = 35 - marks;     
        System.out.println("You need "+ forA + " marks to get an A grade");
        }
    }
}
   }

    void filler(){

     for(int i = 0; i < x3 ; i++){
       System.out.println("Enter the 1 credit course: ");
        course_name = sc.nextLine(); 

       System.out.println("Estimate your ISE marks out of 25: ");
        ese = sc.nextInt();
        sc.nextLine();
        t1 = 0;
        t2 = 0;
        totalMarks = ese;
if (ese >= 20 && ese <= 25) {
    grade = 10;
} 
else if (ese >= 15 && ese < 20) {
    grade = 9;
} 
else if (ese >= 10 && ese < 15) {
    grade = 8;
} 
else {
    grade = 0;
}
  
creditScored = grade*1;
       subjects.add(new gpaCalc(course_name,t1, t2, totalMarks, grade,creditScored));
    }
}
 
    void display(){
        for(gpaCalc subject : subjects){
        System.out.println("Name of Course :" + subject.course_name + " Marks Scored:" + subject.totalMarks + " Grade: " + subject.grade + " Credits Scored: "+ subject.creditScored) ;
    }
}

   double calcGPA(){
    double sum = 0;
    for(gpaCalc subject : subjects){
        sum += subject.creditScored;
    }
    double totalCredits = x*4 + x1*3 + x2*2+ x1*1;

    return sum/totalCredits;
   }
   public static void main(String[] args) {
    
   Scanner sc = new Scanner(System.in);
   System.out.println("GPA CALCULATOR");
   System.out.println("Let's see where you at");
   System.out.println("Chad which sem are you cooking? : ");
   int sem = sc.nextInt(); 
   if(sem <= 2){
   System.out.println("Enter the number of core subjects (4 credit subjects): ");
    x = sc.nextInt();
     System.out.println("Enter the number of core subjects (3 credit subjects): ");
    x1 = sc.nextInt();

   System.out.println("Enter the number of electives (2 credit subjects): ");
    x2 = sc.nextInt();

   System.out.println("Enter the number of filler subjects (1 credit subjects): ");
    x3= sc.nextInt();
 
    gpaCalc g1 = new gpaCalc();
    g1.coreC();
    g1.coreCredit();
    g1.elective();
    g1.filler();
    g1.display();
    System.out.println("Here's your estimated GPA: "+ g1.calcGPA());
   }
   else{
    x1 = 0;
   System.out.println("Enter the number of core subjects (3 credit subjects): ");
    x1 = sc.nextInt();

   System.out.println("Enter the number of electives (2 credit subjects): ");
    x2 = sc.nextInt();

   System.out.println("Enter the number of filler subjects (1 credit subjects): ");
    x3= sc.nextInt();
 
    gpaCalc g1 = new gpaCalc();
    g1.coreCredit();
    g1.elective();
    g1.filler();
    g1.display();
    System.out.println("Here's your estimated GPA: "+ g1.calcGPA());
    }
}
    
}    
