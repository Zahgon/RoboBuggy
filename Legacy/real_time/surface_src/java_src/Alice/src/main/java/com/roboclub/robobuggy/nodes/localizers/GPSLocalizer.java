package com.roboclub.robobuggy.nodes.localizers;

import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.messages.GpsMeasurement;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyDecoratorNode;
import com.roboclub.robobuggy.nodes.baseNodes.NodeState;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import com.roboclub.robobuggy.ros.Subscriber;
import java.util.Date;

/**
 * {@link BuggyDecoratorNode} used create {@link PoseMessage}s based upon GPS
 * sensor input
 * <p>
 * This class isn't necessarily used in real time, but more as a guideline as to what
 * these localizers should look like.
 *
 * @author Zachary Dawson
 */
public final class GPSLocalizer extends BuggyDecoratorNode {

    private Publisher posePub;

    private LocTuple lastReading;

    /**
     * Construct a new {@link GPSLocalizer} object
     *
     * @param channel channel {@link NodeChannel} on which to broadcast status
     *                information about the node
     */
    public GPSLocalizer(NodeChannel channel) {
        super(new BuggyBaseNode(channel), "GPSLocalizer");
        lastReading = null;
        posePub = new Publisher(NodeChannel.POSE.getMsgPath());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected boolean startDecoratorNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected boolean shutdownDecoratorNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
