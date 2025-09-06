import java.io.*;
import java.util.Random;

public class PipeExample {
    public static void main(String[] args) throws IOException {
        // Step 1: Create PipedOutputStream and PipedInputStream
        PipedOutputStream outputStream = new PipedOutputStream();
        PipedInputStream inputStream = new PipedInputStream(outputStream);

        // Step 2: Create a thread to simulate the first program writing to the output stream
        Thread writerThread = new Thread(() -> {
            try (PrintWriter writer = new PrintWriter(outputStream)) {
                System.out.println("Generating 1000000 random numbers between 100 and 200");
                int N=Integer.parseInt(args[0]);
                double lo=Double.parseDouble(args[1]);
                double hi=Double.parseDouble(args[2]);
                Random random=new Random();
                for(int i=0;i<N;i++){
                    double x= lo+(hi-lo)*random.nextDouble();
                    writer.write(String.format("%.2f\n",x));
                }
            }
        }
        );

        // Step 3: Create a thread to simulate the second program reading from the input stream
        Thread readerThread = new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                String line;
                double sum=0;
                int length=0;
                System.out.println("Printing an average of the above generated random numbers which is ");
                while ((line = reader.readLine()) != null) {
                    sum+=Double.parseDouble(line);
                    length++;
                }
                System.out.print(sum/length);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // Step 4: Start both threads
        writerThread.start();
        readerThread.start();

        // Step 5: Join both threads to ensure the program ends after both threads are done
        try {
            writerThread.join();
            readerThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
