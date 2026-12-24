import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
   public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int s : nums) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        int res = -1;
     
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > nums.length/2) {
              return entry.getKey() ;
            }
        }
        return res;
    }
}
