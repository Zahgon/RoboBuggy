package com.roboclub.robobuggy.ui;

import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.messages.ImuMeasurement;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Subscriber;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;

/**
 * Creates a panel for visualizing the IMU results
 *
 * @author davidneiman
 */
public class ImuVisualPanel extends JPanel {

    //Variables go here
    //This probably should be changed
    private static final long serialVersionUID = 42L;

    private double yaw = 0, pitch = 0, roll = 0;

    private double sideLength;

    private boolean setup;

    private int frameWidth;

    private int frameHeight;

    private BufferedImage background;

    //It'll need a subscriber eventually
    //Modified from GpsPanel
    //this subscriber is used to generate callbacks
    @SuppressWarnings("unused")
    private Subscriber imuSub;

    /**
     * Creates an IMU panel
     */
    public ImuVisualPanel() {
        try {
            background = ImageIO.read(new File("images/background.png"));
        } catch (Exception e) {
            new RobobuggyLogicNotification("Unable to read background image!", RobobuggyMessageLevel.WARNING);
        }
        setup = false;
        imuSub = new Subscriber("uiImu", NodeChannel.IMU.getMsgPath(), new MessageListener() {

            @Override
            public void actionPerformed(String topicName, Message m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private void setup() {
        frameWidth = getWidth();
        frameHeight = getHeight();
        sideLength = 0.4 * Math.min(frameWidth, frameHeight);
    }

    private void rotateYPR(double[] xyz, double yaw, double pitch, double roll) {
        //I assume positive yaw is a right turn
        //positive pitch is upward
        //and positive roll is right side down
        //as per Wikipedia's definition
        //I define +x as to the right on screen, +y as down on screen, and +z as out of the screen
        //I assume the buggy is facing right (+x direction)
        //Also, I'm using aliasing intentionally here
        //Can I really just keep applying transformations in series like this?
        //Do yaw:
        double temp = xyz[0] * Math.cos(yaw) - xyz[2] * Math.sin(yaw);
        xyz[2] = xyz[2] * Math.cos(yaw) + xyz[0] * Math.sin(yaw);
        xyz[0] = temp;
        //Yaw done
        //Do pitch:
        //Remember, +y is DOWN!!!
        temp = xyz[0] * Math.cos(pitch) + xyz[1] * Math.sin(pitch);
        xyz[1] = xyz[1] * Math.cos(pitch) - xyz[0] * Math.sin(pitch);
        xyz[0] = temp;
        //Pitch done (though possibly incorrect)
        //Do roll:
        temp = xyz[1] * Math.cos(roll) + xyz[2] * Math.sin(roll);
        xyz[2] = xyz[2] * Math.cos(roll) - xyz[1] * Math.sin(roll);
        xyz[1] = temp;
        //Roll done
    }

    private void drawSide(Graphics2D g2d, double[] i1, double[] i2) {
        //Assumes the input values are relative to the upper left corner
        //Should always be less than 1!!!
        double scalescale = 0.1;
        //NO ALIASING!!!
        double[] p1 = Arrays.copyOf(i1, 3);
        double[] p2 = Arrays.copyOf(i2, 3);
        //Scale x1,y1 relative to z1
        //Get z between +/-sqrt(3)
        p1[2] /= sideLength;
        //Scale that interval if needed
        p1[2] *= scalescale;
        //Shift that interval so it's centered at 1
        p1[2]++;
        p1[0] *= p1[2];
        //If larger z, scale the x and y so it looks like it's in perspective
        p1[1] *= p1[2];
        //Scale x2,y2 relative to z2
        p2[2] /= sideLength;
        //Scale that interval if needed
        p2[2] *= scalescale;
        //Shift that interval so it's centered at 1
        p2[2]++;
        p2[0] *= p2[2];
        //Scale x and y
        p2[1] *= p2[2];
        //After scaling, center the drawing
        p1[0] += 0.5 * frameWidth;
        //Remember, +y is down...
        p2[0] += 0.5 * frameWidth;
        p1[1] += 0.5 * frameHeight;
        p2[1] += 0.5 * frameHeight;
        //Now actually draw it
        g2d.drawLine((int) p1[0], (int) p1[1], (int) p2[0], (int) p2[1]);
    }

    @Override
    public void paintComponent(Graphics g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    /**/
}
