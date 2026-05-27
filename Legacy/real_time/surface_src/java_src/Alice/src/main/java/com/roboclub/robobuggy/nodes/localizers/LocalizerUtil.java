package com.roboclub.robobuggy.nodes.localizers;

import java.util.Map;

/**
 * Created by vivaanbahl on 3/31/16.
 * A location to store helper functions for localizers
 */
public class LocalizerUtil {

    // some math for the conversion of latitude to meters
    // obtained from Wikipedia article on latitude as well as Google Maps
    private static final double ONE_DEG_LON_TO_METERS_EQUATOR = 111319.9;

    // delta Lat doesn't depend on degree
    private static final double ONE_DEG_LAT_TO_METERS = ONE_DEG_LON_TO_METERS_EQUATOR;

    // center of Schenley
    private static final double LAT_DEGREE_PITTSBURGH = 40.440310;

    private static final double ONE_DEG_LON_TO_METERS_PITTSBURGH = ONE_DEG_LON_TO_METERS_EQUATOR * Math.cos(Math.toRadians(LAT_DEGREE_PITTSBURGH));

    /**
     * Takes 2 GPS points and computes the distance and heading between them
     *
     * @param point1 point 1
     * @param point2 point 2
     * @return a pair whose 1st is the distance in meters, and whose 2nd is the heading in radians
     */
    public static Map.Entry<Double, Double> convertLatLngDeltaToMeters(LocTuple point1, LocTuple point2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a delta distance into a delta of GPS coordinates
     *
     * @param meters  the distance travelled in meters
     * @param heading the heading travelled <b>(IN DEGREES)</b>
     * @return a {@link LocTuple} whose lat and lon are the DELTAS to add to a position estimate
     */
    public static LocTuple convertMetersToLatLng(double meters, double heading) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * converts meters to Lattitude
     *
     * @param meters distince in meters
     * @return distince in lattitude
     */
    public static double convertMetersToLat(double meters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * converts meters to longitude only works around pittsbrugh
     *
     * @param meters distance in meters
     * @return distance in lattitude
     */
    public static double convertMetersToLon(double meters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts latitude to meters
     *
     * @param lat distance in latitude
     * @return distance in meters
     */
    public static double convertLatToMeters(double lat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * converts longitude to meters
     *
     * @param lon distance in longitude
     * @return distance in meters
     */
    public static double convertLonToMeters(double lon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    /**
     * UTM (meter-based projections) to GPS Lat/Long is from
     * http://stackoverflow.com/questions/176137/java-convert-lat-lon-to-utm
     * It looks like it is based on the same algorithm as
     * http://www.rcn.montana.edu/resources/converter.aspx
     *
     * @param loc a gps location tuple to be converted to a utm tuple
     * @return utm tuple of the position
     */
    public static UTMTuple deg2UTM(LocTuple loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts from utm to gps degrees
     *
     * @param loc the input utm tuple
     * @return the output gps coordinates
     */
    public static LocTuple utm2Deg(UTMTuple loc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
