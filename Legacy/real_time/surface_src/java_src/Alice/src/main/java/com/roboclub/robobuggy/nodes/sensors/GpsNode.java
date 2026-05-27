package com.roboclub.robobuggy.nodes.sensors;

import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.messages.GpsMeasurement;
import com.roboclub.robobuggy.messages.StateMessage;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.NodeState;
import com.roboclub.robobuggy.nodes.baseNodes.SerialNode;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import java.io.UnsupportedEncodingException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * {@link SerialNode} for reading in GPS data
 *
 * @author Matt Sebek
 * @author Kevin Brennan
 */
public final class GpsNode extends SerialNode {

    private static final int BAUD_RATE = 9600;

    // Used for state estimation
    /*private static final double GYRO_PER = 0.9;
	private static final double ACCEL_PER = 1 - GYRO_PER;
	public double angle;
	*/
    private Publisher msgPub;

    private Publisher statePub;

    /**
     * Creates a new {@link GpsNode}
     *
     * @param sensor   {@link NodeChannel} of GPS
     * @param portName name of the serial port to read from
     */
    public GpsNode(NodeChannel sensor, String portName) {
        super(new BuggyBaseNode(sensor), "GPS", portName, BAUD_RATE);
        msgPub = new Publisher(sensor.getMsgPath());
        statePub = new Publisher(sensor.getStatePath());
        statePub.publish(new StateMessage(NodeState.DISCONNECTED));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean matchDataSample(byte[] sample) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int matchDataMinSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getBaudRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Date convertHHMMSStoTime(String timeHHMMSSss) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double convertMinutesSecondsToFloat(String posDDMMmmmmm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected double convertMinSecToFloatLongitude(String dddmmmmm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int peel(byte[] buffer, int start, int bytesAvailable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
