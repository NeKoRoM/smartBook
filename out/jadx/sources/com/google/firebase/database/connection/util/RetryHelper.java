package com.google.firebase.database.connection.util;

import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class RetryHelper {

    /* JADX INFO: renamed from: a */
    private final ScheduledExecutorService f90264a;

    /* JADX INFO: renamed from: b */
    private final LogWrapper f90265b;

    /* JADX INFO: renamed from: c */
    private final long f90266c;

    /* JADX INFO: renamed from: d */
    private final long f90267d;

    /* JADX INFO: renamed from: e */
    private final double f90268e;

    /* JADX INFO: renamed from: f */
    private final double f90269f;

    /* JADX INFO: renamed from: g */
    private final Random f90270g;

    /* JADX INFO: renamed from: h */
    private ScheduledFuture f90271h;

    /* JADX INFO: renamed from: i */
    private long f90272i;

    /* JADX INFO: renamed from: j */
    private boolean f90273j;

    /* JADX INFO: loaded from: classes8.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final ScheduledExecutorService f90276a;

        /* JADX INFO: renamed from: b */
        private long f90277b = 1000;

        /* JADX INFO: renamed from: c */
        private double f90278c = 0.5d;

        /* JADX INFO: renamed from: d */
        private long f90279d = 30000;

        /* JADX INFO: renamed from: e */
        private double f90280e = 1.3d;

        /* JADX INFO: renamed from: f */
        private final LogWrapper f90281f;

        public Builder(ScheduledExecutorService scheduledExecutorService, Logger logger, String str) {
            this.f90276a = scheduledExecutorService;
            this.f90281f = new LogWrapper(logger, str);
        }

        /* JADX INFO: renamed from: a */
        public RetryHelper m84096a() {
            return new RetryHelper(this.f90276a, this.f90281f, this.f90277b, this.f90279d, this.f90280e, this.f90278c);
        }

        /* JADX INFO: renamed from: b */
        public Builder m84097b(double d3) {
            if (d3 >= 0.0d && d3 <= 1.0d) {
                this.f90278c = d3;
                return this;
            }
            throw new IllegalArgumentException("Argument out of range: " + d3);
        }

        /* JADX INFO: renamed from: c */
        public Builder m84098c(long j3) {
            this.f90279d = j3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m84099d(long j3) {
            this.f90277b = j3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m84100e(double d3) {
            this.f90280e = d3;
            return this;
        }
    }

    private RetryHelper(ScheduledExecutorService scheduledExecutorService, LogWrapper logWrapper, long j3, long j4, double d3, double d4) {
        this.f90270g = new Random();
        this.f90273j = true;
        this.f90264a = scheduledExecutorService;
        this.f90265b = logWrapper;
        this.f90266c = j3;
        this.f90267d = j4;
        this.f90269f = d3;
        this.f90268e = d4;
    }

    /* JADX INFO: renamed from: b */
    public void m84092b() {
        if (this.f90271h != null) {
            this.f90265b.m84761b("Cancelling existing retry attempt", new Object[0]);
            this.f90271h.cancel(false);
            this.f90271h = null;
        } else {
            this.f90265b.m84761b("No existing retry attempt to cancel", new Object[0]);
        }
        this.f90272i = 0L;
    }

    /* JADX INFO: renamed from: c */
    public void m84093c(final Runnable runnable) {
        Runnable runnable2 = new Runnable() { // from class: com.google.firebase.database.connection.util.RetryHelper.1
            @Override // java.lang.Runnable
            public void run() {
                RetryHelper.this.f90271h = null;
                runnable.run();
            }
        };
        if (this.f90271h != null) {
            this.f90265b.m84761b("Cancelling previous scheduled retry", new Object[0]);
            this.f90271h.cancel(false);
            this.f90271h = null;
        }
        long jNextDouble = 0;
        if (!this.f90273j) {
            long j3 = this.f90272i;
            if (j3 == 0) {
                this.f90272i = this.f90266c;
            } else {
                this.f90272i = Math.min((long) (j3 * this.f90269f), this.f90267d);
            }
            double d3 = this.f90268e;
            long j4 = this.f90272i;
            jNextDouble = (long) (((1.0d - d3) * j4) + (d3 * j4 * this.f90270g.nextDouble()));
        }
        this.f90273j = false;
        this.f90265b.m84761b("Scheduling retry in %dms", Long.valueOf(jNextDouble));
        this.f90271h = this.f90264a.schedule(runnable2, jNextDouble, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: d */
    public void m84094d() {
        this.f90272i = this.f90267d;
    }

    /* JADX INFO: renamed from: e */
    public void m84095e() {
        this.f90273j = true;
        this.f90272i = 0L;
    }
}
