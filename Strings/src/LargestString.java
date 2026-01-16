import java.util.*;
public class LargestString {
    public static void main(String[] args) {
        String arr[]={"apple","mango","banana"};
        String largest=arr[0];
        for (int i = 0; i < arr.length ; i++) {
            if (largest.compareTo(arr[i])<0) {
                largest=arr[i];
            }


        }

//         0: equal
//        <0: -ve str1<str2
//        >0: +ve  str1>str2
//        ex. a<m

        System.out.println(largest);
    }
}
