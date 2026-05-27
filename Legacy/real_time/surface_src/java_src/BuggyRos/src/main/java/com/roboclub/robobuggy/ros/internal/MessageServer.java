package com.roboclub.robobuggy.ros.internal;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import com.roboclub.robobuggy.ros.Message;
import com.roboclub.robobuggy.ros.Subscriber;

/**
 * @author Matt Sebek
 * @author Trevor Decker
 *
 * CHANGELOG: NONE
 *
 * DESCRIPTION: This class is the singleton that backs all publishers/subscribers.
 *    MessageServer is a global message queue that all publishers publish to.
 *    The MailmanThread pulls messages from this global message queue, and puts
 *    the individual messages into the queues that each Subscriber maintains.
 */
// This class is the backbone of the publisher/subscriber infrastructure.
public class MessageServer {

    private static MessageServer _master;

    private static Lock singleton_lock = new ReentrantLock();

    private Map<String, List<Subscriber>> outbox_mapping = new HashMap<String, List<Subscriber>>();

    private ReadWriteLock outbox_lock = new ReentrantReadWriteLock(true);

    // Contains all messages that threads want sent.
    private LinkedBlockingQueue<Map.Entry<String, Message>> inbox = new LinkedBlockingQueue<Map.Entry<String, Message>>();

    private int messagesProcessed = 0;

    // Picks up post, and delivers it.
    private class MailmanThread implements Runnable {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Puts message in mailbox. Will be handled later.
    // Note that this will block on inbox's lock.
    public synchronized void sendMessage(String s, Message m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * The StatisticsThread 
	 */
    private class StatisticsThread implements Runnable {

        // Interesting things: how many messages are in the queue,
        //					   how many messages processed since last time.
        public StatisticsThread(int pollingPeriodInMs) {
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private MessageServer() {
        (new Thread(new MailmanThread(), "MessageServer-loop")).start();
    }

    public static MessageServer getMaster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Will be called from multiple threads
    public void addListener(String s, Subscriber ml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeListener(String s, Subscriber ml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
