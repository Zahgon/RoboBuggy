package com.roboclub.robobuggy.serial;

import com.roboclub.robobuggy.nodes.sensors.RBSMConfigReader;

/**
 * Class to represent a robobuggy serial connection
 */
public final class RBSerial {

    // TODO move this
    public static final int MSG_LEN = 6;

    private RBSerial() {
    }

    /**
     * Peel is called once. User should read as many messages as possible
     *
     * @param buf         byte array read from the serial port
     * @param start       offset into buffer
     * @param numElements number of bytes available to read
     * @return {@link RBPair} with the number of read bytes and the message
     */
    public static RBPair peel(byte[] buf, int start, int numElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int parseInt(byte[] buf, int start, int numElements) {
        int val = 0;
        val += (int) buf[(start + 1) % buf.length] & 0xff;
        val = val << 0x8;
        val += (int) buf[(start + 2) % buf.length] & 0xff;
        val = val << 0x8;
        val += (int) buf[(start + 3) % buf.length] & 0xff;
        val = val << 0x8;
        val += (int) buf[(start + 4) % buf.length] & 0xff;
        return val;
    }
}
