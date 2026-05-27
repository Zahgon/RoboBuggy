package com.roboclub.robobuggy.nodes.sensors;

import com.roboclub.robobuggy.serial.RBSerialMessage;

/**
 * Class used to represent RBSM steering messages
 */
public class RBSMSteeringMessage {

    private static final byte HEADER = RBSerialMessage.getHeaderByte("RBSM_MID_MEGA_STEER_COMMAND");

    private static final byte FOOTER = RBSerialMessage.getHeaderByte("FOOTER");

    private int angle;

    /**
     * Create a new {@link RBSMSteeringMessage} object to send to the Arduino
     *
     * @param angle desired commanded angle in degrees*100
     */
    public RBSMSteeringMessage(int angle) {
        this.angle = angle;
    }

    /**
     * Returns a byte array of the {@link RBSMSteeringMessage} to send to the Arduino
     *
     * @return a byte array of the {@link RBSMSteeringMessage} to send to the Arduino
     */
    public byte[] getMessageBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
