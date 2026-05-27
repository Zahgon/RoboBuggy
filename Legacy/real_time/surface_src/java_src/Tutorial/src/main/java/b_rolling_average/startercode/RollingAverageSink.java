package b_rolling_average.startercode;

import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.MessageListener;
import com.roboclub.robobuggy.ros.Node;
import com.roboclub.robobuggy.ros.Subscriber;

public class RollingAverageSink implements Node {

    Subscriber s = new Subscriber("rollingAverageSink", "rollingAverageValues", new MessageListener() {

        @Override
        public void actionPerformed(String topicName, Message m) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    });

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
