import java.util.ArrayList;
import java.util.List;

public class pascleTriangle2 {
   public List<Integer> getRow(int rowIndex) {
        List<Integer> list = new ArrayList<>();

        int ansRowlength = rowIndex + 1;
        long ans = 1;
        list.add((int)ans);
        for (int i = 1; i < ansRowlength ; i++) {
            ans = ans * (ansRowlength - i);
            ans=ans/i ;
            list.add((int)ans);
        }
      
        return list;
    }
}
