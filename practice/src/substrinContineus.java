public class substrinContineus {
    public static void main(String[] args) {
        String a= "abcab";
        a="aba";
int count=0;

        for (int i = 0; i <a.length() ; i++) {
            for (int j = 0; j <a.length() ; j++) {

                StringBuilder sb= new StringBuilder("");

                for (int k = i; k <=j ; k++) {

                   System.out.print(a.charAt(k));
                    sb.append(a.charAt(k));


                }


                if (sb.length()>0 && sb.charAt(0)==sb.charAt(sb.length()-1)) {
                    System.out.print(" Yes");
                    count++;

                } System.out.println();
            }
        }

        System.out.println("Total Counts : " +count);


    }
}
