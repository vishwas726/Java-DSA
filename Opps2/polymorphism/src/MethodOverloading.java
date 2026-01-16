public class MethodOverloading {

     public static void over(int a, int b){
         System.out.println(a+b);


}
    public static void over(float a, float b){
        System.out.println(a+b);


    }
    public static void main(String[] args) {
        over(2,4);
        over(1.2f,1.9f);

        System.out.println("Hello world!");
    }
}
