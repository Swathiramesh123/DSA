public class Insertion {;
    public static void main(String[] args) {
        int[] arr={1,2,3,1,9,8};
        int n=arr.length;

        for(int i=1;i<n;i++) {//choose number


            for(int j=i;j>0;j--) { //checking and swapping
                if(arr[j]<arr[j-1]) {
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
                else
                    break;
    }
}
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }}
