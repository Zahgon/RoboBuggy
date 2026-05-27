package com.roboclub.robobuggy.simulation;

import com.roboclub.robobuggy.main.Util;
import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import java.util.Date;
import java.util.TimerTask;

/**
 * @author Trevor Decker
 *         <p>
 *         The controller class for tracking how the buggy actually hidden state allowing for simulated
 *         sensors to receive information
 *         y is latitude, x is longitude
 */
public final class SimulatedBuggy {

    private static SimulatedBuggy instance;

    private boolean brakesDown = false;

    private Publisher simPosePub = new Publisher(NodeChannel.SIM_POSE.getMsgPath());

    /**
     * @return the brakesDown
     */
    public boolean isBrakesDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param brakesDown the brakesDown to set
     */
    public void setBrakesDown(boolean brakesDown) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double x = 0.0;

    private double y = 0.0;

    private double th = 0.0;

    //the orintation in buggy coordinates of the front wheel
    private double wheelTh = 0.0;

    private double desiredWheelTh = 0.0;

    private double dx = 0.0;

    private double dy = 0.0;

    private long lastUpdateTime;

    /**
     * @return a reference to the simulated buggy
     */
    public static synchronized SimulatedBuggy getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructor for the simulated buggy
     */
    private SimulatedBuggy() {
        //set init values
        x = 0.0;
        y = 0.0;
        //in degrees
        th = 0.0;
        dx = 0.0;
        dy = 0.0;
        lastUpdateTime = new Date().getTime();
        java.util.Timer t = new java.util.Timer();
        t.schedule(new TimerTask() {

            //TODO add delays and error
            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }, 1000, 25);
    }

    /**
     * Getter for the wheel angle
     *
     * @return the current wheel value
     */
    public double getWheelTh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * updates the orientation of the front wheel
     *
     * @param newWheelTh the orientation of the front wheel
     */
    public void setWheelTh(double newWheelTh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the x
     */
    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param x the x to set
     */
    public void setX(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the y
     */
    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param y the y to set
     */
    public void setY(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the current th value in degrees
     */
    public double getTh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param th the th to set in degrees
     */
    public void setTh(double th) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the dx
     */
    public double getDx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param dx the dx to set
     */
    public void setDx(double dx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the dy
     */
    public double getDy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param dy the dy to set
     */
    public void setDy(double dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
