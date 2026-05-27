/* ===========================================================
 * JFreeChart : a free chart library for the Java(tm) platform
 * ===========================================================
 *
 * (C) Copyright 2000-2013, by Object Refinery Limited and Contributors.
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
 * -----------------
 * IRSUtilities.java
 * -----------------
 * (C) Copyright 2013, by Michael Zinsmaier.
 *
 * Original Author:  Michael Zinsmaier;
 * Contributor(s):   -;
 *
 * Changes
 * -------
 * 17-Sep-2013 : Version 1 (MZ);
 *
 */
package org.jfree.chart.renderer.item;

import java.awt.Paint;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.jfree.chart.renderer.AbstractRenderer;
import org.jfree.chart.util.SerialUtils;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.extension.DatasetCursor;
import org.jfree.data.extension.DatasetSelectionExtension;
import org.jfree.data.extension.impl.CategoryCursor;
import org.jfree.data.extension.impl.XYCursor;
import org.jfree.data.general.Dataset;
import org.jfree.data.xy.XYDataset;

/**
 * A helper class to define simple item rendering strategies.
 *
 * Currently provides only support for paint manipulations based on the
 * selection state of items.
 *
 * @author zinsmaie
 */
public class IRSUtilities {

    private IRSUtilities() {
        //static helper class
    }

    //Reusable cursors for fast access
    private static DatasetCursor cursor;

    private final static XYCursor xyCursor = new XYCursor();

    //TODO a type save solution would be nice
    private final static CategoryCursor categoryCursor = new CategoryCursor();

    //Default methods for PaintIRS handling
    /**
     * A helper method that installs a {@link PaintIRS} on the specified
     * renderer.
     * Highlights selected items by rendering them with the specified paint.
     * Works only if the renderer determines the outline paint
     * {@link AbstractRenderer#getItemFillPaint(int, int) per item}
     *
     * @param renderer renders the dataset and is enhanced with the created IRS
     * @param ext access to the selection state the dataset items
     * @param fillPaint (might be null) defines a highlight color that should
     *     be used for the interior of selected items
     * @param itemPaint (might be null) defines a highlight color that should
     *     be used for selected items
     * @param outlinePaint (might be null) defines a highlight color that
     *     should be used for the outline of selected items
     */
    public static void setSelectedItemPaintIRS(final AbstractRenderer renderer, final DatasetSelectionExtension ext, final Paint fillPaint, final Paint itemPaint, final Paint outlinePaint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A helper method that installs a {@link PaintIRS} on the specified
     * renderer.  Highlights selected items by rendering their interior with
     * the specified paint.  Works only if the renderer determines the outline
     * paint {@link AbstractRenderer#getItemFillPaint(int, int) per item}
     *
     * @param renderer renders the dataset and is enhanced with the created IRS
     * @param ext access to the selection state the dataset items
     * @param fillPaint defines a highlight color that should be used for the
     *     interior of selected items
     */
    public static void setSelectedItemFillPaint(final AbstractRenderer renderer, final DatasetSelectionExtension<?> ext, final Paint fillPaint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A helper method that installs a {@link PaintIRS} on the specified
     * renderer.  Highlights selected items by rendering them with the
     * specified paint.  Works only if the renderer determines the item paint
     * {@link AbstractRenderer#getItemPaint(int, int) per item}
     *
     * @param renderer renders the dataset and is enhanced with the created IRS
     * @param ext access to the selection state the dataset items
     * @param itemPaint defines a highlight color that should be used for
     *     selected items
     */
    public static void setSelectedItemPaint(final AbstractRenderer renderer, final DatasetSelectionExtension<?> ext, final Paint itemPaint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A helper method that installs a {@link PaintIRS} on the specified
     * renderer.  Highlights selected items by rendering their outline with the
     * defined paint.  Works only if the renderer determines the outline paint
     * {@link AbstractRenderer#getItemOutlinePaint(int, int) per item}
     *
     * @param renderer renders the dataset and is enhanced with the created IRS
     * @param ext access to the selection state the dataset items
     * @param outlinePaint defines a highlight color that should be used for
     *     the outline of selected items
     */
    public static void setSelectedItemOutlinePaint(final AbstractRenderer renderer, final DatasetSelectionExtension<?> ext, final Paint outlinePaint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
