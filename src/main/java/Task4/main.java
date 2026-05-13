package Task4;

public class main {
    public static void main(String[] args){
        Venera veneraPlanet = new Venera();
        veneraPlanet.name = "venus";
        veneraPlanet.setNumber(2);
        System.out.println(veneraPlanet.getNumber());
        veneraPlanet.planetColor();
        veneraPlanet.planetSize();
        veneraPlanet.sun();
    }
}
