package thirtydaysofcode;

public class Generics{
public static <E> void printArray(E[] array){
    for (E element : array){
        System.out.println(element + " ");
    }
}
public static void main(String[] args){
    Integer[] intArray3 = {5,4,3,2,1};
    printArray(intArray3);
    String[] shoppingList = {"bananas", "mangoes", "kiwi"};
    printArray(shoppingList);
}
}