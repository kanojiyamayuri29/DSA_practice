public class CircularArrayLoop {

    public static boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) continue;

            int slow = i, fast = i;
            boolean forward = nums[i] > 0;

            while (true) {
                slow = getNext(nums, slow, forward);
                fast = getNext(nums, fast, forward);
                if (fast != -1) {
                    fast = getNext(nums, fast, forward);
                }

                if (slow == -1 || fast == -1 || slow == fast) break;
            }

            if (slow != -1 && slow == fast) return true;

            // mark visited
            int index = i;
            int val = nums[i];
            while (nums[index] * val > 0) {
                int next = (index + nums[index] % n + n) % n;
                nums[index] = 0;
                index = next;
            }
        }

        return false;
    }

    private static int getNext(int[] nums, int i, boolean forward) {
        boolean direction = nums[i] > 0;
        if (direction != forward) return -1;

        int n = nums.length;
        int next = (i + nums[i] % n + n) % n;

        if (next == i) return -1; // single element loop

        return next;
    }

    public static void main(String[] args) {
        int[] nums = {2, -1, 1, 2, 2};
        System.out.println(circularArrayLoop(nums)); // true
    }
}
