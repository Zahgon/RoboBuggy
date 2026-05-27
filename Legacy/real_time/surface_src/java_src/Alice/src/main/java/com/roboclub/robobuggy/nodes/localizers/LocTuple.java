package com.roboclub.robobuggy.nodes.localizers;

/**
 * Private class used for representing a latitude and longitude combination
 */
public class LocTuple {

    private double latitude;

    private double longitude;

    /**
     * Construct a new {@link LocTuple}
     *
     * @param latitude  latitude
     * @param longitude longitude
     */
    public LocTuple(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Returns the latitude of the {@link LocTuple}
     *
     * @return the latitude of the {@link LocTuple}
     */
    public double getLatitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the longitude of the {@link LocTuple}
     *
     * @return the longitude of the {@link LocTuple}
     */
    public double getLongitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines the magnitude of the difference between two {@link LocTuple}
     * objects (in degrees)
     *
     * @param loc {@link LocTuple} to compare to
     * @return difference between the two {@link LocTuple} objects (in degrees)
     */
    public double getMagDiff(LocTuple loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the clockwise angle (in degrees) of the location from the
     * positive y-axis (North)
     *
     * @return clockwise angle (in degrees)
     */
    public double getHeadingAngle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Subtracts two {@link LocTuple}s
     *
     * @param lt1 {@link LocTuple} 1
     * @param lt2 {@link LocTuple} 2
     * @return {@link LocTuple} representing lt1-lt2
     */
    public static LocTuple subtract(LocTuple lt1, LocTuple lt2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
