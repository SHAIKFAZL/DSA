package Stack;

public class RemoveAdjcentDup {
    public static String dupRemove(String str)
    {
        char[] stack =  new char[str.length()];
        int top = -1;
        for(int i = 0 ;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if(top>=0 && stack[top] ==ch)
            {
                top--;
            }
            else{
                stack[++top] = ch;
            }
        }
        return new String(stack,0,top+1);
    }
    public static void main(String[] args) {
       String str = "ababbaca";
       System.out.println(dupRemove(str)); 
    }
    
}
