public class printBinString {

    //without 11

public static final void bin(int n, int last , String str){

    if (n == 0) {
        System.out.println(str);
        return;
    }

    bin(n-1,0,str+"0");
    if (last == 0) {
        bin(n-1,1,str+"1");

    }


}


    public static void main(String[] args) {


    bin(3,0,"");
    }



}
