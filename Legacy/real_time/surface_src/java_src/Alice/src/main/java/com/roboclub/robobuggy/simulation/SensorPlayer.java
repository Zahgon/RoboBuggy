package com.roboclub.robobuggy.simulation;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.roboclub.robobuggy.main.RobobuggyConfigFile;
import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.main.Util;
import com.roboclub.robobuggy.messages.BaseMessage;
import com.roboclub.robobuggy.messages.BrakeControlMessage;
import com.roboclub.robobuggy.messages.BrakeMessage;
import com.roboclub.robobuggy.messages.DriveControlMessage;
import com.roboclub.robobuggy.messages.EncoderMeasurement;
import com.roboclub.robobuggy.messages.FingerPrintMessage;
import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.messages.GpsMeasurement;
import com.roboclub.robobuggy.messages.GuiLoggingButtonMessage;
import com.roboclub.robobuggy.messages.ImuMeasurement;
import com.roboclub.robobuggy.messages.MagneticMeasurement;
import com.roboclub.robobuggy.messages.RemoteWheelAngleRequest;
import com.roboclub.robobuggy.messages.ResetMessage;
import com.roboclub.robobuggy.messages.RobobuggyLogicNotificationMeasurement;
import com.roboclub.robobuggy.messages.StateMessage;
import com.roboclub.robobuggy.messages.SteeringMeasurement;
import com.roboclub.robobuggy.messages.WheelAngleCommandMeasurement;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.NodeChannel;
import com.roboclub.robobuggy.ros.Publisher;
import com.roboclub.robobuggy.ros.Subscriber;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;

/**
 * Class used for playing back old log files. It does this by reading BuggyROS
 * messages stored in the log file and reinjecting them into the BuggyROS network.
 */
@Deprecated
public class SensorPlayer extends Thread {

    private String path;

    private boolean isPaused = false;

    private double playbackSpeed;

    private Publisher imuPub;

    private Publisher magPub;

    private Publisher gpsPub;

    private Publisher encoderPub;

    private Publisher brakePub;

    private Publisher steeringPub;

    private Publisher loggingButtonPub;

    private Publisher logicNotificationPub;

    // ---- Log File Defaults ----
    private static final String TERMINATING_VERSION_ID = "STOP";

    /**
     * Construct a new {@link SensorPlayer} object
     *
     * @param filePath      {@link String} of the name and location of the log file
     * @param playbackSpeed the initial playback speed
     */
    public SensorPlayer(String filePath, int playbackSpeed) {
        this.playbackSpeed = playbackSpeed;
        imuPub = new Publisher(NodeChannel.IMU.getMsgPath());
        magPub = new Publisher(NodeChannel.IMU_MAGNETIC.getMsgPath());
        gpsPub = new Publisher(NodeChannel.GPS.getMsgPath());
        encoderPub = new Publisher(NodeChannel.ENCODER.getMsgPath());
        brakePub = new Publisher(NodeChannel.BRAKE_STATE.getMsgPath());
        steeringPub = new Publisher(NodeChannel.STEERING_COMMANDED.getMsgPath());
        loggingButtonPub = new Publisher(NodeChannel.GUI_LOGGING_BUTTON.getMsgPath());
        logicNotificationPub = new Publisher(NodeChannel.LOGIC_NOTIFICATION.getMsgPath());
        new RobobuggyLogicNotification("initializing the SensorPlayer", RobobuggyMessageLevel.NOTE);
        path = filePath;
        File f = new File(path);
        if (!f.exists()) {
            new RobobuggyLogicNotification("File doesn't exist!", RobobuggyMessageLevel.EXCEPTION);
        }
        setupPlaybackTrigger();
        JsonObject logFile = null;
        try {
            logFile = Util.readJSONFile(path);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        if (!PlayBackUtil.validateLogFileMetadata(logFile)) {
            new RobobuggyLogicNotification("Log file doesn't have the proper header metadata!", RobobuggyMessageLevel.EXCEPTION);
            return;
        }
    }

    /**
     * Sets up the playback trigger - hitting the start button will go through 1 iteration of a log file
     */
    public void setupPlaybackTrigger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * gets the new playback speed from the GUI and puts it into playbackSpeed
     */
    public void getNewPlaybackSpeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
