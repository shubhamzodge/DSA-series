package Array;

public class Reverse {
    public static void main(String[] args) {
       int [] arr= {2,4,6,1,9,7};
       isReverse(arr);
       for(int num:arr){
           System.out.print(num+" ");
       }
    }
    public static void isReverse(int [] arr){
        int first = 0, last = arr.length-1;
        while(first<last){
            int temp = arr[first];
            arr[first]= arr[last];
            arr[last]= temp;
            first++;
            last--;
        }
    }
}