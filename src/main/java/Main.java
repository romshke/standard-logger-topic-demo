import java.io.IOException;
import java.util.logging.*;

public class Main {

    public static void main(String[] args) throws IOException {
        Logger logger = Logger.getLogger(Main.class.getName());
//        logger.log(Level.WARNING, "Hello " + logger.getName());
//        logger.severe("Severe Log");
//        logger.warning("Warning Log");
//        logger.info("Info Log");

//        Handler fileHandler = new FileHandler("default.log");
//        logger.addHandler(fileHandler);
//        fileHandler.setFormatter(new XMLFormatter());
//        logger.info("Info log message");

        Handler consoleHandler = new ConsoleHandler();
        logger.addHandler(consoleHandler);
        consoleHandler.setFormatter(new XMLFormatter());
        logger.info("Info log message");

        Filter filter = new FilterExample();
        logger.setFilter(filter);
        logger.severe("Severe Log");
        logger.info("Info Log");
        logger.warning("Warning Log");
    }
}
