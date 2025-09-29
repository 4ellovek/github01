public class Task11 {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int x = 9;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == x) {
                    System.out.println("Индексы: " + i + " и " + j);
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        if (!found) {
            System.out.println("Таких элементов нет");
        }
    }
}
