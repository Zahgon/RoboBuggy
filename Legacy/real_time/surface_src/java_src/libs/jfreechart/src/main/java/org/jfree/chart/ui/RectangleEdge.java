/* ===========================================================
 * JFreeChart : a free chart library for the Java(tm) platform
 * ===========================================================
 *
 * (C) Copyright 2000-2012, by Object Refinery Limited and Contributors.
 *
 * Project Info:  http://www.jfree.org/jfreechart/index.html
 *
 * This library is free software; you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation; either version 2.1 of the License, or
 * (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public
 * License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301,
 * USA.
 *
 * [Oracle and Java are registered trademarks of Oracle and/or its affiliates.
 * Other names may be trademarks of their respective owners.]
 *
 * -------------
 * RectangleEdge
 * -------------
 * (C) Copyright 2003-2012, by Object Refinery Limited.
 *
 * Original Author:  David Gilbert (for Object Refinery Limited);
 * Contributor(s):   -;
 *
 * Changes:
 * --------
 * 14-Jul-2003 (DG);
 * 15-Jun-2012 : Moved from JCommon to JFreeChart (DG);
 *
 */
package org.jfree.chart.ui;

import java.awt.geom.Rectangle2D;

/**
 * Used to indicate the edge of a rectangle.
 */
public enum RectangleEdge {

    /**
     * Top.
     */
    TOP("RectangleEdge.TOP"),
    /**
     * Bottom.
     */
    BOTTOM("RectangleEdge.BOTTOM"),
    /**
     * Left.
     */
    LEFT("RectangleEdge.LEFT"),
    /**
     * Right.
     */
    RIGHT("RectangleEdge.RIGHT");

    /**
     * The name.
     */
    private String name;

    /**
     * Private constructor.
     *
     * @param name  the name.
     */
    private RectangleEdge(final String name) {
        this.name = name;
    }

    /**
     * Returns a string representing the object.
     *
     * @return The string.
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns <code>true</code> if the edge is <code>TOP</code> or
     * <code>BOTTOM</code>, and <code>false</code> otherwise.
     *
     * @param edge  the edge.
     *
     * @return A boolean.
     */
    public static boolean isTopOrBottom(final RectangleEdge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns <code>true</code> if the edge is <code>LEFT</code> or
     * <code>RIGHT</code>, and <code>false</code> otherwise.
     *
     * @param edge  the edge.
     *
     * @return A boolean.
     */
    public static boolean isLeftOrRight(final RectangleEdge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the opposite edge.
     *
     * @param edge  an edge.
     *
     * @return The opposite edge.
     */
    public static RectangleEdge opposite(final RectangleEdge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the x or y coordinate of the specified edge.
     *
     * @param rectangle  the rectangle.
     * @param edge  the edge.
     *
     * @return The coordinate.
     */
    public static double coordinate(final Rectangle2D rectangle, final RectangleEdge edge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
