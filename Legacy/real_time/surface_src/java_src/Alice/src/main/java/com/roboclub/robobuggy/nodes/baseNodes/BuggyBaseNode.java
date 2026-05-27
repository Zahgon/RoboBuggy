package com.roboclub.robobuggy.nodes.baseNodes;

import com.roboclub.robobuggy.messages.StateMessage;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Base implementation of a Buggy {@link BuggyNode} to be decorated
 * with {@link BuggyDecoratorNode}s according to the decorator pattern.
 * The {@link BuggyBaseNode} implements the functionality for health/status
 * monitoring.
 *
 * @author Zachary Dawson
 */
public class BuggyBaseNode implements BuggyNode {

    private String name;

    private static final long WATCHDOG_PERIOD = 2000;

    private Publisher statePub;

    private NodeState state;

    private Long lastUpdate;

    private Timer timer;

    /**
     * Construct a new {@link BuggyBaseNode}
     *
     * @param nodeChannel {@link NodeChannel} for the node being created
     */
    public BuggyBaseNode(NodeChannel nodeChannel) {
        statePub = new Publisher(nodeChannel.getStatePath());
        state = NodeState.NOT_IN_USE;
        lastUpdate = 0L;
        TimerTask timerTask = new UpdateTask();
        timer = new Timer(true);
        timer.scheduleAtFixedRate(timerTask, 0, WATCHDOG_PERIOD);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean startNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setNodeState(NodeState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Task used to call the update method
     */
    private class UpdateTask extends TimerTask {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * used for updating the name by which this node is known
     *
     * @param newName the new name for this node
     */
    public void setName(String newName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * gives access to the current value of this nodes name
     *
     * @return the name of the node
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
