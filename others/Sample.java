package others;
import chapter4.AccessModifier;

public class Sample {
    public static void main(String[] args) {
    AccessModifier sample = new AccessModifier();
        sample.greetMe();
    }
    
}

class MoonFlower extends AccessModifier{
    public static void main(String[] args) {
        MoonFlower mf = new MoonFlower();
        mf.greetMe2();
    }

}