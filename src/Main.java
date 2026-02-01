import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        // Java Alarm Clock Program

        // Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Formatter that defines how the time should be written (HH:mm:ss)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Variable to store the alarm time (initially empty)
        LocalTime alarmTime = null;

        // Path to the sound file that will play when the alarm goes off
        String filePath = "Purple Desire - The Grey Room _ Clark Sims.wav";

        // Keep asking the user for time until a valid time is entered
        while (alarmTime == null){

            try {
                // Ask the user to enter the alarm time
                System.out.print("Enter an alarm time (HH:MM:SS): ");
                String inputTime = scanner.nextLine();

                // Convert the input string into a LocalTime object
                alarmTime = LocalTime.parse(inputTime, formatter);

                // Display confirmation message
                System.out.println("Alarm set for " + alarmTime);

            } catch (DateTimeParseException e){
                // Runs if the user enters time in the wrong format
                System.out.println("Invalid format. Please use HH:MM:SS.");
            }
        }

        // Create an AlarmClock object and pass alarm time, sound file, and scanner
        AlarmClock alarmClock = new AlarmClock(alarmTime, filePath, scanner);

        // Create a new thread to run the alarm clock in the background
        Thread alarmThread = new Thread(alarmClock);

        // Start the alarm thread
        alarmThread.start();
    }
}
