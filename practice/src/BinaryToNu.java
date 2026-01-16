public class BinaryToNu {



    int BinToNum(int n){

        int num=0;
        int i=0;
        while (n<0){

            int ld=n%10;
            n=n/10;

            num= num+ (ld* (int )(Math.pow(2,i)));
            i++;
        }
        System.out.println(num);
        return num;


    }
    int NumToBin(int n){
        int i=0;
        int ans=0;
        while (n<0){

           int bin=n%2;
           n=n/2;

         ans = ans + (int)Math.pow(10,i);


        }
        return ans;

    }





    public static void main(String[] args) {


    }


}
