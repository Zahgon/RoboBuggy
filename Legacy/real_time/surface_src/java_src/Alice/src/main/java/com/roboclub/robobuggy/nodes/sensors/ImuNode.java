package com.roboclub.robobuggy.nodes.sensors;

import com.roboclub.robobuggy.messages.ImuMeasurement;
import com.roboclub.robobuggy.messages.MagneticMeasurement;
import com.roboclub.robobuggy.messages.StateMessage;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.NodeState;
import com.roboclub.robobuggy.nodes.baseNodes.SerialNode;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import java.io.UnsupportedEncodingException;

/**
 * {@link SerialNode} for reading in IMU data
 *
 * @author Matt Sebek
 * @author Kevin Brennan
 * @author Trevor Decker
 */
@Deprecated
public final class ImuNode extends SerialNode {

    /**
     * Baud rate for serial port
     */
    private static final int BAUDRATE = 57600;

    // how long the system should wait until a sensor switches to Disconnected
    private static final long SENSOR_TIME_OUT = 5000;

    private Publisher msgPubIMU;

    private Publisher msgPubMAG;

    private Publisher statePub;

    /**
     * Creates a new {@link ImuNode}
     *
     * @param sensor   {@link NodeChannel} of IMU
     * @param portName name of the serial port to read from
     */
    public ImuNode(NodeChannel sensor, String portName) {
        super(new BuggyBaseNode(sensor), "IMU", portName, BAUDRATE);
        msgPubIMU = new Publisher(NodeChannel.IMU.getMsgPath());
        msgPubMAG = new Publisher(NodeChannel.IMU_MAGNETIC.getMsgPath());
        statePub = new Publisher(sensor.getStatePath());
        // TODO state stuff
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

    /**
     * {@inheritDoc}
     */
    @Override
    public int peel(byte[] buffer, int start, int bytesAvailable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
