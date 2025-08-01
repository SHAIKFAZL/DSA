public class Inrange {
    public static boolean inRange(int[] arr,int target, int a, int b)
    {
        int c = a;
        for(int i =a;i<=b;i++)
        {
            
            if(arr[i]==target)
            {
                System.out.println(c);
                return true;
            }
            c++;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {10,23,47,90,90,78,67};
        int target = 78,a =4, b = arr.length;
        System.out.println(inRange(arr, target, a, b));

    }
    
}
