package com.roboclub.robobuggy.ui;

import javax.swing.JPanel;
import java.awt.Component;
import java.util.ArrayList;

/**
 * The JFrame container for the GUI
 */
public class RobobuggyGUIContainer extends JPanel {

    /**
     */
    private static final long serialVersionUID = -7096009898048816618L;

    /**
     * *************************
     *  internal variables
     * ********************************
     */
    private ArrayList<ComponentData> components = new ArrayList<ComponentData>();

    protected String name = "unknown";

    //how wide in pixels that the component should be drawn as
    private int thisComponentWidth = 0;

    //how tall in pixels that the component should be drawn as
    private int thisComponentHeight = 0;

    /**
     * ************************
     *  class public methods
     * *******************************
     */
    public void updateSizing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a component to the screen, with percentages as to where it is on screen
     *
     * @param newComponent     the component to add
     * @param percentageLeft   the percentage from the left
     * @param percentageTop    the percentage from the top
     * @param percentageWidth  the percentage of the frame for the width
     * @param percentageHeight the percentage of the frame for the height
     */
    public void addComponent(Component newComponent, double percentageLeft, double percentageTop, double percentageWidth, double percentageHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
