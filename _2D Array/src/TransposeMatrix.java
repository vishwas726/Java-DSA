public class TransposeMatrix {

    public static void Tran(int arr[][]) {
int row=2,col=3;
int tran[][]=new int[col][row];
        for (int i = 0; i < arr.length ; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                tran[j][i]=arr[i][j];

            }
        }
        print(tran);


    }
public static void print(int arr[][]){
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j <arr[0].length ; j++) {
            System.out.print(arr[i][j]+ " ");
        }
        System.out.println();
    }
}

    public static void main(String[] args) {
        int arr[][]={
                {1,2,3},
                {4,5,6}

        };
        print(arr);
        Tran(arr);

    }
}
