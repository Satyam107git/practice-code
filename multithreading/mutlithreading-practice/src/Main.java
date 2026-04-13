//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        World we= new World();
//        Thread ts= new Thread(we);
        World we= new World();
        we.start();

        for(int i=1;i<1000;i++)
            System.out.println("first thread");
    }
}