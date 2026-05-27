package com.roboclub.robobuggy.messages;

import com.roboclub.robobuggy.nodes.localizers.LocalizerUtil;
import com.roboclub.robobuggy.ros.Message;
import java.util.Date;

/**
 * {@link Message} for passing information about the current state of the robot
 *
 * @author Zachary Dawson
 */
public class GPSPoseMessage extends BaseMessage {

    public static final String VERSION_ID = "pose_message";

    private final double latitude;

    private final double longitude;

    private final double velocity;

    private final double heading;

    /**
     * Constructs a new {@link GPSPoseMessage}
     *
     * @param timestamp {@link Date} representing the creation time
     * @param latitude  of the buggy (negative is South)
     * @param longitude of the buggy (negative is West)
     * @param heading   of the buggy (in degrees from North)
     */
    public GPSPoseMessage(Date timestamp, double latitude, double longitude, double heading) {
        this(timestamp, latitude, longitude, heading, 0.0);
    }

    /**
     * Constructs a new {@link GPSPoseMessage}
     *
     * @param timestamp {@link Date} representing the creation time
     * @param latitude  of the buggy (negative is South)
     * @param longitude of the buggy (negative is West)
     * @param heading   of the buggy (in degrees from North)
     * @param velocity of the buggy
     */
    public GPSPoseMessage(Date timestamp, double latitude, double longitude, double heading, double velocity) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.heading = heading;
        this.timestamp = new Date(timestamp.getTime()).getTime();
        this.velocity = velocity;
    }

    /**
     * Returns the latitude of the {@link GPSPoseMessage} (negative is South)
     *
     * @return the latitude of the {@link GPSPoseMessage} (negative is South)
     */
    public double getLatitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the longitude of the {@link GPSPoseMessage} (negative is West)
     *
     * @return the longitude of the {@link GPSPoseMessage} (negative is West)
     */
    public double getLongitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the heading of the {@link GPSPoseMessage} (in RADIANS from North)
     *
     * @return the heading of the {@link GPSPoseMessage} (in RADIANS from North)
     */
    public double getHeading() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the current estimated velocity (m/s)
     */
    public double getVelocity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * evaluates to the distance between two gps points based on an L2 metric
     *
     * @param a the first gps point
     * @param b the second gps point
     * @return the distance in meters
     */
    public static double getDistance(GPSPoseMessage a, GPSPoseMessage b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
