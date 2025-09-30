import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<MountainHare> hares = new ArrayList<>();
        hares.add(new MountainHare(4, 4.4, 120));
        hares.add(new MountainHare(7, 3.6, 150));
        hares.add(new MountainHare(1, 2.3, 100));

        System.out.println("В лесу лето!");
        Forest forest = new Forest(hares);
        forest.setSeason("лето");
        System.out.println("Список зайцев:");
        forest.printHares();
        System.out.println("В лесу зима!");
        forest.setSeason("зима");
        System.out.println("Список зайцев:");
        forest.printHares();
    }

}

class MountainHare {
    double weight;
    int age;
    int jumpLength;

    static String color;

    public MountainHare(int age, double weight, int jumpLength){
        this.age = age;
        this.weight = weight;
        this.jumpLength = jumpLength;
    }

    @Override
    public String toString() {
        return "Заяц-беляк: " +
                "age=" + age +
                ", weight=" + weight +
                ", jumpLength=" + jumpLength +
                ", color=" + color +
                '.';
    }
}



class Forest {
    static String season;
    private ArrayList<MountainHare> hare;
    public Forest(ArrayList<MountainHare> hare){
        this.hare = hare;
    }
    public void setSeason(String newSeason){
        season = newSeason;
        if(newSeason.equals("зима")){
            MountainHare.color = "белый";
        }
        else {MountainHare.color = "серо-рыжий";}
    }
    public void printHares(){
        for(MountainHare h : hare){
            System.out.println(h);
        }

    }
}