package b_rolling_average.startercode;

import com.roboclub.robobuggy.ros.Node;
import com.roboclub.robobuggy.ros.Publisher;

public class NumberSource implements Node {

    Publisher p;

    public NumberSource() {
        p = new Publisher("values");
        // Create a new thread that sends messages;
        //  (this function has to return before any other code gets run.
        //    We want to publish messages later.)
        (new Thread(new Runnable() {

            int counter = 0;

            // The code you want to run after 'main' returns, put here.
            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        })).run();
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
