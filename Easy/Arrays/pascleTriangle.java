import java.util.ArrayList;
import java.util.List;

public class pascleTriangle {
  public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            ans.add(getRow(i));
        }
        return ans;
    }

    public List<Integer> getRow(int rowIndex) {
        List<Integer> list = new ArrayList<>();

        int ansRowlength = rowIndex + 1;
        long ans = 1;
        list.add((int) ans);
        for (int i = 1; i < ansRowlength; i++) {
            ans = ans * (ansRowlength - i);
            ans = ans / i;
            list.add((int) ans);
        }

        return list;
    }
}
