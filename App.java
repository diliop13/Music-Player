import java.io.File;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class App {
    public static void main(String[] args) throws Exception {
        File file = new File("Adele - Hello.wav");
        Scanner scanner = new Scanner(System.in);
        String response="";
        AudioInputStream audioStream= AudioSystem.getAudioInputStream(file);
        Clip clip =AudioSystem.getClip();
        clip.open(audioStream);
       
        while (!response.equals("Q")) {
        System.out.println("P= play || S = stop || R= reset || Q= quit");
        System.out.print("What do you want to do?");
        response=scanner.next();
        response=response.toUpperCase();
            
        switch (response) {
            case "P":
            
                clip.start();
                break;
        
            case "S":
                clip.stop();
                break;
            case "R":
                clip.setMicrosecondPosition(0);
                break;    
            case "Q":
                clip.close();
                break;
        
            default:
                System.out.println("This is not a valid option");
                break;
        }

        
    }

    }
}
