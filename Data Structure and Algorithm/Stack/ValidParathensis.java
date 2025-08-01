package Stack;

public class ValidParathensis {
    public static boolean validParathensis(String str)
    {
        char[] stack = new char[str.length()];
        int top = -1;
        for(int i =0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if(ch == '('||ch == '{' ||ch == '[')
            {
                stack[++top] = ch;
            }
            else if(ch == ')'|| ch == '}' || ch == ']')
            {
                if(top==-1)
                {
                    return false;
                }
                char open = stack[top--];
                if((ch==')'&&open != '(')||(ch=='}'&&open != '{')||(ch==']'&&open != '[')) 
                {
                    return false;
                }
            }
        }
        return top ==-1;
    } 
    public static void main(String[] args) {
        String str = "a + (b * c) - {d / [e + f]}";
        System.out.println(validParathensis(str));
    }
    
}
