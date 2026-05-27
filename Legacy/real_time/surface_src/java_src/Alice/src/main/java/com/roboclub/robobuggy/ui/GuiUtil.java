package com.roboclub.robobuggy.ui;

import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import java.awt.Component;
import java.awt.Container;

/**
 * This is a helper class for the gui containing commonly used gui related helper function
 *
 * @author Trevor Decker
 */
public class GuiUtil {

    /**
     * This functions splits the current {@link Gui} pane into the given
     * number of rows and columns
     *
     * @param rows     number of rows
     * @param cols     number of columns
     * @param startRow the row to start populating
     * @param startCol the column to start populating
     * @param stopRow  the row to stop populating at
     * @param stopCol  the column to stop populating at
     * @param comp     the component you are making a subplot of
     * @param pane     the container containing the objects to draw
     */
    public static void subPlot(int rows, int cols, int startRow, int startCol, int stopRow, int stopCol, Component comp, Container pane) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
