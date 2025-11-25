package DisplayPanels;

import Feeds.EnvironmentalSystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AllWardsPanel extends JPanel {
    private WardPanel ward0;
    private WardPanel ward1;
    private WardPanel ward2;
    public AllWardsPanel(EnvironmentalSystem currEnv){
        this.ward0 = new WardPanel(currEnv,0,"North Ward", 23);
        this.ward1 = new WardPanel(currEnv,1,"Central Ward",22);
        this.ward2 = new WardPanel(currEnv,2,"South Ward",20);
        this.setLayout(new GridLayout(1,3));
        this.add(ward0);
        this.add(ward1);
        this.add(ward2);
    }
    public void printStatus(){
        ward0.printStatus();
        ward1.printStatus();
        ward2.printStatus();
    }
}
