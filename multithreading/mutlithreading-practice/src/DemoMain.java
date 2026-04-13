public class DemoMain {
    public static void main(String[] args) {

        ThreadUsingExtendThread t1 = new ThreadUsingExtendThread();
        t1.start();

        Thread t2 = new Thread(new ThreadUsingImplementRunnable());
        t2.start();
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getState());
        System.out.println("Hello World 1");
    }
}


class ThreadUsingExtendThread extends Thread{
    public void run(){
        System.out.println("Hello World 2");
    }
}

class ThreadUsingImplementRunnable implements Runnable {
    public void run(){
        System.out.println("Hello World 3");

    }
}

