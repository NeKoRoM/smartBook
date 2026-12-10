package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes6.dex */
final class MediaPeriodInfo {

    /* JADX INFO: renamed from: a */
    public final MediaSource.MediaPeriodId f40691a;

    /* JADX INFO: renamed from: b */
    public final long f40692b;

    /* JADX INFO: renamed from: c */
    public final long f40693c;

    /* JADX INFO: renamed from: d */
    public final long f40694d;

    /* JADX INFO: renamed from: e */
    public final long f40695e;

    /* JADX INFO: renamed from: f */
    public final boolean f40696f;

    /* JADX INFO: renamed from: g */
    public final boolean f40697g;

    /* JADX INFO: renamed from: h */
    public final boolean f40698h;

    /* JADX INFO: renamed from: i */
    public final boolean f40699i;

    MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = true;
        Assertions.m32640a(!z5 || z3);
        Assertions.m32640a(!z4 || z3);
        if (z2 && (z3 || z4 || z5)) {
            z6 = false;
        }
        Assertions.m32640a(z6);
        this.f40691a = mediaPeriodId;
        this.f40692b = j3;
        this.f40693c = j4;
        this.f40694d = j5;
        this.f40695e = j6;
        this.f40696f = z2;
        this.f40697g = z3;
        this.f40698h = z4;
        this.f40699i = z5;
    }

    /* JADX INFO: renamed from: a */
    public MediaPeriodInfo m33868a(long j3) {
        return j3 == this.f40693c ? this : new MediaPeriodInfo(this.f40691a, this.f40692b, j3, this.f40694d, this.f40695e, this.f40696f, this.f40697g, this.f40698h, this.f40699i);
    }

    /* JADX INFO: renamed from: b */
    public MediaPeriodInfo m33869b(long j3) {
        return j3 == this.f40692b ? this : new MediaPeriodInfo(this.f40691a, j3, this.f40693c, this.f40694d, this.f40695e, this.f40696f, this.f40697g, this.f40698h, this.f40699i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaPeriodInfo.class != obj.getClass()) {
            return false;
        }
        MediaPeriodInfo mediaPeriodInfo = (MediaPeriodInfo) obj;
        return this.f40692b == mediaPeriodInfo.f40692b && this.f40693c == mediaPeriodInfo.f40693c && this.f40694d == mediaPeriodInfo.f40694d && this.f40695e == mediaPeriodInfo.f40695e && this.f40696f == mediaPeriodInfo.f40696f && this.f40697g == mediaPeriodInfo.f40697g && this.f40698h == mediaPeriodInfo.f40698h && this.f40699i == mediaPeriodInfo.f40699i && Util.m32981c(this.f40691a, mediaPeriodInfo.f40691a);
    }

    public int hashCode() {
        return ((((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f40691a.hashCode()) * 31) + ((int) this.f40692b)) * 31) + ((int) this.f40693c)) * 31) + ((int) this.f40694d)) * 31) + ((int) this.f40695e)) * 31) + (this.f40696f ? 1 : 0)) * 31) + (this.f40697g ? 1 : 0)) * 31) + (this.f40698h ? 1 : 0)) * 31) + (this.f40699i ? 1 : 0);
    }
}
