import java.util.Stack;

public class DublicateParantheses {

public static boolean dublicate(String s){

    Stack<Character>stack=new Stack<>();




    for (int i = 0; i <s.length() ; i++) {
    char ch=s.charAt(i);
        if(ch!=')'){

            stack.push(ch);


        }else {
            int count=0;
            while (stack.peek()!='('){
                count++;
                stack.pop();

            }
            if (count<1){


                return true;
            }

            stack.pop();




        }



    }


    return false;
}

    public static void main(String[] args) {
//valid string
     String s="((a+b))";
        System.out.println(dublicate(s));

        s="(a+b)";
        System.out.println(dublicate(s));
    }

}
