import java.util.Stack;

public class ValidParantheses {

public static boolean valid(String s){

    Stack<Character>stack=new Stack<>();



    for (int i = 0; i <s.length() ; i++) {

        char ch=s.charAt(i);

      if (ch=='[' || ch=='{' || ch=='('){

          stack.push(ch);

      }
      else {

          if(stack.isEmpty()){

              return false;

          }

          if (  (stack.peek()=='{' && ch=='}' ) ||
                  (stack.peek() == '(' && ch==')' ) ||
                  (stack.peek()=='[' && ch==']') ) {


              stack.pop();

          }


      }




    }
    if (!stack.isEmpty()){
        return false;



    }


    return true;

}
    public static void main(String[] args) {
        String s="{{(())}}";

        System.out.println(valid(s));



        s="{{(())}})";

        System.out.println(valid(s));

        s=")}}";

        System.out.println(valid(s));
    }

}
