public class RemoveDublicatesString {


    public static void remove(String str, int idx, StringBuilder newstr, boolean arr[]) {

        if (idx == str.length()) {

            System.out.println(newstr);
            return;
        }

        char curr = str.charAt(idx);

        if (arr[(curr - 'a')] == true) {
            //dublicates

            remove(str, idx + 1, newstr, arr);

        } else {

            //unique

            arr[curr - 'a'] = true;

            remove(str, idx + 1, newstr.append(curr), arr);


        }

    }

    public static void main(String[] args) {
        String str = "appnnacollege";
        remove(str, 0, new StringBuilder(""), new boolean[26]);
    }


}

