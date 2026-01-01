public class Better {
    static  double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int n = n1 + n2;
        int left = 0;
        int right = 0;
        int ind2 = n/2;
        int ind1 = ind2 - 1;
        int ele1 = -1;
        int ele2 = -1;
        int cnt = 0;
        while(left < n1 && right < n2){
            if(nums1[left] <= nums2[right]){
                if(cnt == ind1)ele1 = nums1[left];
                if(cnt == ind2)ele2 = nums1[left];
                left++;
                cnt++;
            }
            else{
                if(cnt == ind1)ele1 = nums2[right];
                if(cnt == ind2)ele2 = nums2[right];
                right++;
                cnt++;
            }
        }
        while(left < n1){
            if(cnt == ind1)ele1 = nums1[left];
            if(cnt == ind2)ele2 = nums1[left];
            left++;
            cnt++;
        }
        while(right < n2){
            if(cnt == ind1)ele1 = nums2[right];
            if(cnt == ind2)ele2 = nums2[right];
            right++;
            cnt++;
        }
        if(n % 2 == 1)return (double)ele2;
        return (double)(ele1 + ele2)/(double)2;
    }
    public static void main(String[] args){
        int[] arr1 = {1,3};
        int[] arr2 = {2,4};
        double ans = findMedianSortedArrays(arr1, arr2);
        System.out.println(ans);
    }
}
