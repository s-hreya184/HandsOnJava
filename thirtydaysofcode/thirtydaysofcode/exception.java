package thirtydaysofcode;
//exceptions occur when something goes wrong in your code snd it disrupts your program. as a result the program terminates and exits abnormally
//when an error is thrown the method creates an error object which hands it to the runtime system
//the error object conatins information about the 1. error type 2. state of the program when the error happened and how we get the error messages in the console(like out of bounds error)

//checked exception- "java doesnt know whats going on" it occurs at runtime- mostly syntax based. wont alllow your code to run

//unchecked exceptions- at the time of execution (logic based/ bas access)

//exception handling
//try catch block

//try{ do this untill we get an exception} catch(type-of-error){do this if we get type-of-error in the try}
public class exception {
    public static void main(String[] args) {
    try{
        int [] c = new int[5];
        System.out.println("element 6 and i=5 is:" + c[5]);
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Exception thrown " + e);
    }
    finally{
        System.out.println("Finished try-catch");
    }
}
}

//declaring error via the "THROWS" Keyword, when we know something is wrong even if java doesnt know something is wrong.

