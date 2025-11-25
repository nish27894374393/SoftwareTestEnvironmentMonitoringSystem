package DisplayPanels;

import Feeds.*;
import javax.swing.*;
import java.awt.*;

public class AirPollutionPanel extends JPanel{
        private JLabel textLabel;
        public EnvironmentalSystem currEnv;
        private float pollutionLevel;
        private PollutionFeed currPollutionFeed;
        private String PurifierStatus;
        private String dispStr;


        public AirPollutionPanel(EnvironmentalSystem currEnv){
            this.currEnv=currEnv;
            this.currPollutionFeed = currEnv.getPollutionFeed();
            this.pollutionLevel = currPollutionFeed.getPollution();

            this.PurifierStatus = "";
            if (currEnv.isAirPurifierOn()){
                this.PurifierStatus = "ON";
            }
            else {
                PurifierStatus = "OFF";
            }
            dispStr = "<html>Current Pollution level is:" + pollutionLevel;
            dispStr += "<br> Air Purifier Status is:" + PurifierStatus + "</html>";

            textLabel = new JLabel("Pollution info");
            textLabel.setText(dispStr);
            this.add(textLabel);

            if (pollutionLevel > 5){
                this.setBackground(Color.RED);
            }
        }
        public void printStatus(){
        System.out.print(dispStr);
    }

}
