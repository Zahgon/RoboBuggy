package com.roboclub.robobuggy.map;

import Jama.Matrix;
import com.roboclub.robobuggy.main.Util;

/**
 * @author Trevor Decker
 *         Representation of a so2 point (x,y,orientation)
 */
public class So2Pose {

    private Point location;

    //in radians
    private double orientation;

    /**
     * @param newLocation    the new location
     * @param newOrientation the new orientation
     */
    public So2Pose(Point newLocation, double newOrientation) {
        this.location = newLocation;
        this.orientation = Util.normalizeAngleRad(newOrientation);
    }

    /**
     * @param x              x cord of the point
     * @param y              y cord of the point
     * @param newOrientation the new orientation
     */
    public So2Pose(double x, double y, double newOrientation) {
        location = new Point(x, y);
        orientation = Util.normalizeAngleRad(newOrientation);
    }

    /**
     * @param postPose the pose that is being applied to the right of the expression
     * @return the new So2Pose TODO
     */
    public So2Pose mult(So2Pose postPose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * evaluates to the inverse of the so2 pose (the position change needed to get to zero)
     *
     * @return an So2Pose object that is the inverse of the current object
     */
    public So2Pose inverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * updates the values of the pose
     *
     * @param newPoint       the new se2 point to be set
     * @param newOrientation the new orientation
     */
    public void updatePoint(Point newPoint, double newOrientation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * returns the most recent position (se2 point) value
     *
     * @return se2 Point
     */
    public Point getSe2Point() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the x coordinate of the of the se2 position of the pose
     */
    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the y coordinate of the se2 position of the pose
     */
    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the orientation of the pose
     */
    public double getOrientation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Evaluates to the identity object for So2Pose (no position, or orientation change)
     *
     * @return the Identity So2Pose
     */
    public static So2Pose identity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * hashcode function needed for storing the object
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * equals function for So2Pose that can be used to check if two poses are the same
     *
     * @return equality
     */
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * evaluates to a string encoding information about this class
     *
     * @return a string encoding what this objects information
     */
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
