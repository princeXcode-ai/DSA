public class practice {
    public static void main(String[] args) {
        int arr[] = new int[] {2,4,5,6,7,8,9};
        int lo = 0, hi= arr.length-1;
        int n =6;

        //nwew way to find mid
        while(lo<=hi){
            int mid = lo+ (hi- lo)/2;

            if(mid == n/mid) System.out.println((int)mid);
            else if (mid>n/mid){
                hi = mid-1;
            }
            else lo = mid +1;

        }
        // initially we find mid directly
        int mid1 = (hi+lo)/2;
        // but it dosen't work with large number 
        

        int x = arr1.length;

        int arr1[] = {6,5,4,2,4,1};

        

        for(int i = 0 ; i<x;i++){
            for(int j = 0; j<x-1;j++){
                if(arr1[j]>arr1[j+1]){
                    if(arr1[i]<arr1[i+1]){
                        System.out.print("hello world");
                    }
                }
            }
        }
        for(int ele : arr1){
            System.out.print(ele+" ");

        System.out.println(lo);
        System.out.println(n);
        System.out.println(hi);

        int neg =0, pos= 0;
        int a=0;

        for(int i=0; i<arr.length; i++){
            if(arr[i]<0) neg++;
            else if(arr[i]==0) a++;
            else pos++;
        }
        if(pos>=neg){
            System.out.println(pos);
        }
        else System.out.println(neg);
        
        

        }
    }
}
