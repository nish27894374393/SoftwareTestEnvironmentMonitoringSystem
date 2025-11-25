import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
    public static MonitoringInterface monitors;
    public static void main(String[] args) {
        monitors = new MonitoringInterface();
        JFrame frame = new JFrame();
        frame.setSize(1000,600);
        JPanel displayPanel = monitors.getMonitorsDisplay() ;
        frame.getContentPane().add(displayPanel);
        frame.setVisible(true);
        final int[] currTime = {0};
        frame.addWindowListener((new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        }));
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.repaint();
                currTime[0] +=1;
                if (currTime[0] >29){
                    this.printConsoleLogs();
                    currTime[0] = 0;
                }
            }

            private void printConsoleLogs() {
                monitors.printConsole();
            }
        });
        timer.start();

    }

}
