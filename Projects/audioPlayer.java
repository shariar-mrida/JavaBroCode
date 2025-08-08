import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class audioPlayer {
    public static void main(String[] args){
        String filePath = "music.wav";//use absolute file path for safety
        File file = new File(filePath);
        try(Scanner scanner = new Scanner(System.in);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            String response="";
            while(!response.equals("Q")){
                System.out.println("P = play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter you choice : ");
                response = scanner.next().toUpperCase();
                switch(response){
                    case "P" ->  clip.start();
                    case "S" ->  clip.stop();
                    case "R" ->  clip.setMicrosecondPosition(0);
                    case "Q" ->  clip.close();
                    default -> System.out.println("Invalid Input!");
                }
            }
        }catch(FileNotFoundException e){
            System.out.println("Could not locate the file!");
        }catch(LineUnavailableException e){
            System.out.println("Unable to access audio resourse!");
        }catch (UnsupportedAudioFileException e){
            System.out.println("Audio file is not supported");
        }catch (IOException e) {
            System.out.println("Error");
        }finally{
            System.out.println("Bye!");
        }
    }
}
