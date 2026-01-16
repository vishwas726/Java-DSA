import java.util.ArrayList;

public class ContainerWithMostWater_Optimized {

    public static final int water(ArrayList<Integer> height) {

        int left = 0;
        int right = height.size() - 1;
        int max = 0;
        int water = 0;
        while (left < right) {

            int Wlevel = Math.min(height.get(left), height.get(right));
            int width = right - left;
            int currWater = width * Wlevel;
            water = Math.max(water, currWater);

            if (height.get(left) < height.get(right)) {
                left++;
            } else {
                right--;
            }


        }
        return water;
    }

    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(water(height));

    }


}
