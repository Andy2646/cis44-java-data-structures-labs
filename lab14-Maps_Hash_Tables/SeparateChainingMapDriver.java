public class SeparateChainingMapDriver {
    public static void main(String[] args) {
        SeparateChainingMap<String, Integer> map = new SeparateChainingMap<>();

//        String s1 = "Fries"; // 2
//        String s2 = "Banana"; // 2
//        String s3 = "Berry"; // 3
//        String s4 = "Apple"; // 4
//        String s5 = "Burger"; // 8
//        String s6 = "Cereal"; // 0
//        String s7 = "Nuts"; // 2

        // Insertion (All should print null)
        System.out.println("Inserting Keys");
        System.out.println(map.put("Fries", 10));
        System.out.println(map.put("Berry", 9));
        System.out.println(map.put("Apple", 8));
        System.out.println(map.put("Banana", 5)); // Same bucket as fries
        System.out.println(map.put("Burger", 1));
        System.out.println(map.put("Cereal", 2));
        System.out.println(map.put("Nuts", 55)); // Same bucket as fries and banana

        // Getting values by key
        System.out.println("Getting Keys");
        System.out.println(map.get("Fries"));
        System.out.println(map.get("Burger"));
        System.out.println(map.get("Nuts"));

        //Replacing values by keys
        System.out.println("Replacing Keys");
        System.out.println(map.put("Fries", 100));
        System.out.println(map.get("Fries"));
        System.out.println(map.put("Apple", 7));
        System.out.println(map.put("Banana", 4));

        //Removing key
        System.out.println("Removing Keys");
        System.out.println(map.remove("Cereal"));
        System.out.println(map.remove("Burger"));
        System.out.println(map.remove("Nuts"));

        //Verification
        System.out.println("Check");
        System.out.println(map.get("Burger"));
        System.out.println(map.remove("Nuts"));
    }
}
