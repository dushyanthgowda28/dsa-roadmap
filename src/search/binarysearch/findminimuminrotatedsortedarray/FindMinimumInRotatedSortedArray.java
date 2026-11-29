package search.binarysearch.findminimuminrotatedsortedarray;

public class FindMinimumInRotatedSortedArray {

    public static int findMin(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {

                left = mid + 1;

            } else {

                right = mid;
            }
        }

        return nums[left];
    }

    public static void main(String[] args) {

        int[] nums = {4, 5, 6, 7, 0, 1, 2};

        System.out.println("Minimum " + findMin(nums));
    }
}


//Time	O(log n)	Search space is divided by 2 in every iteration
//Space	O(1)	Only three variables are used