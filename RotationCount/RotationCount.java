public class RotationCount {
    public static void main(String[] args) {
        int[] arr = {15, 18, 2, 3, 6, 12};
        System.out.println(countRotations(arr));
    }


    static int countRotations(int[] arr){
        int pivot=findPivot(arr);
        return pivot+1;
    }

    static int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Case 1
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }

            // Case 2
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }

            // Case 3
            if (arr[mid] <= arr[start]) {
                end = mid - 1;
            }

            // Case 4
            else {
                start = mid + 1;
            }
        }

        return -1;
    }
}