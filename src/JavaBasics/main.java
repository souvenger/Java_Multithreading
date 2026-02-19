package JavaBasics;

import java.util.Arrays;

public class main {
    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,3};
        int[] arr1=arr.clone(); //initialized with all 0
        arr1[0]=4;
//        arr[0]=9;
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr1));

        int[][] grid=new int[3][3];
//        grid[0]=arr.clone();
//        grid[1]=arr1.clone();
        System.out.println((grid));

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < grid.length; i++) {
                    for (int j = 0; j < grid[i].length; j++) {}
                }
            }
        };

        String str= "hello";
        String str2= " World";
        String str3= str+str2;
        System.out.println(str3);
        System.out.println(str.charAt(0));
        System.out.println(str.substring(1,3));
        System.out.println(str.contains("elo"));
    }
}
