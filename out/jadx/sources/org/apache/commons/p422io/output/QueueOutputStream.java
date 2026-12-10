package org.apache.commons.p422io.output;

import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes8.dex */
public class QueueOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    private final BlockingQueue f185207b;

    @Override // java.io.OutputStream
    public void write(int i3) throws InterruptedIOException {
        try {
            this.f185207b.put(Integer.valueOf(i3 & 255));
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            InterruptedIOException interruptedIOException = new InterruptedIOException();
            interruptedIOException.initCause(e3);
            throw interruptedIOException;
        }
    }
}
