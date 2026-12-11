public class Rev_selection {
    public static void main(String[] args) {
        int arr[] = {8,4,1,9,-3,6,5};
        int n = arr.length-1;

        for (int i= 0; i<(arr.length-1)-i;i++) {
            int max =Integer.MIN_VALUE;
            int mxdx= -1;

            for(int j =0;j<n-i; j++){  
                if(arr[j]>max){
                    max = arr[j];
                    mxdx = j;
                }
            }
            int temp = arr[n-i];
            arr[n-i] = arr[mxdx];
            arr[mxdx] = temp;
        }
        print(arr);

    }
    public static void print(int arr[]){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
