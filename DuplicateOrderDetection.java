import java.util.HashSet;

class DuplicateOrderDetection {
    public static void main(String[] args) {
        int[] orders = {101, 102, 103, 104, 102, 105, 103, 106};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < orders.length; i++) {
            if (seen.contains(orders[i])) {
                duplicates.add(orders[i]);
            } else {
                seen.add(orders[i]);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate order IDs");
        } else {
            System.out.println("Duplicate order IDs:");
            for (int id : duplicates) {
                System.out.println(id);
            }
        }
    }
}