package com.roboclub.robobuggy.simulation;

import com.roboclub.robobuggy.messages.EncoderMeasurement;
import com.roboclub.robobuggy.messages.ImuMeasurement;
import com.roboclub.robobuggy.messages.SteeringMeasurement;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.PeriodicNode;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;

//import javafx.scene.control.ButtonBar.ButtonData;
/**
 * synthesizes values so that we can test without the actual peripherals
 */
public class SimulationPlayer extends PeriodicNode {

    /**
     * instantiates a simulationplayer
     */
    public SimulationPlayer() {
        //TODO figure out why this can't run faster
        super(new BuggyBaseNode(NodeChannel.SIMULATION), 1000, "simulation_player");
        //	posePub = new Publisher(NodeChannel.POSE.getMsgPath());
        Publisher posePub;
        Publisher encoderPub = new Publisher(NodeChannel.ENCODER.getMsgPath());
        Publisher steeringPub = new Publisher(NodeChannel.STEERING.getMsgPath());
        Publisher imuPub = new Publisher(NodeChannel.IMU.getMsgPath());
        Thread thread = new Thread() {

            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        thread.start();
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
