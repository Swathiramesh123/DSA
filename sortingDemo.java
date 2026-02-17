import java.util.Arrays;

public class sortingDemo {
    static void main(String[] args) {
        int[] arr={2,3,1,9,8};

            for(int i=0;i<arr.length;i++) {
                for(int j=0;j<arr.length-1;j++) {//pass
                    if(arr[j]>arr[j+1]) {
                        int temp=arr[j];
                        arr[j]=arr[j+1];
                        arr[j+1]=temp;
                    }

                }
            }
        for (int num : arr) {
            System.out.print(num + " ");
        }

    }
}
