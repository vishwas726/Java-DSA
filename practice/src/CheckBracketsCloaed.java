import java.util.Scanner;

public class CheckBracketsCloaed {

        public static boolean isValid(String s) {

            int counter = 0;
            int para=0,sq=0,cu=0;
            for (char ch : s.toCharArray()) {
                if (ch == '(') {
                    para++;

                } else if (ch == ')') {
                    para--;
                }

                if (ch == '[') {
                    sq++;

                } else if (ch == ']') {
                    sq--;
                }
                if (ch == '{') {
                    cu++;

                } else if (ch == '}') {
                    cu--;
                }


                if (sq < 0 || cu < 0 || para < 0) {
                    return false;  // more closing
                }

            }

            return sq == 0 && cu==0 && para==0;


        }


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String s=sc.next();

            System.out.println(isValid(s));
        }
        }
