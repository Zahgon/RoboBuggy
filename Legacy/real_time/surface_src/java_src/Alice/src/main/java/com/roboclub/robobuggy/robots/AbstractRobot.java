package com.roboclub.robobuggy.robots;

import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.main.RosMaster;
import com.roboclub.robobuggy.ros.Node;
import java.util.LinkedList;
import java.util.List;

/**
 * A class that encodes the minimum functions need to represent a robot which is much like a ros launch file in normal ros
 *
 * @author Trevor Decker
 */
public abstract class AbstractRobot implements RosMaster {

    protected List<Node> nodeList;

    /**
     * ********************************** Set of all public functions *******************************
     */
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean shutDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Starts all of the nodes of the {@link Robot}
     *
     * @return true iff all the nodes are started successfully
     */
    @Override
    public boolean startNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Node> getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AbstractRobot() {
        nodeList = new LinkedList<>();
    }
    /**
     * note all subclasses need to implement a static method that will get the robot
     */
}
