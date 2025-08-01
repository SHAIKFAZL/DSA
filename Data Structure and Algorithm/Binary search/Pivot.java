public class Pivot {
    public static int pivot(int[] arr)
    {
        int c1 = 0 , c2 =0, c3 =0, c4 =0;
        int l =0, r =arr.length-1;
        while(l<=r)
        {
            if(arr[l]<=arr[r])
            {
                System.out.println("final");
                
                return r;
            }
            int mid = l+(r-l)/2;
            if(mid<r&&arr[mid]>arr[mid+1])
            {
                c1++;
                System.out.println("case 1 "+c1);
                return mid;
            }
            if(mid>l&&arr[mid]<arr[mid-1])
            {
                c2++;
                System.out.println("case 2 "+c2);
                return mid-1;
            }
            if(arr[mid]>=arr[l])
            {
                c3++;
                System.out.println("case 3 "+c3);
                l = mid+1;
            }
            else{
                c4++;
                System.out.println("case 4 "+c4);
                r = mid-1;
            }
            
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {10,11,12,1,2,3,4,5,6,7,8,9};
        System.out.println(pivot(arr));
    }
    
}
