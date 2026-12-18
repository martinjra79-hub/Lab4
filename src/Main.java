public class Main {
    public static void main(String[] args) {
        HealthRecord a = new HealthRecord(170);
        HealthRecord b = new HealthRecord(180);
        HealthRecord c = new HealthRecord(10);  // invalid -> 165
        System.out.println(HealthRecord.getClassDetails());

//        int x = Integer.MAX_VALUE;
//        System.out.println(x);
//        System.out.println(x+1);


        // Create and test student records
//        System.out.println(HealthRecord.getTallestHeight());
//        System.out.println(HealthRecord.getShortestHeight());

        HealthRecord student1 = new HealthRecord(120);
//        System.out.println(HealthRecord.getTallestHeight());
//        System.out.println(HealthRecord.getShortestHeight());

        HealthRecord student2 = new HealthRecord(55);
//        System.out.println(HealthRecord.getTallestHeight());
//        System.out.println(HealthRecord.getShortestHeight());

        HealthRecord student3 = new HealthRecord(280);
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());

//         Display individual records
        System.out.println(student1.getDetails()); // Expected: 120
        System.out.println(student2.getDetails()); // Expected: 55
        System.out.println(student3.getDetails()); // Expected: 165 (default, as 280 is invalid)
//
        // Display class statistics
//        System.out.println(HealthRecord.getClassDetails()); // Expected: tallest=120, shortest=55
    }
}