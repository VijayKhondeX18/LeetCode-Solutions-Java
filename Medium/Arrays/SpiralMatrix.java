package Medium.Arrays;
import java.util.*;
public class SpiralMatrix {
  
  public List<Integer> spiralOrder(int[][] matrix) {
    List<Integer> result = new ArrayList<>();

        int rowstart = 0;
        int colstart = 0;
        int rowend = matrix.length - 1;
        int colend = matrix[0].length - 1;
        while (colstart <= colend && rowstart <= rowend) {

            for (int col = colstart; col <= colend; col++) {
                result.add(matrix[rowstart][col]);
              }
              rowstart++;

              for (int row = rowstart; row <= rowend; row++) {
                result.add(matrix[row][colend]);
            }
            colend--;
            if (rowstart <= rowend) {
                for (int col = colend; col >= colstart; col--) {
                    result.add(matrix[rowend][col]);
                }
                rowend--;
            }
            if (colstart <= colend){
            for (int row = rowend; row >= rowstart; row--) {
              result.add(matrix[row][colstart]);
            }
            colstart++;
            }
          }
          return result;
        }
        
      } 