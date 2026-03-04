package Generics.task_2;

public class Print {
    //Напишите дженерик метод printArray,
    // который принимает массив элементов любого типа и выводит каждый элемент массива на консоль.
    public static <T> void printArray(T[] elements) {
        for (T element : elements) {
            System.out.println(element);
        }
    }
}
