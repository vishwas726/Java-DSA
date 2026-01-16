public class Capitalize_the_Title {



    public static String capitalizeTitle(String title) {


        StringBuilder sb=new StringBuilder("");

        String[] words = title.split(" ");
        for(int i=0;i<words.length;i++){

            if(words[i].length()<=2){

                sb.append(words[i].toLowerCase());

            }
            else {


                sb.append(words[i].substring(0,1).toUpperCase());

                sb.append(words[i].substring(1).toLowerCase());




            }
            if(i<words.length-1){

                sb.append(" ");
            }

        }


        return sb.toString();


    }

    public static void main(String[] args) {
        System.out.println(capitalizeTitle("capiTalIze tHe titLe")); // Output: "Capitalize The Title"
        System.out.println(capitalizeTitle("First leTTeR of EACH Word")); // Output: "First Letter of Each Word"
        System.out.println(capitalizeTitle("i lOve leetcode")); // Output: "i Love Leetcode"
    }
}
