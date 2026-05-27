package com.roboclub.robobuggy.nodes.localizers;

import Jama.Matrix;
import com.roboclub.robobuggy.messages.EncoderMeasurement;
import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.messages.GpsMeasurement;
import com.roboclub.robobuggy.messages.SteeringMeasurement;
import com.roboclub.robobuggy.nodes.baseNodes.BuggyBaseNode;
import com.roboclub.robobuggy.nodes.baseNodes.PeriodicNode;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import com.roboclub.robobuggy.ros.Subscriber;
import java.util.Date;

/**
 * localizes using a kalman filter
 */
public class KfLocalizer extends PeriodicNode {

    private Publisher posePub;

    private Matrix state;

    private double lastEncoderReading;

    private long lastEncoderReadingTime;

    private Matrix covariance;

    private UTMTuple lastGPS;

    private Matrix motionMatrix;

    private Date mostRecentUpdateTime;

    private Matrix predictCovariance;

    private double wheelBase;

    /**
     * Constructor for the kfLocalizer, setup and starts the kf running at a
     * fixed period
     *
     * @param period the period in milliseconds between pose outputs of the kf
     */
    public KfLocalizer(int period) {
        super(new BuggyBaseNode(NodeChannel.POSE), period, "KF");
        posePub = new Publisher(NodeChannel.POSE.getMsgPath());
        // meters
        wheelBase = 1.13;
        double[][] startCovariance = { // x
        { 1, 0, 0, 0, 0, 0, 0 }, // y
        { 0, 1, 0, 0, 0, 0, 0 }, // x_b
        { 0, 0, 1, 0, 0, 0, 0 }, // y_b
        { 0, 0, 0, 1, 0, 0, 0 }, // th
        { 0, 0, 0, 0, 1, 0, 0 }, // th_dot
        { 0, 0, 0, 0, 0, 1, 0 }, // heading
        { 0, 0, 0, 0, 0, 0, 1 } };
        covariance = new Matrix(startCovariance);
        // state [x,y,x_b_dot,y_b_dot,th,th_dot,gamma]
        LocTuple startLatLng = new LocTuple(40.441670, -79.9416362);
        UTMTuple startUTM = LocalizerUtil.deg2UTM(startLatLng);
        lastGPS = startUTM;
        lastEncoderReadingTime = new Date().getTime();
        mostRecentUpdateTime = new Date();
        double startAngle = 250;
        double[][] start = { // X meters 0
        { startUTM.getEasting() }, // Y meters 1
        { startUTM.getNorthing() }, // x_b_dot 2
        { 0 }, // y_b_dot 3
        { 0 }, // th degree 4
        { startAngle }, // th_dot degrees/second 5
        { 0 }, // heading degree 6
        { 0 } };
        state = new Matrix(start);
        double[][] predictCovarianceArray = { // x
        { 1, 0, 0, 0, 0, 0, 0 }, // y
        { 0, 1, 0, 0, 0, 0, 0 }, // x_b
        { 0, 0, 1, 0, 0, 0, 0 }, // y_b
        { 0, 0, 0, 1, 0, 0, 0 }, // th
        { 0, 0, 0, 0, 1, 0, 0 }, // th_dot
        { 0, 0, 0, 0, 0, 1, 0 }, // heading
        { 0, 0, 0, 0, 0, 0, 1 } };
        predictCovariance = new Matrix(predictCovarianceArray);
        // Initialize subscriber to GPS measurements
        new Subscriber("htGpsLoc", NodeChannel.GPS.getMsgPath(), new MessageListener() {

            @Override
            public synchronized void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // TODO note that we will probably run into precision errors since the
        // changes are so small
        // would be good to batch up the encoder updates until we get a margin
        // that we know can be represented proeprly
        new Subscriber("htGpsLoc", NodeChannel.ENCODER.getMsgPath(), new MessageListener() {

            @Override
            public synchronized void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        new Subscriber("htGpsLoc", NodeChannel.STEERING.getMsgPath(), new MessageListener() {

            @Override
            public synchronized void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        resume();
    }

    private synchronized void updateStep(Matrix observationMatrix, Matrix measurement, Matrix updateCovariance) {
        predictStep();
        // Matrix update = observationMatrix.times(state);
        Matrix inovation = measurement.minus(observationMatrix.times(state));
        for (int i = 4; i < 7; i++) {
            if (inovation.get(i, 0) > 180) {
                inovation.set(i, 0, -360 + inovation.get(i, 0));
            } else if (inovation.get(i, 0) < -180) {
                inovation.set(i, 0, 360 + inovation.get(i, 0));
            }
        }
        // Matrix innovation2 =
        // observationMatrix.minus(measurement.times(state));
        // Matrix inovation = (innovation.normF() > innovation2.normF()) ?
        // innovation2 : innovation;
        Matrix innovationCovariance = observationMatrix.times(covariance).times(observationMatrix.transpose()).plus(updateCovariance);
        Matrix kalmanGain = covariance.times(observationMatrix.transpose()).times(innovationCovariance.inverse());
        state = state.plus(kalmanGain.times(inovation));
        covariance = (Matrix.identity(covariance.getRowDimension(), covariance.getColumnDimension()).minus(kalmanGain.times(observationMatrix)));
    }

    @Override
    protected synchronized void update() {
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

    /**
     * TODO
     */
    // TODO
    private synchronized void predictStep() {
        Date now = new Date();
        double diff = (now.getTime() - mostRecentUpdateTime.getTime()) / 1000.0;
        mostRecentUpdateTime = now;
        double th = Math.toRadians(state.get(4, 0));
        double heading = Math.toRadians(state.get(6, 0));
        double[][] motionModel = { // x y x_b y_b th th_dot heading
        // x
        { 1, 0, Math.cos(th) * diff, -Math.sin(th) * diff, 0, 0, 0 }, // y
        { 0, 1, Math.sin(th) * diff, Math.cos(th) * diff, 0, 0, 0 }, // x_b
        { 0, 0, 1, 0, 0, 0, 0 }, // y_b
        { 0, 0, 0, 1, 0, 0, 0 }, // th
        { 0, 0, 0, 0, 1, diff, 0 }, { 0, 0, 180 / (Math.PI * (wheelBase / Math.sin(heading))), 0, 0, 0, // th_dot
        0 }, // heading
        { 0, 0, 0, 0, 0, 0, 1 } };
        motionMatrix = new Matrix(motionModel);
        state = motionMatrix.times(state);
        covariance = predictCovariance.times(covariance).times(predictCovariance.transpose());
        for (int i = 4; i < 7; i++) {
            while (state.get(i, 0) < -180) {
                state.set(i, 0, state.get(i, 0) + 360);
            }
            while (state.get(i, 0) > 180) {
                state.set(i, 0, state.get(i, 0) - 360);
            }
        }
    }
}
