package logger;

public class Logger {
    public static Logger logger;

    private Logger() {
    }

    public static Logger getInstance() {
        if (logger==null) {
            Logger.logger = new Logger();
        }
        return logger;
    }

    public void logMove(String message) {
        IO.println("[LOG] : " + message);
    }
}