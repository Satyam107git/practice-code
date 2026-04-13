public class MyThread extends Thread{

    private Counter counter;

    public MyThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
//            System.out.println(currentThread().getName() + " Count: " +counter.getCount());
            counter.increment();
        }
    }


}
