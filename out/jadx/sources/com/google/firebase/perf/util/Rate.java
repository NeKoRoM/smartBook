package com.google.firebase.perf.util;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class Rate {

    /* JADX INFO: renamed from: a */
    private long f91707a;

    /* JADX INFO: renamed from: b */
    private long f91708b;

    /* JADX INFO: renamed from: c */
    private TimeUnit f91709c;

    /* JADX INFO: renamed from: com.google.firebase.perf.util.Rate$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C121551 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f91710a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f91710a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91710a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91710a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public Rate(long j3, long j4, TimeUnit timeUnit) {
        this.f91707a = j3;
        this.f91708b = j4;
        this.f91709c = timeUnit;
    }

    /* JADX INFO: renamed from: a */
    public double m86079a() {
        int i3 = C121551.f91710a[this.f91709c.ordinal()];
        if (i3 == 1) {
            return (this.f91707a / this.f91708b) * TimeUnit.SECONDS.toNanos(1L);
        }
        if (i3 != 2) {
            return i3 != 3 ? this.f91707a / this.f91709c.toSeconds(this.f91708b) : (this.f91707a / this.f91708b) * TimeUnit.SECONDS.toMillis(1L);
        }
        return (this.f91707a / this.f91708b) * TimeUnit.SECONDS.toMicros(1L);
    }
}
