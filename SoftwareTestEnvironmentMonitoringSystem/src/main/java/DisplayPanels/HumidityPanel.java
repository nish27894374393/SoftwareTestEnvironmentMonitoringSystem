package DisplayPanels;
import Feeds.EnvironmentalSystem;
import Feeds.HumidityFeed;

import javax.swing.*;
import java.awt.*;

public class HumidityPanel extends JPanel {
    private JLabel textLabel;
    public EnvironmentalSystem currEnv;
    private HumidityFeed currHumidity;
    private int InHumidity;
    private int OutHumidity;
    private int HumidityDiff;
    private String HumidifierStatus;
    private String dispStr;

    public HumidityPanel(EnvironmentalSystem currEnv){
        this.currEnv=currEnv;
        this.currHumidity=currEnv.getHumidityFeed();
        this.InHumidity=currHumidity.getInsideHumidity();
        this.OutHumidity=currHumidity.getOutsideHumidity();
        this.HumidityDiff=InHumidity-OutHumidity;
        if (currEnv.isDehumudifierOn()){
            HumidifierStatus = "ON";
        }
        else {
            HumidifierStatus = "OFF";
        }
        dispStr = "<html>Inside humidity is:" + InHumidity;
        dispStr += "<br> Outside humidity is:" + OutHumidity;
        dispStr += "<br>Difference in humidity is:" + HumidityDiff;
        dispStr += "<br> Humidifier Status is:" + HumidifierStatus + "</html>";

        textLabel = new JLabel("Humidity info");
        textLabel.setText(dispStr);
        this.add(textLabel);

        if (HumidityDiff > 10){
            this.setBackground(Color.RED);
        }
    }
    public void printStatus(){
        System.out.print(dispStr);
    }
}
