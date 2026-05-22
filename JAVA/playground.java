import java.util.ArrayList;
import java.util.Collections;
class playground{
    public static void main(String[]args){
        // int day = 3;
        // String d = switch(day){
        //     case 1 -> "Monday";
        //     case 2 -> "Tuesday";
        //     case 3 -> {
        //         System.out.println("yah it's");
        //         yield "wednesday";
        //     }
        //     default -> "invalid";
        // };
        // System.out.println(d);

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(100);
        nums.add(1000);
        nums.add(10000);
        nums.add(100000);
        System.out.println(nums.get(3));
        System.out.println(nums);
        nums.set(1, 20);
        System.out.println(nums.get(1));
        nums.remove(4);
        System.out.println(nums);
        System.out.println(nums.remove(Integer.valueOf(10)));//true
        System.out.println(nums.size());
        for(var num : nums){
            System.out.println(num);
        }
        System.out.println(nums.contains(6));
        // nums.clear();
        // System.out.println(nums.isEmpty());
        Collections.sort(nums);
        System.out.println(nums);
    }
}
