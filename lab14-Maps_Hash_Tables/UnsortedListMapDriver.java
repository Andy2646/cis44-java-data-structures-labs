public class UnsortedListMapDriver {
    public static void main(String[] args) {
        UnsortedListMap<Integer, String> map = new UnsortedListMap<>();

        System.out.println(map.put(5,"A"));
        System.out.println(map.put(7,"B"));
        System.out.println(map.put(2,"C"));
        System.out.println(map.put(2,"E"));

        System.out.println(map.get(7));
        
        System.out.println(map.remove(5));
    }
}
