package com.roboclub.robobuggy.simulation;

import com.roboclub.robobuggy.main.Util;
import com.roboclub.robobuggy.map.So2Pose;
import com.roboclub.robobuggy.messages.BrakeControlMessage;
import com.roboclub.robobuggy.messages.DriveControlMessage;
import com.roboclub.robobuggy.messages.EncoderMeasurement;
import com.roboclub.robobuggy.messages.SteeringMeasurement;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.PeriodicNode;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import com.roboclub.robobuggy.ros.Subscriber;

/**
 * This node listens to commands from  topics and produces messages similar to what the RBSM node would do
 * based on a model of how the buggy behaves
 *
 * @author Trevor Decker
 */
public class SimulatedRBSMNode extends PeriodicNode {

    //for determining the encoder and commanded angle based on the
    //transform between the current pose and the last pose
    private So2Pose lastPose = new So2Pose(0, 0, 0);

    private double encoderDistance = 0;

    private Publisher messagePubEnc;

    private Publisher messagePubControllerSteering;

    private Publisher messagePubBrakeState;

    private Publisher messagePubSteering;

    private double commandedAngle = 0;

    private boolean commandedBrakeEngaged = true;

    /**
     * The constructor for the simulatedRBSMNode
     */
    public SimulatedRBSMNode() {
        super(new BuggyBaseNode(NodeChannel.ENCODER), 100, "simulated_rbsm_node");
        SimulatedBuggy simBuggy = SimulatedBuggy.getInstance();
        // TODO Auto-generated constructor stub
        messagePubEnc = new Publisher(NodeChannel.ENCODER.getMsgPath());
        messagePubControllerSteering = new Publisher(NodeChannel.STEERING_COMMANDED.getMsgPath());
        messagePubBrakeState = new Publisher(NodeChannel.BRAKE_STATE.getMsgPath());
        messagePubSteering = new Publisher(NodeChannel.STEERING.getMsgPath());
        //changes the angle that we are attempting to drive at based on the commanded angle messages we are getting
        //Initialize subscribers to commanded angle and brakes state
        new Subscriber("simRbsmNode", NodeChannel.DRIVE_CTRL.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        new Subscriber("simRbsmNode", NodeChannel.BRAKE_CTRL.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        //needed to start the node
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
