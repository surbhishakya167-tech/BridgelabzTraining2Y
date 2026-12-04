public class CircularTour {
    static int findStart(int[] petrol, int[] distance) {
        if (petrol.length != distance.length || petrol.length == 0) return -1;

        int start = 0;
        int balance = 0;
        int total = 0;

        for (int i = 0; i < petrol.length; i++) {
            int difference = petrol[i] - distance[i];
            balance += difference;
            total += difference;

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }
        return total >= 0 ? start % petrol.length : -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println(findStart(petrol, distance));
    }
}
