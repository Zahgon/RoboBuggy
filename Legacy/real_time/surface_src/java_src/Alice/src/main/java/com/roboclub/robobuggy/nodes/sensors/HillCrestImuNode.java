package com.roboclub.robobuggy.nodes.sensors;

import com.hcrest.jfreespace.Device;
import com.hcrest.jfreespace.DeviceListenerInterface;
import com.hcrest.jfreespace.Discovery;
import com.hcrest.jfreespace.DiscoveryListenerInterface;
import com.hcrest.jfreespace.FreespaceErrorCodes;
import com.hcrest.jfreespace.inreport.FreespaceMsgInMotionEngineOutput;
import com.hcrest.jfreespace.inreport.HidInMsg;
import com.hcrest.jfreespace.outreport.FreespaceMsgOutDataModeControlV2Request;
import com.hcrest.jfreespace.outreport.HidOutMsg;
import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.messages.IMUAccelerationMessage;
import com.roboclub.robobuggy.messages.IMUAngularPositionMessage;
import com.roboclub.robobuggy.messages.IMUAngularVelocityMessage;
import com.roboclub.robobuggy.messages.IMUCompassMessage;
import com.roboclub.robobuggy.messages.IMUInclinationMessage;
import com.roboclub.robobuggy.messages.IMULinearAccelerationMessage;
import com.roboclub.robobuggy.messages.MagneticMeasurement;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyDecoratorNode;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;

/**
 * A node to communicate with the Hillcrest Freespace 9DOF IMU
 *
 * Comments will make callbacks to page numbers on the datasheet/reference manual, which can be found here:
 * http://hillcrestlabs.com/resources/download-materials/download-info/hcomm-reference-manual/
 */
public class HillCrestImuNode extends BuggyDecoratorNode implements DeviceListenerInterface, DiscoveryListenerInterface {

    private Device hillcrestImu;

    // Constants
    // Mode 1 - page 21
    private static final int IMU_FORMAT_MODE = 1;

    // Publishers for the different messages
    private Publisher accelerationPub;

    private Publisher linearAccelerationPub;

    private Publisher angularVelocityPub;

    private Publisher magnetometerPub;

    private Publisher inclinationPub;

    private Publisher compassHeadingPub;

    private Publisher angularPositionPub;

    /**
     * Creates a new Hillcrest IMU node
     */
    public HillCrestImuNode() {
        super(new BuggyBaseNode(NodeChannel.IMU), "Hillcrest IMU");
        // initialize the publishers
        accelerationPub = new Publisher(NodeChannel.IMU_ACCELERATION.getMsgPath());
        linearAccelerationPub = new Publisher(NodeChannel.IMU_LINEAR_ACC.getMsgPath());
        angularVelocityPub = new Publisher(NodeChannel.IMU_ANG_VEL.getMsgPath());
        magnetometerPub = new Publisher(NodeChannel.IMU_MAGNETIC.getMsgPath());
        inclinationPub = new Publisher(NodeChannel.IMU_INCLINATION.getMsgPath());
        compassHeadingPub = new Publisher(NodeChannel.IMU_COMPASS.getMsgPath());
        angularPositionPub = new Publisher(NodeChannel.IMU_ANG_POS.getMsgPath());
    }

    @Override
    protected boolean startDecoratorNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean shutdownDecoratorNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method parses the IMU data array by using the spec on Pages 22 and 23 of the
     * reference manual
     *
     * Note that parameters i and l are unknown since this overrides a method given to us in a
     * library without documentation. We do not use these parameters, and so ignore them.
     *
     * @param device the IMU in question
     * @param message the message from the IMU
     * @param i [Unknown]
     * @param l [Unknown]
     */
    @Override
    public void handleRead(Device device, HidInMsg message, int i, long l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a 2-byte data value from the IMU's data array
     * @param data the byte array for the IMU
     * @param offsetInBytes the offset into the data array where the halfword starts from. Note that this value does
     *                      NOT get increased, you will need to keep track of an offset externally
     * @return the halfword extracted
     */
    protected int extractHalfWordFromDataArray(int[] data, int offsetInBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts from fixed point to floating point
     *
     * Some of the imu data is expressed as fixed point numbers, with the format of Q{N},
     * where Q represents 'fixed point', and N represents the point. Q10 represents a
     * fixed point number with 1 sign bit, 5 integer bits and 10 fractional bits
     *
     * More info is found on Page 18
     *
     * The algorithm is as follows on Wikipedia:
     * https://en.wikipedia.org/wiki/Q_(number_format)#Q_to_float
     *
     * @param q the 16-bit fixed-point number
     * @param n the location of the point
     * @return Converted floating point val
     */
    protected double convertQNToDouble(int q, int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handleSend(Device device, HidOutMsg hidOutMsg, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyRemoved(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void freespaceDeviceInserted(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void freespaceDeviceRemoved(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
