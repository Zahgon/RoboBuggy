/* ===========================================================
 * JFreeChart : a free chart library for the Java(tm) platform
 * ===========================================================
 *
 * (C) Copyright 2000-2014, by Object Refinery Limited and Contributors.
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
 * [Java is a trademark or registered trademark of Sun Microsystems, Inc.
 * in the United States and other countries.]
 *
 * -------------------------------
 * FreeRegionSelectionHandler.java
 * -------------------------------
 * (C) Copyright 2009-2014, by Object Refinery Limited and Contributors.
 *
 * Original Author:  David Gilbert (for Object Refinery Limited);
 * Contributor(s):   Michael Zinsmaier;
 *
 * Changes:
 * --------
 * 19-Jun-2009 : Version 1 (DG);
 *
 */
package org.jfree.chart.panel.selectionhandler;

import java.awt.Paint;
import java.awt.Point;
import java.awt.Stroke;
import java.awt.event.MouseEvent;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.util.ShapeUtils;

/**
 * A mouse handler that allows data items to be selected. The selection shape
 * can be freely manipulated by dragging the mouse away from the starting
 * point.
 *
 * Will only work together with a ChartPanel as event source
 */
public class FreeRegionSelectionHandler extends RegionSelectionHandler {

    /**
     * a generated serial id.
     */
    private static final long serialVersionUID = -7866645942943333511L;

    /**
     * The selection path (in Java2D space).
     */
    private GeneralPath selectionPath;

    /**
     * The start mouse point.
     */
    private Point2D lastPoint;

    /**
     * Creates a new default instance.
     */
    public FreeRegionSelectionHandler() {
        super();
        this.selectionPath = new GeneralPath();
        this.lastPoint = null;
    }

    /**
     * Creates a new instance with a modifier restriction
     * @param modifier e.g. shift has to be pressed InputEvents.SHIFT_MASK
     */
    public FreeRegionSelectionHandler(int modifier) {
        super(modifier);
        this.selectionPath = new GeneralPath();
        this.lastPoint = null;
    }

    /**
     * Creates a new selection handler with the specified attributes.
     *
     * @param outlineStroke  the outline stroke.
     * @param outlinePaint  the outline paint.
     * @param fillPaint  the fill paint.
     */
    public FreeRegionSelectionHandler(Stroke outlineStroke, Paint outlinePaint, Paint fillPaint) {
        super(outlineStroke, outlinePaint, fillPaint);
        this.selectionPath = new GeneralPath();
        this.lastPoint = null;
    }

    /**
     * starts the region selection by fixing the start point of the selection path
     *
     * @param e the event.
     */
    @Override
    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * adjusts the selection by adding a new line segment from the last to the
     * actual position
     *
     * @param e the event.
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * finishes the selection and calls the {@link SelectionManager} of
     * the event source. The SelectionManager is then responsible for the processing
     * of the geometric selection.
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
