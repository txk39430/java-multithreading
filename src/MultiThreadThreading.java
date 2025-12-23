public class MultiThreadThreading extends Thread{
    private int threadNumber;
    MultiThreadThreading(int threadNumber){
        this.threadNumber=threadNumber;
    }
    @Override
    public void run(){
        for( int i=0;i<5;i++){
            System.out.println(i+"from thread"+ threadNumber);
        }
    }
}
