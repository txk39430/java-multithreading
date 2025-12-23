public class MultiThreadThreadingThing {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            MultiThreadThreading myThing = new MultiThreadThreading(i);
            myThing.start();
        }

    }
}