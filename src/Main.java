
public class Main {
    public static void main(String[] args) {
        int count = 100000000;
        int numberOfThreads = 100;
        ArrayClass arrayClass = new ArrayClass(numberOfThreads, count);

        int index = arrayClass.partMin(0, count);
        System.out.println("Мінімальний елемент (1 потік): " + arrayClass.array[index]);
        System.out.println("Його індекс: " + index);

        int index1 = arrayClass.threadMin();
        System.out.println("Мінімальний елемент: (потоки)" + arrayClass.array[index1]);
        System.out.println("Його індекс: " + index1);
    }
}