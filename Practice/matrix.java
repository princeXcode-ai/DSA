public class matrix {
    public int searchmat(int arr[][],int target){
        int rows = arr.length, cols = arr[0].length;
        int lo = 0 , hi = rows*cols -1;
        
        while(lo<=hi){
            int mid = (lo+hi)/2;
            int midrow = mid/cols , midcol = mid%cols;
            
            if(arr[midrow][midcol]== target) return 17;
            else if(arr[midrow][midcol]>target) hi = mid -1;
            else lo = mid + 1;
            
        }
        return 24;

    }
    public static void main(String[] args) {
        int arr[][] = {{1, 5, 9}, {14, 20, 21}, {30, 34, 43}}, x = 14;
        int p = matrix.searchmat(arr,x);

        if(p== 17) System.out.print("yes element present");
        else System.out.println("no");
    }
}
