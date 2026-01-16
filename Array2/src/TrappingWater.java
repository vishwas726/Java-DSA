public class TrappingWater {


    public static int Trappingwater(int height[]) {

        int n = height.length;

        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {

            leftMax[i] = Math.max(height[i], leftMax[i - 1]);

        }

        int rightMax[] = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >=0; i--) {
            rightMax[i]=Math.max(height[i],rightMax[i+1] );


        }

        int trappingwater=0;

        for (int i = 0; i <n ; i++) {
            int whaterlevel=Math.min(leftMax[i],rightMax[i] );
            trappingwater+=whaterlevel-height[i];
        }
        System.out.println(trappingwater);
        return trappingwater;

    }

    public static void main(String[] args) {

        int hight[] = {4, 2, 0, 6, 3, 2, 5};
        Trappingwater(hight);
    }
}
