public class FindaPostionInInfinte {
    public static void binarySearch(int[] arr,int l,int h,int target)
    {
        while(l<=h)
        {
           int mid = l+((h-l)/2);
           if(arr[mid] ==  target)
           {
            System.out.println(target+" is found at "+mid);
            return;
           }
           else if(target>arr[mid])
           {
            l =  mid+1;
           }
           else
           {
            h = mid-1;
           }
        }
        System.out.println(target+" is not found");
    }
    public static void findPos(int[] arr,int key)
    {
        int l = 0,h =1;
        while (arr[h]<key) {
            int temp = h+1;
            h = h+(h-l+1)*2;
            l = temp;
            
        }
        binarySearch(arr, l, h, key);
        
    }
    
    public static void main(String[] args) {
        int[] arr = {1,2,3,5,7,10,15,17,21,23,26,78,99,789,1234,9087,10994,11288};
        int target = 9087;
        findPos(arr, target);
        
    }
    
}
