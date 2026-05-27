package com.roboclub.robobuggy.ui;

import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import javax.swing.JFrame;
import java.awt.event.WindowEvent;
import java.util.HashMap;

/**
 * {@link JFrame} used to represent the robobuggy gui
 *
 * @author Trevor Decker
 * @author Kevin Brennan
 * @version 0.5
 *          <p>
 *          CHANGELOG: NONE
 *          <p>
 *          DESCRIPTION: This class is the top level controller for the graphical user interface displayed to the user
 */
public final class Gui extends JFrame {

    private static final long serialVersionUID = 670947948979376738L;

    //The windowList is a list of all of the windows that are a part of the gui
    private HashMap<Integer, RobobuggyJFrame> windowMap;

    private int currentWindowId;

    private static Gui instance;

    /**
     * Enum of {@link Gui} publisher and subscriber topics
     */
    public enum GuiPubSubTopics {

        GUI_LOG_BUTTON_UPDATED
    }

    /**
     * Repaints all objects in the {@link Gui}
     */
    public void fixPaint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a reference to the one instance of the {@link Gui}.
     * If none exists, one will be constructed.
     *
     * @return a reference to the one instance of the {@link Gui}
     */
    public static synchronized Gui getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a new {@link Gui} object
     */
    private Gui() {
        new RobobuggyLogicNotification("StartingGUI", RobobuggyMessageLevel.NOTE);
        windowMap = new HashMap<>();
        currentWindowId = -1;
    }

    /**
     * Adds a new window to the
     *
     * @param newWindow the window you want added
     * @return a unique reference number to the window for access later
     */
    public synchronized int addWindow(RobobuggyJFrame newWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * gets a reference to a particular frame of the window
     *
     * @param windowReference the reference to receive
     * @return the requested frames reference
     */
    public synchronized RobobuggyJFrame getWindow(int windowReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * removes a reference to a particular frame of the window
     *
     * @param windowReference the reference to remove
     * @return
     */
    public synchronized void deleteWindow(int windowReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Closes the {@link Gui}
     */
    public static synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
