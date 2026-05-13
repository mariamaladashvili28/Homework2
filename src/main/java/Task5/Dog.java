package Task5;

public class Dog implements Eating,Running,Sleeping{
   public void eating(){
        System.out.println("ძაღლის საჭმელი არის პედიგრი");
    }
    public void running(){
        System.out.println("ჩემი ძაღლი არის სწრაფი");
    }
    public void sleeping(){
        System.out.println("ჩემს ძაღლს სძინავს " +  5 + " საათი");
    }
}
