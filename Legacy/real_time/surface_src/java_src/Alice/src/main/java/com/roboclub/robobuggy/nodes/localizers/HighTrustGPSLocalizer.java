package com.roboclub.robobuggy.nodes.localizers;

import Jama.Matrix;
import com.roboclub.robobuggy.main.Util;
import com.roboclub.robobuggy.messages.EncoderMeasurement;
import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.messages.GpsMeasurement;
import com.roboclub.robobuggy.messages.IMUAngularPositionMessage;
import com.roboclub.robobuggy.messages.SteeringMeasurement;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.Node;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import com.roboclub.robobuggy.ros.Subscriber;
import java.util.Date;

/**
 * This class runs a Node that will build a fused position estimate by trusting all new GPS measurements completely
 *
 * @author Trevor Decker
 */
public class HighTrustGPSLocalizer implements Node {

    private double buggyFrameGpsX;

    private double buggyFrameGpsY;

    private double buggyFrameRotZ;

    private double lastEncoderReading;

    private double buggySteeringAngle;

    private double oldGPSX = 0.0;

    private double oldGPSY = 0.0;

    private Publisher posePub;

    /**
     * Constructor for the High Trust Localizer which will initialize the system to an identity (zero position)
     */
    public HighTrustGPSLocalizer() {
        //init values
        buggyFrameGpsX = 0.0;
        buggyFrameGpsY = 0.0;
        buggyFrameRotZ = 0.0;
        // wheel direction in buggy frame
        buggySteeringAngle = 0.0;
        lastEncoderReading = 0.0;
        posePub = new Publisher(NodeChannel.POSE.getMsgPath());
        //Read all the steering messages we're getting and adjust our stored steering angle accordingly
        new Subscriber("htGpsLoc", NodeChannel.STEERING.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        //Initialize subscriber to GPS measurements
        new Subscriber("htGpsLoc", NodeChannel.GPS.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        new Subscriber("HighTrustGpsLoc", NodeChannel.IMU_ANG_POS.getMsgPath(), ((topicName, m) -> {
            IMUAngularPositionMessage mes = ((IMUAngularPositionMessage) m);
            //            double y = mes.getRot()[0][1];
            //            double x = mes.getRot()[0][0];
            //
            //          buggyFrameRotZ = Util.normalizeAngleDeg(-Math.toDegrees(Math.atan2(y, x))+90);
            Matrix r = new Matrix(mes.getRot());
            double[][] xVec = { { 1 }, { 0 }, { 0 } };
            double[][] yVec = { { 0 }, { 1 }, { 0 } };
            double x = r.times(new Matrix(xVec)).get(0, 0);
            double y = r.times(new Matrix(yVec)).get(0, 0);
            buggyFrameRotZ = Util.normalizeAngleDeg(Math.toDegrees(-Math.atan2(y, x)) + 90);
            publishUpdate();
        }));
        //Update our position based on encoder readings
        // TODO note that we will probably run into precision errors since the changes are so small
        // would be good to batch up the encoder updates until we get a margin that we know can be represented proeprly
        new Subscriber("htGpsLoc", NodeChannel.ENCODER.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private void publishUpdate() {
        posePub.publish(new GPSPoseMessage(new Date(), buggyFrameGpsY, buggyFrameGpsX, buggyFrameRotZ));
    }

    @Override
    public boolean startNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setName(String newName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
