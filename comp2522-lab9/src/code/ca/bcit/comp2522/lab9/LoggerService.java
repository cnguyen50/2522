package ca.bcit.comp2522.lab9;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Opens and writes session log.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public final class LoggerService
{
    private static final String LOGS_FOLDER_NAME       = "logs";
    private static final String MODE_NAME              = "COUNTRY";
    private static final String DATE_PATTERN           = "yyyy-MM-dd_HH-mm-ss";
    private static final String LINE_TIMESTAMP_PATTERN = "yyyy-MM-dd HH:mm:ss";

    private final Path           logsDirectoryPath;
    private final Path           logFilePath;
    private final BufferedWriter writer;

    /**
     * Creates the session log file.
     *
     * @throws IOException if writer cannot be created
     */
    public LoggerService() throws IOException
    {
        final Path              dir;
        final LocalDateTime     now;
        final DateTimeFormatter filenameFormatter;
        final String            timestamp;
        final String            fileName;

        dir = Paths.get("data", LOGS_FOLDER_NAME);
        logsDirectoryPath = dir;
        Files.createDirectories(logsDirectoryPath);

        now = LocalDateTime.now();
        filenameFormatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
        timestamp = now.format(filenameFormatter);

        fileName = timestamp + "_" + MODE_NAME + ".txt";
        logFilePath = logsDirectoryPath.resolve(fileName);

        writer = Files.newBufferedWriter(logFilePath);
    }

    /**
     * Writes one log entry.
     *
     * @param guess  the user's guess
     * @param result the result of that guess
     */
    public void log(final String guess, final String result)
    {
        final LocalDateTime     now;
        final DateTimeFormatter formatter;
        final String            timestamp;
        final String            line;

        now = LocalDateTime.now();
        formatter = DateTimeFormatter.ofPattern(LINE_TIMESTAMP_PATTERN);
        timestamp = now.format(formatter);

        line = timestamp + ", " + guess + ", " + result;

        try
        {
            writer.write(line);
            writer.newLine();
            writer.flush();
        }
        catch(final IOException e)
        {
            e.printStackTrace();
        }
    }

    /**
     * Closes the log file writer.
     */
    public void close()
    {
        try
        {
            writer.close();
        }
        catch(final IOException e)
        {
            e.printStackTrace();
        }
    }
}
