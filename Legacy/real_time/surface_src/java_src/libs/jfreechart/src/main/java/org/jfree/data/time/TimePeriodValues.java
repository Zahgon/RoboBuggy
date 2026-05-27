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
 * ---------------------
 * TimePeriodValues.java
 * ---------------------
 * (C) Copyright 2003-2012, by Object Refinery Limited.
 *
 * Original Author:  David Gilbert (for Object Refinery Limited);
 * Contributor(s):   -;
 *
 * Changes
 * -------
 * 22-Apr-2003 : Version 1 (DG);
 * 30-Jul-2003 : Added clone and equals methods while testing (DG);
 * 11-Mar-2005 : Fixed bug in bounds recalculation - see bug report
 *               1161329 (DG);
 * ------------- JFREECHART 1.0.x ---------------------------------------------
 * 03-Oct-2006 : Fixed NullPointerException in equals(), fire change event in
 *               add() method, updated API docs (DG);
 * 07-Apr-2008 : Fixed bug with maxMiddleIndex in updateBounds() (DG);
 * 17-Jun-2012 : Removed JCommon dependencies (DG);
 *
 */
package org.jfree.data.time;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jfree.chart.util.ObjectUtils;
import org.jfree.data.general.Series;
import org.jfree.data.general.SeriesChangeEvent;
import org.jfree.data.general.SeriesException;

/**
 * A structure containing zero, one or many {@link TimePeriodValue} instances.
 * The time periods can overlap, and are maintained in the order that they are
 * added to the collection.
 * <p>
 * This is similar to the {@link TimeSeries} class, except that the time
 * periods can have irregular lengths.
 */
public class TimePeriodValues extends Series implements Serializable {

    /**
     * For serialization.
     */
    static final long serialVersionUID = -2210593619794989709L;

    /**
     * Default value for the domain description.
     */
    protected static final String DEFAULT_DOMAIN_DESCRIPTION = "Time";

    /**
     * Default value for the range description.
     */
    protected static final String DEFAULT_RANGE_DESCRIPTION = "Value";

    /**
     * A description of the domain.
     */
    private String domain;

    /**
     * A description of the range.
     */
    private String range;

    /**
     * The list of data pairs in the series.
     */
    private List<TimePeriodValue> data;

    /**
     * Index of the time period with the minimum start milliseconds.
     */
    private int minStartIndex = -1;

    /**
     * Index of the time period with the maximum start milliseconds.
     */
    private int maxStartIndex = -1;

    /**
     * Index of the time period with the minimum middle milliseconds.
     */
    private int minMiddleIndex = -1;

    /**
     * Index of the time period with the maximum middle milliseconds.
     */
    private int maxMiddleIndex = -1;

    /**
     * Index of the time period with the minimum end milliseconds.
     */
    private int minEndIndex = -1;

    /**
     * Index of the time period with the maximum end milliseconds.
     */
    private int maxEndIndex = -1;

    /**
     * Creates a new (empty) collection of time period values.
     *
     * @param name  the name of the series (<code>null</code> not permitted).
     */
    public TimePeriodValues(String name) {
        this(name, DEFAULT_DOMAIN_DESCRIPTION, DEFAULT_RANGE_DESCRIPTION);
    }

    /**
     * Creates a new time series that contains no data.
     * <P>
     * Descriptions can be specified for the domain and range.  One situation
     * where this is helpful is when generating a chart for the time series -
     * axis labels can be taken from the domain and range description.
     *
     * @param name  the name of the series (<code>null</code> not permitted).
     * @param domain  the domain description.
     * @param range  the range description.
     */
    public TimePeriodValues(String name, String domain, String range) {
        super(name);
        this.domain = domain;
        this.range = range;
        this.data = new ArrayList<TimePeriodValue>();
    }

    /**
     * Returns the domain description.
     *
     * @return The domain description (possibly <code>null</code>).
     *
     * @see #getRangeDescription()
     * @see #setDomainDescription(String)
     */
    public String getDomainDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the domain description and fires a property change event (with the
     * property name <code>Domain</code> if the description changes).
     *
     * @param description  the new description (<code>null</code> permitted).
     *
     * @see #getDomainDescription()
     */
    public void setDomainDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the range description.
     *
     * @return The range description (possibly <code>null</code>).
     *
     * @see #getDomainDescription()
     * @see #setRangeDescription(String)
     */
    public String getRangeDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the range description and fires a property change event with the
     * name <code>Range</code>.
     *
     * @param description  the new description (<code>null</code> permitted).
     *
     * @see #getRangeDescription()
     */
    public void setRangeDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of items in the series.
     *
     * @return The item count.
     */
    @Override
    public int getItemCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns one data item for the series.
     *
     * @param index  the item index (in the range <code>0</code> to
     *     <code>getItemCount() - 1</code>).
     *
     * @return One data item for the series.
     */
    public TimePeriodValue getDataItem(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the time period at the specified index.
     *
     * @param index  the item index (in the range <code>0</code> to
     *     <code>getItemCount() - 1</code>).
     *
     * @return The time period at the specified index.
     *
     * @see #getDataItem(int)
     */
    public TimePeriod getTimePeriod(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the value at the specified index.
     *
     * @param index  the item index (in the range <code>0</code> to
     *     <code>getItemCount() - 1</code>).
     *
     * @return The value at the specified index (possibly <code>null</code>).
     *
     * @see #getDataItem(int)
     */
    public Number getValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a data item to the series and sends a {@link SeriesChangeEvent} to
     * all registered listeners.
     *
     * @param item  the item (<code>null</code> not permitted).
     */
    public void add(TimePeriodValue item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update the index values for the maximum and minimum bounds.
     *
     * @param period  the time period.
     * @param index  the index of the time period.
     */
    private void updateBounds(TimePeriod period, int index) {
        long start = period.getStart().getTime();
        long end = period.getEnd().getTime();
        long middle = start + ((end - start) / 2);
        if (this.minStartIndex >= 0) {
            long minStart = getDataItem(this.minStartIndex).getPeriod().getStart().getTime();
            if (start < minStart) {
                this.minStartIndex = index;
            }
        } else {
            this.minStartIndex = index;
        }
        if (this.maxStartIndex >= 0) {
            long maxStart = getDataItem(this.maxStartIndex).getPeriod().getStart().getTime();
            if (start > maxStart) {
                this.maxStartIndex = index;
            }
        } else {
            this.maxStartIndex = index;
        }
        if (this.minMiddleIndex >= 0) {
            long s = getDataItem(this.minMiddleIndex).getPeriod().getStart().getTime();
            long e = getDataItem(this.minMiddleIndex).getPeriod().getEnd().getTime();
            long minMiddle = s + (e - s) / 2;
            if (middle < minMiddle) {
                this.minMiddleIndex = index;
            }
        } else {
            this.minMiddleIndex = index;
        }
        if (this.maxMiddleIndex >= 0) {
            long s = getDataItem(this.maxMiddleIndex).getPeriod().getStart().getTime();
            long e = getDataItem(this.maxMiddleIndex).getPeriod().getEnd().getTime();
            long maxMiddle = s + (e - s) / 2;
            if (middle > maxMiddle) {
                this.maxMiddleIndex = index;
            }
        } else {
            this.maxMiddleIndex = index;
        }
        if (this.minEndIndex >= 0) {
            long minEnd = getDataItem(this.minEndIndex).getPeriod().getEnd().getTime();
            if (end < minEnd) {
                this.minEndIndex = index;
            }
        } else {
            this.minEndIndex = index;
        }
        if (this.maxEndIndex >= 0) {
            long maxEnd = getDataItem(this.maxEndIndex).getPeriod().getEnd().getTime();
            if (end > maxEnd) {
                this.maxEndIndex = index;
            }
        } else {
            this.maxEndIndex = index;
        }
    }

    /**
     * Recalculates the bounds for the collection of items.
     */
    private void recalculateBounds() {
        this.minStartIndex = -1;
        this.minMiddleIndex = -1;
        this.minEndIndex = -1;
        this.maxStartIndex = -1;
        this.maxMiddleIndex = -1;
        this.maxEndIndex = -1;
        for (int i = 0; i < this.data.size(); i++) {
            TimePeriodValue tpv = this.data.get(i);
            updateBounds(tpv.getPeriod(), i);
        }
    }

    /**
     * Adds a new data item to the series and sends a {@link SeriesChangeEvent}
     * to all registered listeners.
     *
     * @param period  the time period (<code>null</code> not permitted).
     * @param value  the value.
     *
     * @see #add(TimePeriod, Number)
     */
    public void add(TimePeriod period, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a new data item to the series and sends a {@link SeriesChangeEvent}
     * to all registered listeners.
     *
     * @param period  the time period (<code>null</code> not permitted).
     * @param value  the value (<code>null</code> permitted).
     */
    public void add(TimePeriod period, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates (changes) the value of a data item and sends a
     * {@link SeriesChangeEvent} to all registered listeners.
     *
     * @param index  the index of the data item to update.
     * @param value  the new value (<code>null</code> not permitted).
     */
    public void update(int index, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Deletes data from start until end index (end inclusive) and sends a
     * {@link SeriesChangeEvent} to all registered listeners.
     *
     * @param start  the index of the first period to delete.
     * @param end  the index of the last period to delete.
     */
    public void delete(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tests the series for equality with another object.
     *
     * @param obj  the object (<code>null</code> permitted).
     *
     * @return <code>true</code> or <code>false</code>.
     */
    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a hash code value for the object.
     *
     * @return The hashcode
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a clone of the collection.
     * <P>
     * Notes:
     * <ul>
     *   <li>no need to clone the domain and range descriptions, since String
     *       object is immutable;</li>
     *   <li>we pass over to the more general method createCopy(start, end).
     *   </li>
     * </ul>
     *
     * @return A clone of the time series.
     *
     * @throws CloneNotSupportedException if there is a cloning problem.
     */
    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new instance by copying a subset of the data in this
     * collection.
     *
     * @param start  the index of the first item to copy.
     * @param end  the index of the last item to copy.
     *
     * @return A copy of a subset of the items.
     *
     * @throws CloneNotSupportedException if there is a cloning problem.
     */
    public TimePeriodValues createCopy(int start, int end) throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the index of the time period with the minimum start milliseconds.
     *
     * @return The index.
     */
    public int getMinStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the index of the time period with the maximum start milliseconds.
     *
     * @return The index.
     */
    public int getMaxStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the index of the time period with the minimum middle
     * milliseconds.
     *
     * @return The index.
     */
    public int getMinMiddleIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the index of the time period with the maximum middle
     * milliseconds.
     *
     * @return The index.
     */
    public int getMaxMiddleIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the index of the time period with the minimum end milliseconds.
     *
     * @return The index.
     */
    public int getMinEndIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the index of the time period with the maximum end milliseconds.
     *
     * @return The index.
     */
    public int getMaxEndIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
