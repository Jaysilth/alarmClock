import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Optional;
import java.util.Scanner;

public class AlarmClock implements Runnable {

    // Stores the time when the alarm should ring
    private final LocalTime alarmTime;

    // Stores the path to the sound file
    private final String filePath;

    // Scanner to read user input (used to stop the alarm)
    private final Scanner scanner;

    // Constructor to initialize alarm time, sound file, and scanner
    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner){
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }

    // This method runs when the thread starts
    @Override
    public void run(){

        // Keep checking the current time until it reaches the alarm time
        while (LocalTime.now().isBefore(alarmTime)){
            try {
                // Pause the thread for 1 second (1000 milliseconds)
                Thread.sleep(1000);

                // Get the current time
                LocalTime now = LocalTime.now();

                // Display the current time in HH:MM:SS format (updates on the same line)
                System.out.printf("\r%02d:%02d:%02d",
                        now.getHour(),
                        now.getMinute(),
                        now.getSecond());

            } catch (InterruptedException e) {
                // Runs if the thread is interrupted
                System.out.println("Thread was interrupted");
            }
        }

        // This runs when the alarm time is reached
        System.out.println("\nAlarm ringing!");

        // Play the alarm sound
        playSound(filePath);
    }

    // Method that plays the alarm sound file
    private void playSound(String filePath){

        // Create a File object from the file path
        File audiofile = new File(filePath);

        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(audiofile)) {

            // Get a Clip object to play the sound
            Clip clip = AudioSystem.getClip();

            // Load the audio into the clip
            clip.open(audioStream);

            // Start playing the sound
            clip.start();

            // Ask the user to press Enter to stop the alarm
            System.out.print("Press *Enter key* to stop the alarm: ");
            scanner.nextLine();

            // Stop the sound when Enter is pressed
            clip.stop();

            // Close the scanner
            scanner.close();

        } catch (UnsupportedAudioFileException e){
            // Runs if the audio format is not supported
            System.out.println("Audio file format not supported");

        } catch (LineUnavailableException e) {
            // Runs if the audio line is unavailable
            System.out.println("Audio unavailable");

        } catch (IOException e){
            // Runs if there is an error reading the file
            System.out.println("Error reading file");
        }
    }
}
