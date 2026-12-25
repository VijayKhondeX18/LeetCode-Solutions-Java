package Hard.Arrays;

public class medianofTwoSortedArr {
   public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length + nums2.length;
        int arr[] = new int[m];
        int s1=nums1.length ;
         int s2=nums2.length ;
        int k = 0;
        int i = 0;
        int j = 0;
        while (i < s1 && j <s2) {

            if (nums1[i] <= nums2[j]) {
                arr[k] = nums1[i];
                i++;

            } else {

                arr[k] = nums2[j];
                j++;

            }
            k++;

        }

        while (i <s1) {
            arr[k++] = nums1[i++];
        }
        while (j < s2) {
            arr[k++] = nums2[j++];
        }
        int idx = m / 2;
        if (m % 2 == 1) {

            return (double)arr[idx];
        } else {
            double res =(double) (arr[idx] + arr[idx - 1]) / 2;
            return res;
        }
    }
}
