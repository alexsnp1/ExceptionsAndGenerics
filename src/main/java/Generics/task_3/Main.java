package Generics.task_3;

public class Main {
    public static void main(String[] args) {
        Pair<String, Integer> pair = new Pair<>();
        pair.setName("Alex");
        System.out.println(pair.getName());
        pair.setAge(20);
        System.out.println(pair.getAge());
    }
}
