public class SpiralMatrix {

    public static void spiral(int arr[][]) {
        int startrow=0;
        int endrow=arr.length-1;


        int startcol=0;
        int endcol=arr[0].length-1;

while (startrow<=endrow && startcol<=endcol){

    //Top
    for (int i = startcol; i <=endcol ; i++) {
        System.out.print(arr[startrow][i]+" ");


    }

    //Right
    for (int i = startrow+1; i <=endrow ; i++) {
        System.out.print(arr[i][endcol]+" ");

    }
    //Bottom
    for (int i = endcol-1; i >=startcol ; i--) {
        if (startrow == endrow) {   //for odd col
            break;

        }
        System.out.print(arr[endrow][i]+" ");

    }
    //Left
    for (int i = endrow-1; i >=startrow+1 ; i--) {
        if (startcol == endcol) {   //for odd col
            break;

        }
        System.out.print(arr[i][startcol]+" ");

    }

    startcol++;
    startrow++;
    endrow--;
    endcol--;

}
    }
    public static void main(String[] args) {

//        int arr[][]={{1,2,3,4} ,
//                     {5,6,7,8},
//                     {9,10,11,12},
//                     {13,14,15,16}};
        int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
spiral(arr);
    }
}
