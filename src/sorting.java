import java.util.Scanner;
import java.util.Random;
public class sorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        System.out.println("This is a program to sort an array");
        System.out.print("Enter the number you want the array size to be:");
        int size = sc.nextInt();
        int [] mat = new int[size];
        //loop to take the input from the user side for the array
        for (int i = 1;i<=size;i++){

            mat [i-1]= rd.nextInt(1,10);


        }
        System.out.print("The entered array was:");
        for (int f= 0;f<size;f++){
            System.out.print(mat[f] + ", "   );

        }
        System.out.println();
        //the actual loop to sort the array
        int x;
        int i,j;
        for (i=0;i<size;i++){
            for (j=i;j<size;j++){
                x=mat[i];
                if (x>mat[j]){
                    mat [i] = mat[j];
                    mat [j] = x;
                }
            }

        }
        System.out.print("The sorted array is:");
       //to print the sorted matrix😏😏😏😏😏
        for (int k = 0;k<size;k++){
            System.out.print(mat[k] + ", "   );

        }
        System.out.print("<---- Jalwa to dekho bhai ka kuch to baat hai🥱🥱😏😏😏" );

    }
}