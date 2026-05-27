package com.roboclub.robobuggy.ui;

import com.roboclub.robobuggy.main.RobobuggyConfigFile;
import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMainFile;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.main.Util;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;

/**
 * This is a controlling class for setting the system settings using an easy to user user interface
 *
 * @author Trevor Decker
 */
public class ConfigurationPanel extends RobobuggyGUIContainer {

    /**
     * Constructor for the configuration Panel, this is were all of the gui elements
     * for the configuration panel are created
     */
    public ConfigurationPanel() {
        addComponent(new JLabel("Config File"), 0, 0, .1, .1);
        JLabel currentConfigFileLabel = new JLabel(RobobuggyConfigFile.getConfigFile());
        addComponent(currentConfigFileLabel, .3, 0, .4, .1);
        JButton configFileSelectBtn = new JButton("Select File");
        configFileSelectBtn.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addComponent(configFileSelectBtn, .1, 0, .2, .1);
        JButton saveConfigButton = new JButton("Save Config");
        saveConfigButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addComponent(saveConfigButton, .9, 0, .1, .1);
        JButton loadConfigButton = new JButton("Load Config");
        loadConfigButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addComponent(loadConfigButton, .8, 0, .1, .1);
        addComponent(new JLabel("Way Point File"), 0, .1, .1, .1);
        JButton wayPointFileSelectBtn = new JButton("Select File");
        addComponent(wayPointFileSelectBtn, .1, .1, .2, .1);
        JLabel currentWayPointLable = new JLabel(RobobuggyConfigFile.getWaypointSourceLogFile());
        addComponent(currentWayPointLable, .3, .1, .4, .1);
        wayPointFileSelectBtn.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        addComponent(new JLabel("Play Back Log"), 0, .2, .1, .1);
        JButton playBackSlectFileButton = new JButton("Select File");
        addComponent(playBackSlectFileButton, .1, .2, .2, .1);
        JLabel currentPlayBackSourceFileLabel = new JLabel(RobobuggyConfigFile.getPlayBackSourceFile());
        addComponent(currentPlayBackSourceFileLabel, .3, .2, .4, .1);
        playBackSlectFileButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        String[] portOptions = getPortOptions();
        ///////////////////////// IMU ////////////////////////////////
        addComponent(new JLabel("IMU Port"), 0, .4, .1, .05);
        JComboBox imuPortSelector = new JComboBox(portOptions);
        imuPortSelector.setSelectedIndex(findPortIndex(RobobuggyConfigFile.getComPortImu(), portOptions));
        addComponent(imuPortSelector, .1, .4, .2, .05);
        imuPortSelector.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        /////////////////////////// GPS /////////////////////////////////
        addComponent(new JLabel("GPS Port"), 0, .45, .1, .05);
        JComboBox gpsPortSelector = new JComboBox(portOptions);
        gpsPortSelector.setSelectedIndex(findPortIndex(RobobuggyConfigFile.getComPortGPS(), portOptions));
        addComponent(gpsPortSelector, .1, .45, .2, .05);
        gpsPortSelector.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        ///////////////////////////// RBSM ////////////////////////////////
        addComponent(new JLabel("RBSM Port"), 0, .5, .1, .05);
        JComboBox rbsmPortSelector = new JComboBox(portOptions);
        rbsmPortSelector.setSelectedIndex(findPortIndex(RobobuggyConfigFile.getComPortRBSM(), portOptions));
        addComponent(rbsmPortSelector, .1, .5, .2, .05);
        rbsmPortSelector.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        ///////////////////////////// VISION System ////////////////////////
        //TODO have the vison system ports reported and make the vision system follow this system
        addComponent(new JLabel("Vision System Port"), 0, .55, .1, .05);
        JComboBox visionSystemPortSelector = new JComboBox(portOptions);
        visionSystemPortSelector.setSelectedIndex(findPortIndex(RobobuggyConfigFile.getPortVision(), portOptions));
        //TODO do this for cams
        addComponent(visionSystemPortSelector, .1, .55, .2, .05);
        visionSystemPortSelector.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    /**
     * evaluates to index of when the string port is in the portList if the string port is in the portList
     * otherwise evaluate to 0
     *
     * @param port     the string of the port you are trying to match
     * @param portList the string array of all of the strings of ports that you are trying to find port in
     * @return the index of port in portList or 0
     */
    public int findPortIndex(String port, String[] portList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Evaluates to a string array of all available com ports and the option "NO PORT SELECTED"
     *
     * @return evaluates to the string of port options
     */
    public String[] getPortOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
