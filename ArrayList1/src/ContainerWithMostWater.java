import java.util.ArrayList;

public class ContainerWithMostWater {

    public static final int water(ArrayList<Integer>height){

int max=0;
int water=0;
        for (int i = 0; i < height.size(); i++) {
            for (int j = i+1; j <height.size() ; j++) {

                int Wlevel=Math.min(height.get(i),height.get(j));
                int width=j-i;
                int currWater=width*Wlevel;
                water=Math.max(water,currWater);

            }
        }
        return water;
    }



    public static void main(String[] args) {
        ArrayList<Integer>height=new ArrayList<>();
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
