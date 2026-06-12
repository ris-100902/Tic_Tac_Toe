package logger;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Logger {
    private static Logger logger;
    public static BlockingQueue<String>queue;

    private Logger() {
    }

    public static synchronized Logger getInstance() {
        if (logger==null) {
            logger = new Logger();
            queue = new LinkedBlockingQueue<>();
        }
        return logger;
    }

    public void logMove(String message) throws InterruptedException{
        queue.put(message);
    }
}