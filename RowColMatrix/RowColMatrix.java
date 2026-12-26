
import java.util.Arrays;

public class RowColMatrix {
    public static void main(String[] args){
 int[][] arr= {
{10,20,30,40},
 {15,25,35,45},
 {27,29,37,48},
 {32,33,39,50}
 };
    
  
  int target=37;

  System.out.println(Arrays.toString(search(arr,target)));

    }

static int[] search(int[][] matrix,int target){

   int row=0;
   int col=matrix.length-1;

   while(row<matrix.length && col>=0){
    if(matrix[row][col]==target){
        return new int[]{row,col};
    }
    if(matrix[row][col]<target){
        row++;
    }
    else{
        col--;
    }
   }
   return new int[]{-1,-1};
}
}