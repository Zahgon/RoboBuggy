package com.roboclub.robobuggy.nodes.planners;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.roboclub.robobuggy.main.RobobuggyLogicNotification;
import com.roboclub.robobuggy.main.RobobuggyMessageLevel;
import com.roboclub.robobuggy.messages.GPSPoseMessage;
import com.roboclub.robobuggy.messages.GpsMeasurement;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.simulation.PlayBackUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/**
 * Parses a log file and creates a set of waypoints from the relevant data
 *
 * @author Trevor Decker
 */
public class WayPointUtil {

    /**
     * @param filename log file
     * @return arraylist of waypoints
     * @throws FileNotFoundException if we couldn't find the log file
     */
    public static ArrayList<GpsMeasurement> createWayPointsFromWaypointList(String filename) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param filename log file with odom localizations
     * @return waypoint list
     * @throws FileNotFoundException        if we couldn't find the log file
     * @throws UnsupportedEncodingException if you're stupid and not using a utf encoded file :)
     */
    public static ArrayList<GpsMeasurement> createWaypointsFromOdomLocalizerLog(String filename) throws FileNotFoundException, UnsupportedEncodingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * also places a log file just filled with waypoints
     *
     * @param folder   the folder name
     * @param filename the log file name
     * @return waypoint list
     * @throws IOException we couldn't find the file or folder
     */
    public static ArrayList createWayPointsFromLog(String folder, String filename) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
