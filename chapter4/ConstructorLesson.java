package chapter4;

public class ConstructorLesson{
    
    public static void main(String[] args) {
        Bunny bunny1 = new Bunny("bryan");
        Bunny bunny2 = new Bunny("jonathan");
        Hamster hamster1 = new Hamster(54);
        Hamster hamster2 = new Hamster(32, "fuschia pink");
        System.out.println(hamster1.weight);
        System.out.println(hamster2.color);
    }

}

class Bunny{
    String name;
    public Bunny(String name){
        this.name = name;
        System.out.println("this is bunnet constructor, name:" + name);
    }
}

class Hamster{
    public String color;
    public int weight;
    public Hamster(int weight){
        this.weight = weight;
        color = "brown";
    }
    public Hamster(int weight, String color){
        this.weight = weight;
        this.color = color;
    }
}

class InitializationOrderSimple{
    private String name =  "Torchie";
    {System.out.println(name);}
    private static int COUNT = 0;



    
}