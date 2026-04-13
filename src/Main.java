import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.logging.ConsoleHandler;
import java.util.logging.Handler;
import java.util.logging.Logger;
import java.util.logging.Level;
import static java.util.concurrent.Executors.newFixedThreadPool;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static final Logger logger = Logger.getLogger(Main.class.getName());
    public static void main(String[] args) {
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.FINEST);
        for (Handler h : rootLogger.getHandlers()) {
            rootLogger.removeHandler(h);
        }
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.FINE);
        rootLogger.addHandler(consoleHandler);
        logger.info("Запуск программы");
        Random random = new Random();
        ExecutorService executorService = newFixedThreadPool(1);
        ConflictThread chiclen = new ConflictThread("курко крылко", random.nextInt(1, 100));
        ConflictThread ball = new ConflictThread("jaiko", random.nextInt(1, 100));
        logger.info("Создание потоков: курко крылко и jaiko");
        logger.info("Запуск потока: курко крылко");
        chiclen.start();
        logger.info("Запуск потока: jaiko");
        ball.start();
        logger.fine("Состояние после запуска: курко крылко активен = " + chiclen.isAlive());
        logger.fine("Состояние после запуска: jaiko активен = " + ball.isAlive());
        System.out.println("Курица активна: " + chiclen.isAlive());
        System.out.println("Яйцо активно: " + ball.isAlive());
        logger.info("Ожидание завершения обоих потоков...");
        ConflictThread.ConflictResults(chiclen, ball);
        logger.info("Оба потока завершены");
        logger.fine("Состояние после завершения: курко крылко активен = " + chiclen.isAlive());
        logger.fine("Состояние после завершения: jaiko активен = " + ball.isAlive());
        System.out.println("Курица активна: " + chiclen.isAlive());
        System.out.println("Яйцо активно: " + ball.isAlive());
        logger.info("Победитель: " + ConflictThread.getWinner());
        logger.info("Программа завершена");
        executorService.shutdown();
//        List<byte[]> list = new ArrayList<>();
//        while (true) {
//            list.add(new byte[1024 * 1024]); // Добавляем по 1 МБ, пока память не кончится
//        }
    }
}