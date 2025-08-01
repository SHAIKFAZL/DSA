public class CharinString {
    public static boolean charinString(String str, char ch)
    {
       for(char c : str.toCharArray())
       {
             if(c==ch)
             {
                return true;
             }
       }
       return false; 
    }
    public static void main(String[] args) {
        String s = "iamfazal";
        char ch = 'f';
        System.out.println(charinString(s, ch));
    }
    
}
