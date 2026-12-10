package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class ServerSideAdInsertionUtil {
    /* JADX INFO: renamed from: a */
    public static int m36306a(AdPlaybackState adPlaybackState, int i3) {
        int i4 = adPlaybackState.m31735d(i3).f38806c;
        if (i4 == -1) {
            return 0;
        }
        return i4;
    }

    /* JADX INFO: renamed from: b */
    public static long m36307b(long j3, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        return mediaPeriodId.m36008c() ? m36308c(j3, mediaPeriodId.f42655b, mediaPeriodId.f42656c, adPlaybackState) : m36309d(j3, mediaPeriodId.f42658e, adPlaybackState);
    }

    /* JADX INFO: renamed from: c */
    public static long m36308c(long j3, int i3, int i4, AdPlaybackState adPlaybackState) {
        int i5;
        AdPlaybackState.AdGroup adGroupM31735d = adPlaybackState.m31735d(i3);
        long j4 = j3 - adGroupM31735d.f38805b;
        int i6 = adPlaybackState.f38794g;
        while (true) {
            i5 = 0;
            if (i6 >= i3) {
                break;
            }
            AdPlaybackState.AdGroup adGroupM31735d2 = adPlaybackState.m31735d(i6);
            while (i5 < m36306a(adPlaybackState, i6)) {
                j4 -= adGroupM31735d2.f38810h[i5];
                i5++;
            }
            j4 += adGroupM31735d2.f38811i;
            i6++;
        }
        if (i4 < m36306a(adPlaybackState, i3)) {
            while (i5 < i4) {
                j4 -= adGroupM31735d.f38810h[i5];
                i5++;
            }
        }
        return j4;
    }

    /* JADX INFO: renamed from: d */
    public static long m36309d(long j3, int i3, AdPlaybackState adPlaybackState) {
        if (i3 == -1) {
            i3 = adPlaybackState.f38791c;
        }
        long j4 = 0;
        for (int i4 = adPlaybackState.f38794g; i4 < i3; i4++) {
            AdPlaybackState.AdGroup adGroupM31735d = adPlaybackState.m31735d(i4);
            long j5 = adGroupM31735d.f38805b;
            if (j5 == Long.MIN_VALUE || j5 > j3 - j4) {
                break;
            }
            for (int i5 = 0; i5 < m36306a(adPlaybackState, i4); i5++) {
                j4 += adGroupM31735d.f38810h[i5];
            }
            long j6 = adGroupM31735d.f38811i;
            j4 -= j6;
            long j7 = adGroupM31735d.f38805b;
            long j8 = j3 - j4;
            if (j6 + j7 > j8) {
                return Math.max(j7, j8);
            }
        }
        return j3 - j4;
    }

    /* JADX INFO: renamed from: e */
    public static long m36310e(long j3, MediaSource.MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        return mediaPeriodId.m36008c() ? m36311f(j3, mediaPeriodId.f42655b, mediaPeriodId.f42656c, adPlaybackState) : m36312g(j3, mediaPeriodId.f42658e, adPlaybackState);
    }

    /* JADX INFO: renamed from: f */
    public static long m36311f(long j3, int i3, int i4, AdPlaybackState adPlaybackState) {
        int i5;
        AdPlaybackState.AdGroup adGroupM31735d = adPlaybackState.m31735d(i3);
        long j4 = j3 + adGroupM31735d.f38805b;
        int i6 = adPlaybackState.f38794g;
        while (true) {
            i5 = 0;
            if (i6 >= i3) {
                break;
            }
            AdPlaybackState.AdGroup adGroupM31735d2 = adPlaybackState.m31735d(i6);
            while (i5 < m36306a(adPlaybackState, i6)) {
                j4 += adGroupM31735d2.f38810h[i5];
                i5++;
            }
            j4 -= adGroupM31735d2.f38811i;
            i6++;
        }
        if (i4 < m36306a(adPlaybackState, i3)) {
            while (i5 < i4) {
                j4 += adGroupM31735d.f38810h[i5];
                i5++;
            }
        }
        return j4;
    }

    /* JADX INFO: renamed from: g */
    public static long m36312g(long j3, int i3, AdPlaybackState adPlaybackState) {
        if (i3 == -1) {
            i3 = adPlaybackState.f38791c;
        }
        long j4 = 0;
        for (int i4 = adPlaybackState.f38794g; i4 < i3; i4++) {
            AdPlaybackState.AdGroup adGroupM31735d = adPlaybackState.m31735d(i4);
            long j5 = adGroupM31735d.f38805b;
            if (j5 == Long.MIN_VALUE || j5 > j3) {
                break;
            }
            long j6 = j5 + j4;
            for (int i5 = 0; i5 < m36306a(adPlaybackState, i4); i5++) {
                j4 += adGroupM31735d.f38810h[i5];
            }
            long j7 = adGroupM31735d.f38811i;
            j4 -= j7;
            if (adGroupM31735d.f38805b + j7 > j3) {
                return Math.max(j6, j3 + j4);
            }
        }
        return j3 + j4;
    }
}
