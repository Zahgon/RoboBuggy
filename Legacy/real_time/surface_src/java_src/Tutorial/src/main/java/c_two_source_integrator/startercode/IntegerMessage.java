package c_two_source_integrator.startercode;

import com.roboclub.robobuggy.ros.Message;

public class IntegerMessage implements Message {

    int val;

    long sequenceNumber;

    public IntegerMessage(int i) {
        this.val = i;
    }

    @Override
    public long getSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSequenceNumber(long sequenceNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTopicName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTopicName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
