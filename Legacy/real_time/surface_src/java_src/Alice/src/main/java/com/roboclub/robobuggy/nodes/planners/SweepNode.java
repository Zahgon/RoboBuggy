package com.roboclub.robobuggy.nodes.planners;

import com.roboclub.robobuggy.messages.BrakeControlMessage;
import com.roboclub.robobuggy.messages.DriveControlMessage;
import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import java.util.Date;

/**
 * Created by vivaanbahl on 1/27/16.
 */
public class SweepNode extends PathPlannerNode {

    private double currentCommandedSteeringAngle = 0;

    private static final double STEERING_ANGLE_LOWER_BOUND = Math.toRadians(-20);

    private static final double STEERING_ANGLE_UPPER_BOUND = Math.toRadians(20);

    private static final double STEERING_ANGLE_INCREMENT = Math.toRadians(1);

    private Publisher steeringPublisher;

    private Publisher brakePublisher;

    private Thread t1;

    /**
     * Construct a new {@link PathPlannerNode}
     *
     * @param channel {@link NodeChannel} on which to broadcast status
     *                information about the node
     */
    public SweepNode(NodeChannel channel) {
        super(channel);
        steeringPublisher = new Publisher(NodeChannel.DRIVE_CTRL.getMsgPath());
        brakePublisher = new Publisher(NodeChannel.BRAKE_CTRL.getMsgPath());
        t1 = new Thread(new Runnable() {

            private boolean sweepUp = false;

            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        t1.start();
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

    /**
     * {@inheritDoc}
     */
    @Override
    protected final boolean shutdownDecoratorNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
