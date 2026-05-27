package b_rolling_average.startercode;

import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.Node;
import com.roboclub.robobuggy.ros.Publisher;
import com.roboclub.robobuggy.ros.Subscriber;

public class RollingAverager implements Node {

    Publisher p;

    Subscriber s;

    // Note that if 'NumRollingElems' is 5, then the average of the last 5
    //		elements should be output.
    public RollingAverager(int NumRollingElems) {
        // Create a subscriber that listens on the channel of NumberSource.java
        //  Every time a message comes in, get this integer, and add it to the sum.
        // Publish this sum on to the channel RollingAverageSink is listening to.
        // If you notice any limitations/ambiguous points, make a design
        //	decision and document it. Better decisions lead to a better
        //  autonomous buggy.
    }

    @Override
    public boolean shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean startNode() {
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
