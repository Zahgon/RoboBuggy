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
 * ----------------
 * ExportUtils.java
 * ----------------
 * (C) Copyright 2014, by Object Refinery Limited and Contributors.
 *
 * Original Author:  David Gilbert (for Object Refinery Limited);
 * Contributor(s):   -;
 *
 * Changes:
 * --------
 * 27-Jun-2014 : Version 1 (DG);
 *
 */
package org.jfree.chart.util;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.imageio.ImageIO;
import org.jfree.chart.drawable.Drawable;

/**
 * Utility functions for exporting charts to SVG and PDF format.
 *
 * @since 1.0.18
 */
public class ExportUtils {

    /**
     * Returns <code>true</code> if JFreeSVG is on the classpath, and
     * <code>false</code> otherwise.  The JFreeSVG library can be found at
     * http://www.jfree.org/jfreesvg/
     *
     * @return A boolean.
     */
    public static boolean isJFreeSVGAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns <code>true</code> if OrsonPDF is on the classpath, and
     * <code>false</code> otherwise.  The OrsonPDF library can be found at
     * http://www.object-refinery.com/pdf/
     *
     * @return A boolean.
     */
    public static boolean isOrsonPDFAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes the current content to the specified file in SVG format.  This
     * will only work when the JFreeSVG library is found on the classpath.
     * Reflection is used to ensure there is no compile-time dependency on
     * JFreeSVG.
     *
     * @param drawable  the drawable (<code>null</code> not permitted).
     * @param w  the chart width.
     * @param h  the chart height.
     * @param file  the output file (<code>null</code> not permitted).
     */
    public static void writeAsSVG(Drawable drawable, int w, int h, File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a {@link Drawable} to the specified file in PDF format.  This
     * will only work when the OrsonPDF library is found on the classpath.
     * Reflection is used to ensure there is no compile-time dependency on
     * OrsonPDF.
     *
     * @param drawable  the drawable (<code>null</code> not permitted).
     * @param w  the chart width.
     * @param h  the chart height.
     * @param file  the output file (<code>null</code> not permitted).
     */
    public static final void writeAsPDF(Drawable drawable, int w, int h, File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes the current content to the specified file in PNG format.
     *
     * @param drawable  the drawable (<code>null</code> not permitted).
     * @param w  the chart width.
     * @param h  the chart height.
     * @param file  the output file (<code>null</code> not permitted).
     *
     * @throws FileNotFoundException if the file is not found.
     * @throws IOException if there is an I/O problem.
     */
    public static void writeAsPNG(Drawable drawable, int w, int h, File file) throws FileNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes the current content to the specified file in JPEG format.
     *
     * @param drawable  the drawable (<code>null</code> not permitted).
     * @param w  the chart width.
     * @param h  the chart height.
     * @param file  the output file (<code>null</code> not permitted).
     *
     * @throws FileNotFoundException if the file is not found.
     * @throws IOException if there is an I/O problem.
     */
    public static void writeAsJPEG(Drawable drawable, int w, int h, File file) throws FileNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
