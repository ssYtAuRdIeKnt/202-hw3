public final class BubbleSort {
  private BubbleSort() {}

  public static void sort(int[] a) {
    if (a == null || a.length < 2) return;

    for (int i = 0; i < a.length - 1; i++) {
      boolean swapped = false;
      for (int j = 0; j < a.length - 1 - i; j++) {
        if (a[j] > a[j + 1]) {
          int tmp = a[j];
          a[j] = a[j + 1];
          a[j + 1] = tmp;
          swapped = true;
        }
      }
      if (!swapped) break;
    }
  }
}