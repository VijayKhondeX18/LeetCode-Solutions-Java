public class mergeSortedArr {
   public void merge(int[] nums1, int m, int[] nums2, int n) {

        int size = m + n;
        int mergedarr[] = new int[size];

        int i = 0;
        int j = 0;
        int k = 0;
        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                mergedarr[k++] = nums1[i++];
            } else {
                mergedarr[k++] = nums2[j++];
            }
        }
        while (i < m) {
            mergedarr[k++] = nums1[i++];
        }
        while (j < n) {
            mergedarr[k++] = nums2[j++];
        }
        for (int x = 0; x < size; x++) {
            nums1[x] = mergedarr[x];
        }

    }
}
