package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.json.C14170v8;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes10.dex */
public final class PriorityTaskManager {
    private final Object lock = new Object();
    private final PriorityQueue<Integer> queue = new PriorityQueue<>(10, Collections.reverseOrder());
    private int highestPriority = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i3, int i4) {
            super("Priority too low [priority=" + i3 + ", highest=" + i4 + C14170v8.i.f104248e);
        }
    }

    public final void add(int i3) {
        synchronized (this.lock) {
            this.queue.add(Integer.valueOf(i3));
            this.highestPriority = Math.max(this.highestPriority, i3);
        }
    }

    public final void proceed(int i3) throws InterruptedException {
        synchronized (this.lock) {
            while (this.highestPriority != i3) {
                try {
                    this.lock.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean proceedNonBlocking(int i3) {
        boolean z2;
        synchronized (this.lock) {
            z2 = this.highestPriority == i3;
        }
        return z2;
    }

    public final void proceedOrThrow(int i3) throws PriorityTooLowException {
        synchronized (this.lock) {
            try {
                if (this.highestPriority != i3) {
                    throw new PriorityTooLowException(i3, this.highestPriority);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void remove(int i3) {
        synchronized (this.lock) {
            this.queue.remove(Integer.valueOf(i3));
            this.highestPriority = this.queue.isEmpty() ? Integer.MIN_VALUE : this.queue.peek().intValue();
            this.lock.notifyAll();
        }
    }
}
