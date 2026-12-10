package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class MediaPeriodInfo {

    /* JADX INFO: renamed from: a */
    public final MediaSource.MediaPeriodId f73917a;

    /* JADX INFO: renamed from: b */
    public final long f73918b;

    /* JADX INFO: renamed from: c */
    public final long f73919c;

    /* JADX INFO: renamed from: d */
    public final long f73920d;

    /* JADX INFO: renamed from: e */
    public final long f73921e;

    /* JADX INFO: renamed from: f */
    public final boolean f73922f;

    /* JADX INFO: renamed from: g */
    public final boolean f73923g;

    /* JADX INFO: renamed from: h */
    public final boolean f73924h;

    /* JADX INFO: renamed from: i */
    public final boolean f73925i;

    MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = true;
        Assertions.m73582a(!z5 || z3);
        Assertions.m73582a(!z4 || z3);
        if (z2 && (z3 || z4 || z5)) {
            z6 = false;
        }
        Assertions.m73582a(z6);
        this.f73917a = mediaPeriodId;
        this.f73918b = j3;
        this.f73919c = j4;
        this.f73920d = j5;
        this.f73921e = j6;
        this.f73922f = z2;
        this.f73923g = z3;
        this.f73924h = z4;
        this.f73925i = z5;
    }

    /* JADX INFO: renamed from: a */
    public MediaPeriodInfo m67848a(long j3) {
        return j3 == this.f73919c ? this : new MediaPeriodInfo(this.f73917a, this.f73918b, j3, this.f73920d, this.f73921e, this.f73922f, this.f73923g, this.f73924h, this.f73925i);
    }

    /* JADX INFO: renamed from: b */
    public MediaPeriodInfo m67849b(long j3) {
        return j3 == this.f73918b ? this : new MediaPeriodInfo(this.f73917a, j3, this.f73919c, this.f73920d, this.f73921e, this.f73922f, this.f73923g, this.f73924h, this.f73925i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaPeriodInfo.class != obj.getClass()) {
            return false;
        }
        MediaPeriodInfo mediaPeriodInfo = (MediaPeriodInfo) obj;
        return this.f73918b == mediaPeriodInfo.f73918b && this.f73919c == mediaPeriodInfo.f73919c && this.f73920d == mediaPeriodInfo.f73920d && this.f73921e == mediaPeriodInfo.f73921e && this.f73922f == mediaPeriodInfo.f73922f && this.f73923g == mediaPeriodInfo.f73923g && this.f73924h == mediaPeriodInfo.f73924h && this.f73925i == mediaPeriodInfo.f73925i && Util.m74015c(this.f73917a, mediaPeriodInfo.f73917a);
    }

    public int hashCode() {
        return ((((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f73917a.hashCode()) * 31) + ((int) this.f73918b)) * 31) + ((int) this.f73919c)) * 31) + ((int) this.f73920d)) * 31) + ((int) this.f73921e)) * 31) + (this.f73922f ? 1 : 0)) * 31) + (this.f73923g ? 1 : 0)) * 31) + (this.f73924h ? 1 : 0)) * 31) + (this.f73925i ? 1 : 0);
    }
}
