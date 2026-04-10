public class Pair<K, V> {

    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public void setValue(V value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }

    public static void main(String[] args) {

        Pair<String, Integer> p1 = new Pair<>("Age", 20);
        System.out.println(p1);

        Pair<Integer, Double> p2 = new Pair<>(1, 99.5);
        System.out.println(p2);

        Pair<String, String> p3 = new Pair<>("Country", "Azerbaijan");
        System.out.println(p3);
    }
}