public class MyThread extends Thread{

//    Thread mainThread ;
//    public MyThread(Thread mainThread) {
//        this.mainThread = mainThread;
//    }

    public MyThread(String name){
        super(name);
    }

    @Override
    public void run() {
        int cnt1=0;
        for (int i = 1; i < 50; i++)
            System.out.println("2. First thread status: "
//                    + mainThread.getState()
                    + " RUNNING"+ (++cnt1) +
                    " Second thread status: " + Thread.currentThread().getState() + " " +currentThread().getName());
//        try {
//            Thread.sleep(100);
//        } catch (InterruptedException e) {
//            System.out.println(e);
//        }
    }


    public static void main(String[] args) throws InterruptedException {
        Thread mainThread = Thread.currentThread();
        MyThread t1 = new MyThread("my second thread");

        for (int i = 1; i < 15; i++)
            System.out.println(t1.getState());

        t1.start();

        int cnt=0;
        for (int i = 1; i < 50; i++){
            System.out.println("1. first thread status: " + currentThread().getState() +  " Second thread status" + t1.getState()+ "yoo" + (++cnt) );

        }


//        Thread.sleep(100);
//        System.out.println(t1.getState());
//        t1.join();
//        System.out.println(t1.getState());

    }


}
