package com.roboclub.robobuggy.main;

import Jama.Matrix;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import purejavacomm.CommPortIdentifier;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

/**
 * Util - Matrix utilities and other utilities
 */
public final class Util {

    /**
     * creates the identity matrix
     *
     * @param size size of the matrix
     * @return the identity matrix
     */
    public static Matrix createIdentityMatrix(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Evaluates to a List of the com ports(serial) which are available on the computer
     *
     * @return List<String> of available com ports
     */
    public static List<String> getAvailablePorts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This is a helper function which evaluates to a Json object encoding the same
     * information as the file which was passed to this function
     *
     * @param path a string of the path to a file containing a Json object
     * @return JsonObject of the contents of the file
     * @throws UnsupportedEncodingException if the file is not JSON
     * @throws FileNotFoundException        if the file is not found
     */
    public static JsonObject readJSONFile(String path) throws UnsupportedEncodingException, FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clamp an an input angle in degrees to be between -180 and 180
     *
     * @param degrees input angle in degrees
     * @return normalized angle in degrees
     */
    public static double normalizeAngleDeg(double degrees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clamp an an input angle in degrees to be between -pi and pi
     *
     * @param radians input angle in radians
     * @return normalized angle in radians
     */
    public static double normalizeAngleRad(double radians) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
