
class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        List<Integer> result = new ArrayList<>();

        int n = arr.length;

        for (int curr = n; curr > 1; curr--) {

            // Find the position of the current maximum
            int maxIndex = 0;

            for (int i = 0; i < curr; i++) {
                if (arr[i] > arr[maxIndex]) {
                    maxIndex = i;
                }
            }

            // If maximum is already in correct position
            if (maxIndex == curr - 1) {
                continue;
            }

            // Bring maximum element to the beginning
            if (maxIndex != 0) {
                reverse(arr, maxIndex);
                result.add(maxIndex + 1);
            }

            // Move maximum element to its correct position
            reverse(arr, curr - 1);
            result.add(curr);
        }

        return result;
    }

    private void reverse(int[] arr, int k) {
        int left = 0;
        int right = k;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
