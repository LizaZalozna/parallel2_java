import java.util.Random;

public class ArrayClass {
    public final int[] array;
    private final int numberOfThreads;
    private final int count;

    public ArrayClass(int numberOfThreads, int count) {
        this.numberOfThreads = numberOfThreads;
        this.count = count;
        this.array = new int[count];
        generateArray();
    }

    public void generateArray() {
        for (int i = 0; i < array.length; i++){
            array[i] = i;
        }

        Random random = new Random();
        int index = random.nextInt(array.length);
        array[index] = -(random.nextInt(100));
    }

    public int threadMin(){
        ThreadMin[] threadMins = new ThreadMin[numberOfThreads];
        for (int i = 0; i < numberOfThreads; i++)
        {
            int start = i * (count/numberOfThreads);
            int end = i == numberOfThreads - 1 ? count : (i + 1) * (count / numberOfThreads);
            threadMins[i] = new ThreadMin(start, end, this);
            threadMins[i].start();
        }

        return getMin();
    }

    private int countOfThreads = 0;

    synchronized public void addCountOfThreads(){
        countOfThreads++;
        notify();
    }

    private int getCountOfThreads() {
        return countOfThreads;
    }

    public int partMin(int startIndex, int finalIndex)
    {
        int minIndex = startIndex;
        for (int i = startIndex; i < finalIndex; i++)
        {
            if (array[minIndex] > array[i])
            {
                minIndex = i;
            }
        }
        return minIndex;
    }

    private int minIndex = -1;

    synchronized private int getMin() {
        while (getCountOfThreads() < numberOfThreads){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return minIndex;
    }

    synchronized public void changeMin(int index){
        if (minIndex == -1 || array[index] < array[minIndex])
        {
            minIndex = index;
        }
    }
}
