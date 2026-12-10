package org.apache.commons.p422io.input;

import java.io.InputStream;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class QueueInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final BlockingQueue f184963b;

    /* JADX INFO: renamed from: c */
    private final long f184964c;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder extends AbstractStreamBuilder<QueueInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private BlockingQueue f184965k;

        /* JADX INFO: renamed from: l */
        private Duration f184966l;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public QueueInputStream get() {
            return new QueueInputStream(this.f184965k, this.f184966l);
        }
    }

    private QueueInputStream(BlockingQueue blockingQueue, Duration duration) {
        Objects.requireNonNull(blockingQueue, "blockingQueue");
        this.f184963b = blockingQueue;
        Objects.requireNonNull(duration, "timeout");
        this.f184964c = AbstractC25627r.m162835a(duration).toNanos();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            Integer num = (Integer) this.f184963b.poll(this.f184964c, TimeUnit.NANOSECONDS);
            if (num == null) {
                return -1;
            }
            return num.intValue() & 255;
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e3);
        }
    }
}
