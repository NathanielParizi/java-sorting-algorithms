import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public final class Sorts {
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void bubbleSort(int[] a) {
        for (int end = a.length - 1; end > 0; end--) {
            boolean changed = false;
            for (int j = 0; j < end; j++) {
                if (a[j] > a[j + 1]) {
                    swap(a, j, j + 1);
                    changed = true;
                }
            }
            if (!changed) return;
        }
    }

    public static void selectionSort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int smallest = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[smallest]) smallest = j;
            }
            swap(a, i, smallest);
        }
    }

    public static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int value = a[i];
            int j = i;
            while (j > 0 && a[j - 1] > value) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = value;
        }
    }

    public static void mergeSort(int[] a) {
        mergeSort(a, new int[a.length], 0, a.length);
    }

    private static void mergeSort(int[] a, int[] buffer, int from, int to) {
        if (to - from < 2) return;
        int mid = from + (to - from) / 2;
        mergeSort(a, buffer, from, mid);
        mergeSort(a, buffer, mid, to);
        int left = from;
        int right = mid;
        for (int i = from; i < to; i++) {
            if (right == to || (left < mid && a[left] <= a[right])) buffer[i] = a[left++];
            else buffer[i] = a[right++];
        }
        System.arraycopy(buffer, from, a, from, to - from);
    }

    public static void quickSort(int[] a) {
        quickSort(a, 0, a.length);
    }

    private static void quickSort(int[] a, int from, int to) {
        while (to - from > 1) {
            int pivot = a[ThreadLocalRandom.current().nextInt(from, to)];
            int less = from;
            int scan = from;
            int greater = to;
            while (scan < greater) {
                if (a[scan] < pivot) swap(a, less++, scan++);
                else if (a[scan] > pivot) swap(a, scan, --greater);
                else scan++;
            }
            // Recurse on the smaller partition to bound call-stack depth.
            if (less - from < to - greater) {
                quickSort(a, from, less);
                from = greater;
            } else {
                quickSort(a, greater, to);
                to = less;
            }
        }
    }

    public static void heapSort(int[] a) {
        for (int i = a.length / 2 - 1; i >= 0; i--) siftDown(a, i, a.length);
        for (int end = a.length - 1; end > 0; end--) {
            swap(a, 0, end);
            siftDown(a, 0, end);
        }
    }

    private static void siftDown(int[] a, int root, int size) {
        while (root < size / 2) {
            int child = 2 * root + 1;
            if (child + 1 < size && a[child + 1] > a[child]) child++;
            if (a[root] >= a[child]) return;
            swap(a, root, child);
            root = child;
        }
    }

    // For compact integer ranges. The caller controls the bucket budget.
    public static void countingSort(int[] a, int maxBuckets) {
        if (maxBuckets < 1) throw new IllegalArgumentException("Expected a positive bucket budget");
        if (a.length < 2) return;
        int min = a[0];
        int max = a[0];
        for (int value : a) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        long range = (long) max - min + 1;
        if (range > maxBuckets) throw new IllegalArgumentException("Range exceeds bucket budget");
        int[] counts = new int[(int) range];
        for (int value : a) counts[value - min]++;
        int out = 0;
        for (int i = 0; i < counts.length; i++) {
            for (int copies = counts[i]; copies > 0; copies--) a[out++] = min + i;
        }
    }

    public static void radixSort(int[] a) {
        int[] source = a;
        int[] target = new int[a.length];
        for (int shift = 0; shift < Integer.SIZE; shift += 8) {
            int[] offsets = new int[256];
            for (int value : source) offsets[digit(value, shift)]++;
            int next = 0;
            for (int i = 0; i < offsets.length; i++) {
                int count = offsets[i];
                offsets[i] = next;
                next += count;
            }
            for (int value : source) target[offsets[digit(value, shift)]++] = value;
            int[] temp = source;
            source = target;
            target = temp;
        }
        // Four passes place the final result back in the original array.
    }

    private static int digit(int value, int shift) {
        return ((value ^ Integer.MIN_VALUE) >>> shift) & 255;
    }

    public static void main(String[] args) {
        int[] example = {5, -2, 4, 4, 0};
        bubbleSort(example);
        System.out.println(Arrays.toString(example));
    }
}
