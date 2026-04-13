import java.util.logging.Level;
import java.util.logging.Logger;

public class ConflictThread extends Thread {
    private static final Logger logger = Logger.getLogger(ConflictThread.class.getName());
    public String nameConflictThread;
    public int iterations;
    public static String winner = "";
    ConflictThread(String nameConflictThread, int iterations){
        this.nameConflictThread = nameConflictThread;
        this.iterations = iterations;
    }
    public void run(){
        logger.info("Поток  запущен");
        for (int i = 0; i < iterations; i++) {
            winner = this.nameConflictThread;
            System.out.println(this.nameConflictThread + " " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                logger.log(Level.SEVERE,"Поток прерван");
            }
        }
        logger.info("Главный поток завершен");
        System.out.println("Главный поток завершен");
    }
    public static String getWinner(){
        return winner;
    }

    public static void ConflictResults(ConflictThread chiclen, ConflictThread ball){
        logger.info("Начало ожидания завершения потоков");
        try {
            logger.fine("Ожидание завершения: курко крылко");
            chiclen.join();
            logger.fine("Поток курко крылко завершен");

            logger.fine("Ожидание завершения: jaiko");
            ball.join();
            logger.fine("Поток jaiko завершен");
            String winner = getWinner();
            if (!winner.isEmpty()) {
                if (winner.equals("курко крылко")) {
                    logger.info("Спор завершен. Победило курко крылко");
                    System.out.println("Спор завершен. Победило курко крылко");
                } else {
                    logger.info("Спор завершен. Победило jaiko");
                    System.out.println("Спор завершен. Победило jaiko");
                }
            } else {
                logger.info("Победила дружба");
                System.out.println("Победила дружба");
            }
        }
        catch (InterruptedException e) {
            logger.log(Level.SEVERE, "Ожидание потоков прервано", e);
            System.out.println("Ожидание потоков прервано");
            Thread.currentThread().interrupt();
        }
    }
}
