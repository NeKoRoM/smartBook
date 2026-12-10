package com.google.android.exoplayer2.source;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MediaPeriodId {

    /* JADX INFO: renamed from: a */
    public final Object f77055a;

    /* JADX INFO: renamed from: b */
    public final int f77056b;

    /* JADX INFO: renamed from: c */
    public final int f77057c;

    /* JADX INFO: renamed from: d */
    public final long f77058d;

    /* JADX INFO: renamed from: e */
    public final int f77059e;

    protected MediaPeriodId(MediaPeriodId mediaPeriodId) {
        this.f77055a = mediaPeriodId.f77055a;
        this.f77056b = mediaPeriodId.f77056b;
        this.f77057c = mediaPeriodId.f77057c;
        this.f77058d = mediaPeriodId.f77058d;
        this.f77059e = mediaPeriodId.f77059e;
    }

    public MediaPeriodId(Object obj) {
        this(obj, -1L);
    }

    public MediaPeriodId(Object obj, int i3, int i4, long j3) {
        this(obj, i3, i4, j3, -1);
    }

    private MediaPeriodId(Object obj, int i3, int i4, long j3, int i5) {
        this.f77055a = obj;
        this.f77056b = i3;
        this.f77057c = i4;
        this.f77058d = j3;
        this.f77059e = i5;
    }

    public MediaPeriodId(Object obj, long j3) {
        this(obj, -1, -1, j3, -1);
    }

    public MediaPeriodId(Object obj, long j3, int i3) {
        this(obj, -1, -1, j3, i3);
    }

    /* JADX INFO: renamed from: a */
    public MediaPeriodId m70805a(Object obj) {
        return this.f77055a.equals(obj) ? this : new MediaPeriodId(obj, this.f77056b, this.f77057c, this.f77058d, this.f77059e);
    }

    /* JADX INFO: renamed from: b */
    public MediaPeriodId m70806b(long j3) {
        return this.f77058d == j3 ? this : new MediaPeriodId(this.f77055a, this.f77056b, this.f77057c, j3, this.f77059e);
    }

    /* JADX INFO: renamed from: c */
    public boolean m70807c() {
        return this.f77056b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPeriodId)) {
            return false;
        }
        MediaPeriodId mediaPeriodId = (MediaPeriodId) obj;
        return this.f77055a.equals(mediaPeriodId.f77055a) && this.f77056b == mediaPeriodId.f77056b && this.f77057c == mediaPeriodId.f77057c && this.f77058d == mediaPeriodId.f77058d && this.f77059e == mediaPeriodId.f77059e;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f77055a.hashCode()) * 31) + this.f77056b) * 31) + this.f77057c) * 31) + ((int) this.f77058d)) * 31) + this.f77059e;
    }
}
