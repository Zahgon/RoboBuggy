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
 * [Oracle and Java are registered trademarks of Oracle and/or its affiliates. 
 * Other names may be trademarks of their respective owners.]
 *
 * ------------------
 * ZoomHandlerFX.java
 * ------------------
 * (C) Copyright 2014, by Object Refinery Limited and Contributors.
 *
 * Original Author:  David Gilbert (for Object Refinery Limited);
 * Contributor(s):   -;
 *
 * Changes:
 * --------
 * 25-Jun-2014 : Version 1 (DG);
 *
 */
package org.jfree.chart.fx.interaction;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import javafx.scene.input.MouseEvent;
import org.jfree.chart.fx.ChartCanvas;
import org.jfree.chart.fx.ChartViewer;
import org.jfree.chart.plot.Plot;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.Zoomable;
import org.jfree.chart.util.ShapeUtils;

/**
 * Handles drag zooming of charts on a {@link ChartCanvas}.  This
 * handler should be configured with the required modifier keys and installed
 * as a live handler (not an auxiliary handler).  This handler only works for
 * a <b>ChartCanvas</b> that is embedded in a {@link ChartViewer}, since it
 * relies on the <b>ChartViewer</b> for drawing the zoom rectangle.
 *
 * <p>THE API FOR THIS CLASS IS SUBJECT TO CHANGE IN FUTURE RELEASES.  This is
 * so that we can incorporate feedback on the (new) JavaFX support in
 * JFreeChart.</p>
 *
 * @since 1.0.18
 */
public class ZoomHandlerFX extends AbstractMouseHandlerFX {

    /**
     * The viewer is used to overlay the zoom rectangle.
     */
    private ChartViewer viewer;

    /**
     * The starting point for the zoom.
     */
    private Point2D startPoint;

    /**
     * Creates a new instance with no modifier keys required.
     *
     * @param id  the handler ID (<code>null</code> not permitted).
     * @param parent  the chart viewer.
     */
    public ZoomHandlerFX(String id, ChartViewer parent) {
        this(id, parent, false, false, false, false);
    }

    /**
     * Creates a new instance that will be activated using the specified
     * combination of modifier keys.
     *
     * @param id  the handler ID (<code>null</code> not permitted).
     * @param parent  the chart viewer.
     * @param altKey  require ALT key?
     * @param ctrlKey  require CTRL key?
     * @param metaKey  require META key?
     * @param shiftKey   require SHIFT key?
     */
    public ZoomHandlerFX(String id, ChartViewer parent, boolean altKey, boolean ctrlKey, boolean metaKey, boolean shiftKey) {
        super(id, altKey, ctrlKey, metaKey, shiftKey);
        this.viewer = parent;
    }

    /**
     * Handles a mouse pressed event by recording the initial mouse pointer
     * location.
     *
     * @param canvas  the JavaFX canvas (<code>null</code> not permitted).
     * @param e  the mouse event (<code>null</code> not permitted).
     */
    @Override
    public void handleMousePressed(ChartCanvas canvas, MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Handles a mouse dragged event by updating the zoom rectangle displayed
     * in the ChartViewer.
     *
     * @param canvas  the JavaFX canvas (<code>null</code> not permitted).
     * @param e  the mouse event (<code>null</code> not permitted).
     */
    @Override
    public void handleMouseDragged(ChartCanvas canvas, MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handleMouseReleased(ChartCanvas canvas, MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double percentW(double x, Rectangle2D r) {
        return (x - r.getMinX()) / r.getWidth();
    }

    private double percentH(double y, Rectangle2D r) {
        return (y - r.getMinY()) / r.getHeight();
    }
}
