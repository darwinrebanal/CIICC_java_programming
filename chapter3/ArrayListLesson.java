package chapter3;

import java.util.List;
import java.util.ArrayList;

public class ArrayListLesson{
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.remove(1);
        System.out.println(nums);
    }

}