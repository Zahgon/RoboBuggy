package com.roboclub.robobuggy.ros;

import java.util.ArrayDeque;
import java.util.Deque;
import com.roboclub.robobuggy.ros.internal.MessageServer;

/**
 * @author Matt Sebek
 *
 * @version 0.5
 *
 *          CHANGELOG: NONE
 *
 *          DESCRIPTION: Note that we add elements to the head of the queue, and
 *          take elements from the tail of the queue.
 */
public class Subscriber {

    private MessageServer ms;

    private MessageListener callback;

    private String topicName;

    private int maxLocalInboxLength;

    private long messagesReceived = 0;

    private long messagesDropped = 0;

    private Deque<Message> local_inbox = new ArrayDeque<Message>();

    private volatile boolean shouldShutdown = false;

    private Thread worker;

    // Note that callbacks will run in a different thread
    public Subscriber(String ownerName, String topic, int maxMessagesToKeep, MessageListener messageListener) {
        this.ms = MessageServer.getMaster();
        this.callback = messageListener;
        this.topicName = topic;
        this.maxLocalInboxLength = maxMessagesToKeep;
        // Register this thread as a subscriber to "topic" on the master queue
        ms.addListener(topic, this);
        worker = new Thread(new WorkerThread(), "Subscriber=" + ownerName + ":" + topic);
        worker.start();
    }

    // Note that callbacks will run in a different thread
    public Subscriber(String ownerName, String topic, MessageListener messageListener) {
        this(ownerName, topic, Integer.MAX_VALUE, messageListener);
    }

    public void putMessage(Message m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class WorkerThread implements Runnable {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Stop receiving callbacks from Master.
    // Used for cleaning up this node after a test completes; subscribers will not be cleaned up
    // automatically because MessageServer holds a reference to the Subscriber.
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Note that these methods allow the subscriber callback to call back
    //  into the class while the callback is running. Since no locks are held
    //  over the callback, it is safe to acquire a lock here.
    public int getMessageQueueLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: do we need to hold this lock if we instead make this variable
    // volatile? Will it work on the same core? on different cores?
    public long getNumberMessagesDropped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
