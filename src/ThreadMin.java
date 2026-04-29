public class ThreadMin extends Thread{
    private final int startIndex;
    private final int finalIndex;
    private final ArrayClass arrayClass;

    public ThreadMin(int startIndex, int finalIndex, ArrayClass arrayClass) {
        this.startIndex = startIndex;
        this.finalIndex = finalIndex;
        this.arrayClass = arrayClass;
    }

    @Override
    public void run() {
        int minIndex = arrayClass.partMin(startIndex,finalIndex);
        arrayClass.changeMin(minIndex);
        arrayClass.addCountOfThreads();
    }
}
