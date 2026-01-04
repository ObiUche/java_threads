import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class StringProcessor extends Thread {

    final Scanner scanner = new Scanner(System.in); // use it to read string from the standard input

    @Override
    public void run() {
        // implement this method
        List<String> array = new ArrayList<>();
        boolean finished = false;
        while(!finished){
            String word = scanner.nextLine();
            String uppercase = word.toUpperCase();
            if (word.equals(uppercase)){
                for(String i : array){
                    System.out.println(i);
                }
                System.out.println("FINISHED");
                finished = true;
            } else {
                array.add(uppercase);
            }
        }
    }

    public static void main(String[] args) {
        Thread ts = new StringProcessor();
        ts.start();
    }
}