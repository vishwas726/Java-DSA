import java.util.Arrays;

public class Main {
    public static final void back(int arr[],int i,int k){

     if(i== arr.length){
         return;
     }
        arr[i]=k;
     back(arr,i+1,k+1);
   arr[i]=arr[i]-2; //Backtracking step

    }

    public static void main(String[] args) {
        System.out.println("Hello world!");
        int arr[]=new int[5];
        back(arr,0,1);
        System.out.println(Arrays.toString(arr));

    }



}