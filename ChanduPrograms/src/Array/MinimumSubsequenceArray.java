package Array;

public class MinimumSubsequenceArray {
    public static void main(String[] args) {

        int[] arr ={7,2,1,1,6,5};
        int k=11;
         int sample = maxSubsequence(arr,k);

  System.out.println(sample);
        }

    public static int maxSubsequence(int[] nums, int k) {

        int start=0;
        int sum =0;
        int minLength = Integer.MAX_VALUE;

        for(int end=0;end<nums.length;end++) {
            sum = sum +nums[end];

            while(sum>= k && start<=end) {
                minLength = Math.min(minLength , (end-start)+1);

                sum = sum - nums[start++];
            }
        }
        return (minLength==Integer.MAX_VALUE)?0:minLength;
    }
}
