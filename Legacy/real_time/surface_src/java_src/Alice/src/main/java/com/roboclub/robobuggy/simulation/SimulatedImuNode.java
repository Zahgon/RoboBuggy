package com.roboclub.robobuggy.simulation;

import com.roboclub.robobuggy.messages.IMUAngularPositionMessage;
import com.roboclub.robobuggy.messages.ImuMeasurement;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.PeriodicNode;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;

/**
 * A simulated version of the imu for off board testing and gaining a better understanding of how the system works
 *
 * @author Trevor Decker
 */
public class SimulatedImuNode extends PeriodicNode {

    private Publisher imuPub = new Publisher(NodeChannel.IMU.getMsgPath());

    private Publisher imuRotPub = new Publisher(NodeChannel.IMU_ANG_POS.getMsgPath());

    private SimulatedBuggy simBuggy = SimulatedBuggy.getInstance();

    //degrees
    private double angleBias = 10.0;

    private double angleVariance = 1.0;

    /**
     * Constructor for the simulated imu node
     *
     * @param period how many milliseconds between new simulated imu messages
     */
    public SimulatedImuNode(int period) {
        super(new BuggyBaseNode(NodeChannel.IMU), period, "simulated_imu_node");
        simBuggy = SimulatedBuggy.getInstance();
        // TODO Auto-generated constructor stub
        resume();
    }

    @Override
    protected void update() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean startDecoratorNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean shutdownDecoratorNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
