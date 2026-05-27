package com.roboclub.robobuggy.map;

/**
 * Representation of a point on a Map.
 * For now this value will be stored as a 2d (x,y) pair
 */
public class Point {

    private double x;

    private double y;

    /**
     * Constructs a new {@link Point} object
     *
     * @param x x-coordinate of the {@link Point}
     * @param y y-coordinate of the {@link Point}
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the x-coordinate of the {@link Point}
     *
     * @return the x-coordinate of the {@link Point}
     */
    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the y-coordinate of the {@link Point}
     *
     * @return the y-coordinate of the {@link Point}
     */
    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the x-coordinate of the {@link Point}
     *
     * @param x x-coordinate
     */
    public void setX(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the y-coordinate of the {@link Point}
     *
     * @param y y-coordinate
     */
    public void setY(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the distance to another {@link Point}
     *
     * @param point {@link Point} to get the distance to
     * @return the distance to another {@link Point}
     */
    public double getDistance(Point point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the dot product with another {@link Point}
     *
     * @param aPoint {@link Point} to take the dot product with
     * @return the dot product of aPoint and the calling point
     */
    public double dotProduct(Point aPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
