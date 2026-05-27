package com.roboclub.robobuggy.ui;

import Jama.Matrix;
import com.roboclub.robobuggy.messages.DriveControlMessage;
import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.nodes.localizers.LocalizerUtil;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Subscriber;
import com.sun.javafx.geom.Vec2d;
import javax.swing.JButton;
import javax.swing.JSlider;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * pose viewer - has a world frame and a buggy relative to it
 */
public class PoseViewer extends RobobuggyGUIContainer {

    private Matrix view;

    private Matrix worldFrame;

    private ArrayList<Matrix> poses;

    private JButton zoomIn, zoomOut;

    private JSlider zoomMag;

    private int commtheta;

    private boolean showLatLon;

    /**
     * makes a new poseviewer
     *
     * @param poseChanel the chanel to publish on
     * @param latlon     if true coordinates are shown as latlon, othewise in meters
     */
    public PoseViewer(NodeChannel poseChanel, boolean latlon) {
        showLatLon = latlon;
        zoomIn = new JButton("+");
        zoomIn.setBounds(0, 0, 50, 50);
        zoomIn.setVisible(true);
        zoomIn.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        zoomOut = new JButton("-");
        zoomOut.setBounds(0, zoomIn.getY() + zoomIn.getHeight(), 50, 50);
        zoomOut.setVisible(true);
        zoomOut.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        this.addComponent(zoomIn, 0, 0, 0.1, 0.1);
        this.addComponent(zoomOut, 0, 0.1, 0.1, 0.1);
        poses = new ArrayList<Matrix>();
        double[][] viewArray = { { 1, 0, 0, 0 }, { 0, 1, 0, 0 }, { 0, 0, 1, 0 }, { 0, 0, 0, 1 } };
        view = new Matrix(viewArray);
        double[][] worldFrameArray = { { 1, 0, 0, 0 }, { 0, 1, 0, 0 }, { 0, 0, 1, 0 }, { 0, 0, 0, 1 } };
        new Subscriber("uiPoseViewer", poseChanel.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        new Subscriber("uiDriveAngle", NodeChannel.DRIVE_CTRL.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        worldFrame = new Matrix(worldFrameArray);
        //TODO add poses
    }

    /**
     * @param m matrix to project
     * @return the vec that is getting projected
     */
    public Vec2d projectToView(Matrix m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param g    the graphics instance to draw with
     * @param m    matrix to draw
     * @param name name of the matrix
     */
    public void drawMatrix(Graphics g, Matrix m, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double get2dth(Matrix m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void paintComponent(Graphics g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
