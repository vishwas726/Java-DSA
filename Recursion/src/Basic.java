public class Basic {

    public static void print(int n){

        if(n==0){
            return;
        }
        System.out.print(n+" ");
        print(n-1);

    }
    public static void print2(int n){


        if(n==0){
            return;
        }
print2(n-1);
        System.out.print(n+" ");

    }


public static final int sum(int n){
    if (n == 1) {
        return 1;
    }
        int sum= n+sum(n-1);
        return sum;
}
    public static void main(String[] args) {
        System.out.println(sum(4));sum(10);
    }
}