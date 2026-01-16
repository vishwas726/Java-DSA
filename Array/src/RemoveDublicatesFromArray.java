import java.util.Arrays;

public class RemoveDublicatesFromArray {
    public static int removeDuplicates(int[] nums) {


            int i=0,j=1;

            for( i=1;i<nums.length;i++){
                if(nums[i]!=nums[i-1]){

                    nums[j]=nums[i];
                    j++;

                }

            }

//        for (int i = 0; i < nums.length ; i++) {
//            System.out.print(nums[i]+" ");
//        }

        System.out.println(Arrays.toString(nums));
        System.out.println(j);
        return j;
    }

    public static void main(String[] args) {
        int arr[]={0,0,1,1,1,2,2,3,4,4};
        removeDuplicates(arr);
    }
}
