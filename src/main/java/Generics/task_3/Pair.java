package Generics.task_3;

public class Pair<T,U> {
    //Создайте класс Pair, который может хранить два объекта разных типов.
    //Класс должен позволять получать и устанавливать каждый из этих объектов.
    private T name;
    private U age;

    public void setName(T name) {
        this.name = name;
    }
    public T getName() {
        return name;
    }
    public void setAge(U age) {
        this.age = age;
    }
    public U getAge() {
        return age;
    }

}
