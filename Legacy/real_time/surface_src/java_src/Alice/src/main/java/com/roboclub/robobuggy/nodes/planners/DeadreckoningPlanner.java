package com.roboclub.robobuggy.nodes.planners;

import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.ros.NodeChannel;

/**
 * Created by vivaanbahl on 1/27/16.
 */
public class DeadreckoningPlanner extends PathPlannerNode {

    private double currentCommandedSteeringAngle = 0;

    /**
     * Construct a new {@link PathPlannerNode}
     *
     * @param channel {@link NodeChannel} on which to broadcast status
     *                information about the node
     */
    public DeadreckoningPlanner(NodeChannel channel) {
        super(channel);
    }

    @Override
    protected void updatePositionEstimate(GPSPoseMessage m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected double getCommandedSteeringAngle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean getDeployBrakeValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
