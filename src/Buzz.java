import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Dictionary;
import java.util.Hashtable;

public class Buzz extends JFrame {

    private Dictionary<String, String> soundFileDictionary;
    private String sounds[];

    private JPanel contentPane;
    private JButton buzzButton;
    private JList soundList;

    public Buzz() {
        setTitle("Pias If-Schleifen Buzzer");
        setContentPane(contentPane);
        setSize(420, 380);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        soundFileDictionary = new Hashtable<>();

        sounds = new String[]{ "Buzzer","Joke Drums", "Funny Fail","Funny Fall Whistle","Sneeze","Falling Male",
                "Clown Horn", "Friendly Kiss", "Small Crowd Laugh", "Squeeky Toy", "Trombone Disappoint", "Piano Failure",
                "Crowd Laugh", "Sad Game Over", "Cartoon Laugh", "Toy Whistle", "Other Buzzer"};

        // Adding key-value pairs
        soundFileDictionary.put("Buzzer", "wav/mixkit-wrong-answer-bass-buzzer-948.wav");
        soundFileDictionary.put("Other Buzzer", "wav/mixkit-wrong-long-buzzer-954.wav");
        soundFileDictionary.put("Joke Drums", "wav/mixkit-drum-joke-accent-579.wav");
        soundFileDictionary.put("Funny Fail", "wav/mixkit-funny-fail-low-tone-2876.wav");
        soundFileDictionary.put("Sneeze", "wav/mixkit-cartoon-character-sneeze-2209.wav");
        soundFileDictionary.put("Trombone Disappoint", "wav/mixkit-trombone-disappoint-744.wav");
        soundFileDictionary.put("Small Crowd Laugh", "wav/mixkit-small-crowd-laugh-and-applause-422.wav");
        soundFileDictionary.put("Sad Game Over", "wav/mixkit-sad-game-over-trombone-471.wav");
        soundFileDictionary.put("Squeeky Toy", "wav/mixkit-funny-squeaky-toy-hits-2813.wav");
        soundFileDictionary.put("Funny Fail", "wav/mixkit-funny-fail-low-tone-2876.wav");
        soundFileDictionary.put("Falling Male", "wav/mixkit-falling-male-scream-391.wav");
        soundFileDictionary.put("Crowd Laugh", "wav/mixkit-crowd-laugh-424.wav");
        soundFileDictionary.put("Clown Horn", "wav/mixkit-clown-horn-at-circus-715.wav");
        soundFileDictionary.put("Toy Whistle", "wav/mixkit-cartoon-toy-whistle-616.wav");
        soundFileDictionary.put("Cartoon Laugh", "wav/mixkit-cartoon-laugh-voice-2882.wav");
        soundFileDictionary.put("Friendly Kiss", "wav/mixkit-cartoon-friendly-kiss-2194.wav");
        soundFileDictionary.put("Funny Fall Whistle", "wav/mixkit-cartoon-falling-whistle-395.wav");
        soundFileDictionary.put("Piano Failure", "wav/mixkit-cartoon-failure-piano-473.wav");
        soundFileDictionary.put("Snees", "wav/mixkit-cartoon-character-sneeze-2209.wav");

        try {
            soundList.setListData(sounds);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        soundList.setSelectedIndex(0);

        buzzButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buzzSound();
            }
        });
    }

    private void buzzSound() {

        String pathName = soundFileDictionary.get(sounds[soundList.getSelectedIndex()]);

        File lol = new File(pathName);

        try{
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(lol));
            clip.start();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
