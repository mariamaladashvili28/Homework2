package Task4;

public class Venera extends Universe {
    void planetColor(){
        System.out.println("Brown");
    }
    void planetSize(){
        System.out.println("Large");
    }
    public String name;
    private int number;
    String neighour;

    public void setNumber(int number){
        this.number = number;
    }

    public int getNumber(){
        return number;
    }

}
