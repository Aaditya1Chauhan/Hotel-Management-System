package hms;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileLogger {

    private static final String LOG_FILE = "hms_log.txt";

    // Writer — appends a log entry to the file
    public static void log(String message) {
        try {
            FileWriter fw = new FileWriter(LOG_FILE, true); // true = append mode
            BufferedWriter bw = new BufferedWriter(fw);

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            bw.write("[" + timestamp + "] " + message);
            bw.newLine();
            bw.close();
            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   
    }
