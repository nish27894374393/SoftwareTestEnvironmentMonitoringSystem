import DisplayPanels.AirPollutionPanel;
import DisplayPanels.AllWardsPanel;
import DisplayPanels.HumidityPanel;
import Feeds.EnvironmentalSystem;
import javax.swing.*;
import java.awt.*;

public class MonitoringInterface{
    public JPanel mainDisplayPanel;
    public EnvironmentalSystem currEnv;
    private AllWardsPanel currWardsTempPanel;
    private HumidityPanel currHumidityPanel;
    private AirPollutionPanel currPollutionPanel;

    public MonitoringInterface(){
        this.mainDisplayPanel = new JPanel();
        this.currEnv = new EnvironmentalSystem();
        this.currWardsTempPanel = new AllWardsPanel(currEnv);
        this.currHumidityPanel = new HumidityPanel(currEnv);
        this.currPollutionPanel = new AirPollutionPanel(currEnv);

        mainDisplayPanel.setLayout(new GridLayout(3,1));
        mainDisplayPanel.add(currWardsTempPanel);
        mainDisplayPanel.add(currHumidityPanel);
        mainDisplayPanel.add(currPollutionPanel);
    }

    public void printConsole(){
        System.out.println("Printing system logs");
        currWardsTempPanel.printStatus();
        currHumidityPanel.printStatus();
        currPollutionPanel.printStatus();
        String ultrasoundStatus = currEnv.getUltrasoundScannerStatus();
        String ctStatus = currEnv.getCTScannerStatus();
        System.out.println("Ultrasound status is: "+ultrasoundStatus);
        System.out.println("CT scanner status is: "+ ctStatus);

    }
    public JPanel getMonitorsDisplay(){
        return mainDisplayPanel;
    }
}
