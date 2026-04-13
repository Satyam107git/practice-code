import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class SharedResource1 {
    private int data;
    private boolean hasData;

    public Queue<Integer> commonQueue;
    public int commonQueueMaxSize;

    public List<Integer> sourceList;
    public List<Integer> destinationQueue;

    public SharedResource1(List<Integer> sourceList, int size) {
        this.sourceList = sourceList;
        this.commonQueueMaxSize =  size;
        this.commonQueue = new LinkedList<>();
        this.destinationQueue = new LinkedList<>();
    }

    public synchronized void produce(int value) {
        while (commonQueue.size() == commonQueueMaxSize) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        commonQueue.add(value);
        System.out.println("Produced: Added " + value);
        System.out.println("Common queue size: "+ commonQueue.size());
        notify();
    }

    public synchronized int consume() {
        while (commonQueue.isEmpty()) {
            try{
                wait();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        int data=commonQueue.remove();
        destinationQueue.add(data);
        System.out.println("Consumed: Consumed " + data);
        System.out.println("Common queue size: "+ commonQueue.size());
        notify();
        return data;
    }
}

class Producer1 implements Runnable {
    private SharedResource1 resource;

    public Producer1(SharedResource1 resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        int sourceListSize = resource.sourceList.size();
        for (int i = 0; i < sourceListSize; i++) {
            resource.produce(resource.sourceList.get(i));
        }
    }
}

class Consumer1 implements Runnable {
    private SharedResource1 resource;

    public Consumer1(SharedResource1 resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        int sourceListSize = resource.sourceList.size();
        for (int i = 0; i < sourceListSize; i++) {
            int value=resource.consume();
        }
    }
}

public class DemoMain {
    public static void main(String[] args) throws InterruptedException {

        List<Integer> source = new ArrayList<>();
        for(int i = 0; i < 15; i++){
            source.add(i);
        }
        SharedResource1 resource = new SharedResource1(source,3);
        Thread producerThread = new Thread(new Producer1(resource));
        Thread consumerThread = new Thread(new Consumer1(resource));

        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();

        for(int i = 0; i < resource.destinationQueue.size(); i++){
            System.out.print(resource.destinationQueue.get(i) + " ");
        }
    }
}