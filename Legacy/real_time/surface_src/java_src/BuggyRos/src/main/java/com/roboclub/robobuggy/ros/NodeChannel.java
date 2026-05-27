package com.roboclub.robobuggy.ros;

import java.util.ArrayList;

public enum NodeChannel {

    //The most recent gps coordinate
    GPS("gps", true),
    LOGIC_NOTIFICATION("logic_notification", true),
    PUSHBAR_CAMERA("push_bar_camera", true),
    VISION("vision", true),
    AUTO("auto", true),
    GUI_LOGGING_BUTTON("logging_button", true),
    RESET("reset", true),
    STATE("state", true),
    SIMULATION("simulation", true),
    POSE("pose", true),
    //represents the hidden simulated ground truth
    SIM_POSE("sim_pose", true),
    NODE_STATUS("node_status", false),
    PATH_PLANNER("path_planner", true),
    //?
    RC("rc_angle", true),
    FP_HASH("fp_hash", true),
    //The current angle that low level is steering to
    STEERING("steering", true),
    DRIVE_CTRL("drive_ctrl", true),
    BRAKE_CTRL("commanded brake", true),
    ENCODER("encoder", true),
    // the angle that we are commanding the front wheel turn to
    STEERING_COMMANDED("commanded_steering", true),
    BATTERY("battery", true),
    MEGATIME("mega_time", true),
    DEVICE_ID("device_id", true),
    BRAKE_STATE("brake_state", true),
    AUTON_STATE("auton_state", true),
    ENCODER_RESET("encoder_reset", true),
    AUTON_BRAKE_STATE("auton_brake_state", true),
    TELEOP_BRAKE_STATE("teleop_brake_state", true),
    //The most recent imu measurement
    IMU("imu", true),
    HILL_CREST_IMU("hill_crest_imu", true),
    IMU_MAGNETIC("mag", true),
    IMU_LINEAR_ACC("imu_linear_acc", true),
    IMU_ANG_VEL("imu_ang_vel", true),
    IMU_COMPASS("imu_compass", true),
    IMU_ANG_POS("imu_ang_pos", true),
    IMU_ACCELERATION("imu_acceleration", true),
    IMU_INCLINATION("imu_inclination", true),
    UNKNOWN_CHANNEL("unknown", false);

    private String rstPath;

    private String msgPath;

    private String statePath;

    private String name;

    private boolean shouldLog;

    private NodeChannel(String name, boolean shouldLog) {
        this.rstPath = "sensors/" + name + "/reset";
        this.msgPath = "sensors/" + name;
        this.statePath = "sensor/" + name + "/state";
        this.name = name;
        this.shouldLog = shouldLog;
    }

    public String getRstPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMsgPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStatePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodeChannel getNodeForName(String nodeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodeChannel[] getLoggingChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
