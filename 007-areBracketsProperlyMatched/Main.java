import java.util.Stack;

public class Main {
    public static int areBracketsProperlyMatched(String code_snippet) {
        Stack<Character> stack = new Stack<>();

        for(char ch : code_snippet.toCharArray()){
            if("{}[]()".indexOf(ch) < 0) continue;

            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }else if(ch == ')' || ch == '}' || ch == ']' ){
                if(stack.isEmpty()) {
                    return 0;
                }
                char top = stack.pop();
                if(!matches(top, ch)){
                    return 0;
                }

            }
        }
        
        return stack.isEmpty() ? 1 : 0; 
    }
    
    private static boolean matches(char open, char close){
        return  
            (open == '(' && close == ')') || 
            (open == '[' && close == ']') ||
            (open == '{' && close == '}') ;

    }
}
