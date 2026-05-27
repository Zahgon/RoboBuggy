package com.roboclub.robobuggy.nodes.sensors;

import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.messages.AutonBrakeStateMessage;
import com.roboclub.robobuggy.messages.AutonStateMessage;
import com.roboclub.robobuggy.messages.BatteryLevelMessage;
import com.roboclub.robobuggy.messages.BrakeControlMessage;
import com.roboclub.robobuggy.messages.BrakeStateMessage;
import com.roboclub.robobuggy.messages.DeviceIDMessage;
import com.roboclub.robobuggy.messages.DriveControlMessage;
import com.roboclub.robobuggy.messages.EncoderMeasurement;
import com.roboclub.robobuggy.messages.FingerPrintMessage;
import com.roboclub.robobuggy.messages.MegaTimeMessage;
import com.roboclub.robobuggy.messages.StateMessage;
import com.roboclub.robobuggy.messages.SteeringMeasurement;
import com.roboclub.robobuggy.messages.TeleopBrakeStateMessage;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.NodeState;
import com.roboclub.robobuggy.nodes.baseNodes.PeriodicNode;
import com.roboclub.robobuggy.nodes.baseNodes.SerialNode;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.Node;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import com.roboclub.robobuggy.ros.Subscriber;
import com.roboclub.robobuggy.serial.RBPair;
import com.roboclub.robobuggy.serial.RBSerial;
import com.roboclub.robobuggy.serial.RBSerialMessage;
import java.util.Date;

/**
 * {@link SerialNode} for reading and sending RBSM data
 *
 * @author Trevor Decker
 * @author Matt Sebek
 * @author Kevin Brennan
 * @author Zachary Dawson
 *         <p>
 *         <p>
 *         CHANGELOG: Converted to use the decorator pattern implementation of
 *         {@link Node}s for buggy
 *         <p>
 *         DESCRIPTION: node for talking to the the low level controller via rbsm
 */
public class RBSMNode extends SerialNode {

    private static final int BAUD_RATE = 76800;

    private static final double TICKS_PER_REV = 7.0;

    // Measured as 2 feet. Though could be made more precise.
    private static final double M_PER_REV = 0.61;

    /**
     * Steering Angle Conversion Rate
     */
    private static final double ARD_TO_DEG = 100;

    /**
     * Steering Angle offset??
     */
    private static final double OFFSET = 0;

    private static final double FEET_TO_METERS = 0.3048;

    // accumulated
    private int encTicks = 0;

    private double potValue = -1.0;

    // last state
    private double accDistLast = 0.0;

    private double instVelocityLast = 0.0;

    private Date timeLast = new Date();

    private Publisher messagePubEnc;

    private Publisher messagePubPot;

    private Publisher messagePubControllerSteering;

    private Publisher messagePubBat;

    private Publisher messagePubDeviceID;

    private Publisher messagePubAutonState;

    private Publisher messagePubBrakeState;

    private Publisher messagePubAutonBrakeState;

    private Publisher messagePubTeleopBrakeState;

    private Publisher statePubEnc;

    private Publisher statePubPot;

    private Publisher messagePubEncTime;

    //Fingerprint for low level hash
    private Publisher messagePubFp;

    /**
     * Error codes from the low level system
     * Original definitions are in the rbsm_config.txt
     */
    protected enum RBSMErrorCodes {

        UNKNOWN_CODE(0, "Unknown RBSM Error!"),
        WATCHDOG_TIMER(1, "Watchdog Timer fired"),
        RBSM_LOST_STREAM(2, "RBSM Lost Stream"),
        RBSM_INVALID_MID(4, "RBSM got an invalid Message ID!"),
        RBSM_RC_LOST_SIGNAL(8, "RC Controller disconnected!"),
        RBSM_AUTON_LOST_SIGNAL(16, "Auton signal lost!");

        private int errorCode;

        private String errorMessage;

        RBSMErrorCodes(int errorCode, String errorMsg) {
            this.errorCode = errorCode;
            this.errorMessage = errorMsg;
        }

        public static RBSMErrorCodes getErrorCodeForDataWord(int encoderDataWord) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected int getErrorCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected String getErrorMessage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Construct a new RBSMNode object
     *
     * @param sensorEnc channel the encoder is on
     * @param sensorPot channel the potentiometer is on
     * @param portName  name of the serial port used to read from the Arduino
     * @param period    the period at which control messages are sent to the Arduino
     */
    public RBSMNode(NodeChannel sensorEnc, NodeChannel sensorPot, String portName, int period) {
        super(null, "RBSM", portName, BAUD_RATE);
        this.setBaseNode(new RBSMPeriodicNode(sensorEnc, period));
        //messagePubs forward exact information received from arduino
        messagePubEnc = new Publisher(sensorEnc.getMsgPath());
        messagePubPot = new Publisher(sensorPot.getMsgPath());
        messagePubControllerSteering = new Publisher(NodeChannel.STEERING_COMMANDED.getMsgPath());
        messagePubFp = new Publisher(NodeChannel.FP_HASH.getMsgPath());
        messagePubBat = new Publisher(NodeChannel.BATTERY.getMsgPath());
        messagePubEncTime = new Publisher(NodeChannel.MEGATIME.getMsgPath());
        messagePubDeviceID = new Publisher(NodeChannel.DEVICE_ID.getMsgPath());
        messagePubAutonState = new Publisher(NodeChannel.AUTON_STATE.getMsgPath());
        messagePubBrakeState = new Publisher(NodeChannel.BRAKE_STATE.getMsgPath());
        messagePubAutonBrakeState = new Publisher(NodeChannel.AUTON_BRAKE_STATE.getMsgPath());
        messagePubTeleopBrakeState = new Publisher(NodeChannel.TELEOP_BRAKE_STATE.getMsgPath());
        //statePub forwards this node's estimate of the state
        //(i.e. after filtering bad data)
        statePubEnc = new Publisher(sensorEnc.getStatePath());
        statePubPot = new Publisher(sensorPot.getStatePath());
        //Initialize publishers to indicate the sensor is disconnected
        statePubEnc.publish(new StateMessage(NodeState.DISCONNECTED));
        statePubPot.publish(new StateMessage(NodeState.DISCONNECTED));
    }

    /**
     * Calculates an estimate of the velocity from an encoder measurement
     *
     * @param dataWord raw data bits received from the RBSM message
     * @return an EncoderMeasurement object representing the velocity
     */
    private EncoderMeasurement estimateVelocity(int dataWord) {
        Date currTime = new Date();
        double accDist = (((double) (encTicks)) * M_PER_REV / TICKS_PER_REV) / .49;
        double instVelocity = (accDist - accDistLast) * 1000 / (currTime.getTime() - timeLast.getTime());
        double instAccel = (instVelocity - instVelocityLast) * 1000 / (currTime.getTime() - timeLast.getTime());
        accDistLast = accDist;
        instVelocityLast = instVelocity;
        timeLast = currTime;
        return new EncoderMeasurement(currTime, dataWord, accDist * FEET_TO_METERS, instVelocity, instAccel);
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
    public //must be the same as the baud rate of the arduino
    int getBaudRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int peel(byte[] buffer, int start, int bytesAvailable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Private class used to handle the periodic portions of the
     * {@link RBSMNode}. Specifically, this will transmit the commanded
     * steering and brake values periodically.
     *
     * @author Zachary Dawson
     */
    private final class RBSMPeriodicNode extends PeriodicNode {

        //Stored commanded values
        private double commandedAngle = 0;

        private boolean commandedBrakeEngaged = true;

        private static final int MAX_STEERING_ANGLE_HUNDREDTHS_DEG = 1500;

        /**
         * Create a new {@link RBSMPeriodicNode} object
         *
         * @param period  of the periodic behavior
         * @param channel of the RSBM node
         */
        RBSMPeriodicNode(NodeChannel channel, int period) {
            super(new BuggyBaseNode(channel), period, "RBSM_Periodic_Node");
            resume();
        }

        /**
         * Used to send the commanded angle and brake state to the Arduino.
         * {@inheritDoc}
         */
        @Override
        protected void update() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected boolean startDecoratorNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        protected boolean shutdownDecoratorNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
