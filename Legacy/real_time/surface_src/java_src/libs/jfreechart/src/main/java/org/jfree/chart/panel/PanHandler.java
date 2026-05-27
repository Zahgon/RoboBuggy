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
 * ---------------
 * PanHandler.java
 * ---------------
 * (C) Copyright 2009-2014, by Object Refinery Limited.
 *
 * Original Author:  David Gilbert (for Object Refinery Limited);
 * Contributor(s):   -;
 *
 * Changes:
 * --------
 * 11-Jun-2009 : Version 1 (DG);
 *
 */
package org.jfree.chart.panel;

import java.awt.Cursor;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.Pannable;
import org.jfree.chart.plot.Plot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.PlotRenderingInfo;

/**
 * Handles panning operations in a {@link ChartPanel} if the plot supports
 * them.
 */
public class PanHandler extends AbstractMouseHandler {

    /**
     * a generated serial id.
     */
    private static final long serialVersionUID = -2454906267665359292L;

    /**
     * Temporary storage for the width and height of the chart
     * drawing area during panning.
     */
    private double panW, panH;

    /**
     * The last mouse position during panning.
     */
    private Point panLast;

    /**
     * Default constructor (creates an instance with no modifier keys).
     */
    public PanHandler() {
        this(0);
    }

    /**
     * Creates a new instance.
     *
     * @param modifier  the modifier keys that select this handler.
     */
    public PanHandler(int modifier) {
        super(modifier);
        this.panLast = null;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see AbstractMouseHandler#isLiveHandler()
     */
    public boolean isLiveHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
