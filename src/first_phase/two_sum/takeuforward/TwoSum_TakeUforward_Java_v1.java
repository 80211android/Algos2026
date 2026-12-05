//package first_phase.two_sum.takeuforward;

public static class TwoSum_TakeUforward_Java_v1 {


    public int[] twoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length-1; i++) {

            for (int k = i + 1; k < nums.length; k++) {
                int sum = nums[i] + nums[k];
                if (sum == target) {
                    return new int[]{i, k};
                }
            }
        }
        return new int[]{0, 0};
    }
}

public static void main(String args[]) {

//    int[] arrays = {1, 3, 5, -7, 6, -3};
    int[] arrays = {1, 6, 2, 10, 3};

//    int target = 0;
    int target = 12;
//    TwoSum_TakeUforward_Java_v1 holder = new TwoSum_TakeUforward_Java_v1();
    int[] result = new TwoSum_TakeUforward_Java_v1().twoSum(arrays, target);
    System.out.println(" The target is: " + target + " And the indices are: " + result[0] + "  and " + result[1]);

}
