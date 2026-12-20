package Array;

import java.util.Arrays;

public class StableArrayPartition {
    public static int [] stablePartition(int [] arr){
        int [] result = new int [arr.length];
        int index=0;

        //add negative numbers
        for(int num:arr){
            if(num<0){
                result[index++] = num;
            }
        }
        //add zeros
        for(int num:arr){
            if(num==0){
                result[index++]= num;
            }
        }
        //add positive numbers
        for(int num:arr){
            if(num>0){
                result[index++] =num;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int [] arr = {3,-2,0,5,-7,0,8,-1,4};

        int [] result = stablePartition(arr);
        System.out.println(Arrays.toString(result));
    }
}
