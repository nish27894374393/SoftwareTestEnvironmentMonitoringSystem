package DisplayPanels;

import Feeds.EnvironmentalSystem;
import Feeds.TemperatureFeed;

import javax.swing.*;

import java.awt.*;

import static java.lang.Math.abs;
import static java.lang.Math.round;

public class WardPanel  extends JPanel {
    public EnvironmentalSystem currEnv;
    private int wardID;
    private int idealTemp;
    private String dispStr;
    private String heatingStatus;
    private TemperatureFeed tempFeed;
    private float currTemp;
    private String wardName;
    private JLabel textLabel;

    public WardPanel(EnvironmentalSystem currEnv, int wardID,String wardName, int idealTemp){
        this.currEnv = currEnv;
        this.wardID = wardID;
        this.idealTemp = idealTemp;
        this.tempFeed = currEnv.getTempFeed();
        this.currTemp = tempFeed.getTemperature(wardID);
        this.wardName = wardName;

        currTemp = currTemp*10;
        currTemp = round(currTemp);
        currTemp = currTemp/10;

        if (currEnv.isHeatingOn(wardID)){
            heatingStatus = "ON";
        }
        else {
            heatingStatus = "OFF";
        }

        dispStr = "<html>Ward name is:" + wardName;
        dispStr += "<br>Current temperature is:" + currTemp;
        dispStr += "<br> Ideal temperature is:" + idealTemp;
        dispStr += "<br> Heating Status is:" + heatingStatus + "</html>";

        textLabel = new JLabel("Heating info");
        textLabel.setText(dispStr);
        this.add(textLabel);

        float tempDiff = abs(currTemp - idealTemp);
        if (tempDiff > 0.5){
            this.setBackground(Color.red);
        }
    }

    public void printStatus(){
        System.out.print(dispStr);
    }
}
