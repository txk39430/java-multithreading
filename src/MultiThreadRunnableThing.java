public class MultiThreadRunnableThing {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            MultiThreadRunnable myThing = new MultiThreadRunnable(i);
            Thread runnableThread = new Thread(myThing);
            runnableThread.start();
        }

    }
}
