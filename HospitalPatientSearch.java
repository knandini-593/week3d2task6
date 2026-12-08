class HospitalPatientSearch {
    public static void main(String[] args) {
        int[] ids = {101, 105, 110, 115, 120, 125};
        int search = 115;

        int low = 0;
        int high = ids.length - 1;
        int found = -1;

        
        while (low <= high) {
            int mid = (low + high) / 2;

            if (ids[mid] == search) {
                found = mid;
                break;
            } else if (search < ids[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        if (found != -1) {
            System.out.println("Patient ID found");
            System.out.println("Index: " + found);
        } else {
            System.out.println("Patient ID not found");
        }
    }
}