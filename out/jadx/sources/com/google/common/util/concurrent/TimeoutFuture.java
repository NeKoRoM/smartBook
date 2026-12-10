package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.json.C14170v8;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class TimeoutFuture<V> extends FluentFuture.TrustedFuture<V> {

    /* JADX INFO: renamed from: j */
    private ListenableFuture f88607j;

    /* JADX INFO: renamed from: k */
    private ScheduledFuture f88608k;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class Fire<V> implements Runnable {

        /* JADX INFO: renamed from: b */
        TimeoutFuture f88609b;

        @Override // java.lang.Runnable
        public void run() {
            ListenableFuture listenableFuture;
            TimeoutFuture timeoutFuture = this.f88609b;
            if (timeoutFuture == null || (listenableFuture = timeoutFuture.f88607j) == null) {
                return;
            }
            this.f88609b = null;
            if (listenableFuture.isDone()) {
                timeoutFuture.mo81940D(listenableFuture);
                return;
            }
            try {
                ScheduledFuture scheduledFuture = timeoutFuture.f88608k;
                timeoutFuture.f88608k = null;
                String string = "Timed out";
                if (scheduledFuture != null) {
                    try {
                        long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                        if (jAbs > 10) {
                            StringBuilder sb = new StringBuilder("Timed out".length() + 66);
                            sb.append("Timed out");
                            sb.append(" (timeout delayed by ");
                            sb.append(jAbs);
                            sb.append(" ms after scheduled time)");
                            string = sb.toString();
                        }
                    } catch (Throwable th) {
                        timeoutFuture.mo81939C(new TimeoutFutureException(string));
                        throw th;
                    }
                }
                String strValueOf = String.valueOf(string);
                String strValueOf2 = String.valueOf(listenableFuture);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
                sb2.append(strValueOf);
                sb2.append(": ");
                sb2.append(strValueOf2);
                timeoutFuture.mo81939C(new TimeoutFutureException(sb2.toString()));
                listenableFuture.cancel(true);
            } catch (Throwable th2) {
                listenableFuture.cancel(true);
                throw th2;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class TimeoutFutureException extends TimeoutException {
        private TimeoutFutureException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            setStackTrace(new StackTraceElement[0]);
            return this;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: m */
    protected void mo81902m() {
        m81944x(this.f88607j);
        ScheduledFuture scheduledFuture = this.f88608k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f88607j = null;
        this.f88608k = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: y */
    protected String mo81903y() {
        ListenableFuture listenableFuture = this.f88607j;
        ScheduledFuture scheduledFuture = this.f88608k;
        if (listenableFuture == null) {
            return null;
        }
        String strValueOf = String.valueOf(listenableFuture);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 14);
        sb.append("inputFuture=[");
        sb.append(strValueOf);
        sb.append(C14170v8.i.f104248e);
        String string = sb.toString();
        if (scheduledFuture == null) {
            return string;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return string;
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 43);
        sb2.append(strValueOf2);
        sb2.append(", remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }
}
