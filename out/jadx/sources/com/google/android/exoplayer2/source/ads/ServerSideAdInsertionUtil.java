package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.source.MediaPeriodId;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class ServerSideAdInsertionUtil {
    /* JADX INFO: renamed from: a */
    public static int m71155a(AdPlaybackState adPlaybackState, int i3) {
        int i4 = adPlaybackState.m71050d(i3).f77335c;
        if (i4 == -1) {
            return 0;
        }
        return i4;
    }

    /* JADX INFO: renamed from: b */
    public static long m71156b(long j3, MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        return mediaPeriodId.m70807c() ? m71157c(j3, mediaPeriodId.f77056b, mediaPeriodId.f77057c, adPlaybackState) : m71158d(j3, mediaPeriodId.f77059e, adPlaybackState);
    }

    /* JADX INFO: renamed from: c */
    public static long m71157c(long j3, int i3, int i4, AdPlaybackState adPlaybackState) {
        int i5;
        AdPlaybackState.AdGroup adGroupM71050d = adPlaybackState.m71050d(i3);
        long j4 = j3 - adGroupM71050d.f77334b;
        int i6 = adPlaybackState.f77323g;
        while (true) {
            i5 = 0;
            if (i6 >= i3) {
                break;
            }
            AdPlaybackState.AdGroup adGroupM71050d2 = adPlaybackState.m71050d(i6);
            while (i5 < m71155a(adPlaybackState, i6)) {
                j4 -= adGroupM71050d2.f77339h[i5];
                i5++;
            }
            j4 += adGroupM71050d2.f77340i;
            i6++;
        }
        if (i4 < m71155a(adPlaybackState, i3)) {
            while (i5 < i4) {
                j4 -= adGroupM71050d.f77339h[i5];
                i5++;
            }
        }
        return j4;
    }

    /* JADX INFO: renamed from: d */
    public static long m71158d(long j3, int i3, AdPlaybackState adPlaybackState) {
        if (i3 == -1) {
            i3 = adPlaybackState.f77320c;
        }
        long j4 = 0;
        for (int i4 = adPlaybackState.f77323g; i4 < i3; i4++) {
            AdPlaybackState.AdGroup adGroupM71050d = adPlaybackState.m71050d(i4);
            long j5 = adGroupM71050d.f77334b;
            if (j5 == Long.MIN_VALUE || j5 > j3 - j4) {
                break;
            }
            for (int i5 = 0; i5 < m71155a(adPlaybackState, i4); i5++) {
                j4 += adGroupM71050d.f77339h[i5];
            }
            long j6 = adGroupM71050d.f77340i;
            j4 -= j6;
            long j7 = adGroupM71050d.f77334b;
            long j8 = j3 - j4;
            if (j6 + j7 > j8) {
                return Math.max(j7, j8);
            }
        }
        return j3 - j4;
    }

    /* JADX INFO: renamed from: e */
    public static long m71159e(long j3, MediaPeriodId mediaPeriodId, AdPlaybackState adPlaybackState) {
        return mediaPeriodId.m70807c() ? m71160f(j3, mediaPeriodId.f77056b, mediaPeriodId.f77057c, adPlaybackState) : m71161g(j3, mediaPeriodId.f77059e, adPlaybackState);
    }

    /* JADX INFO: renamed from: f */
    public static long m71160f(long j3, int i3, int i4, AdPlaybackState adPlaybackState) {
        int i5;
        AdPlaybackState.AdGroup adGroupM71050d = adPlaybackState.m71050d(i3);
        long j4 = j3 + adGroupM71050d.f77334b;
        int i6 = adPlaybackState.f77323g;
        while (true) {
            i5 = 0;
            if (i6 >= i3) {
                break;
            }
            AdPlaybackState.AdGroup adGroupM71050d2 = adPlaybackState.m71050d(i6);
            while (i5 < m71155a(adPlaybackState, i6)) {
                j4 += adGroupM71050d2.f77339h[i5];
                i5++;
            }
            j4 -= adGroupM71050d2.f77340i;
            i6++;
        }
        if (i4 < m71155a(adPlaybackState, i3)) {
            while (i5 < i4) {
                j4 += adGroupM71050d.f77339h[i5];
                i5++;
            }
        }
        return j4;
    }

    /* JADX INFO: renamed from: g */
    public static long m71161g(long j3, int i3, AdPlaybackState adPlaybackState) {
        if (i3 == -1) {
            i3 = adPlaybackState.f77320c;
        }
        long j4 = 0;
        for (int i4 = adPlaybackState.f77323g; i4 < i3; i4++) {
            AdPlaybackState.AdGroup adGroupM71050d = adPlaybackState.m71050d(i4);
            long j5 = adGroupM71050d.f77334b;
            if (j5 == Long.MIN_VALUE || j5 > j3) {
                break;
            }
            long j6 = j5 + j4;
            for (int i5 = 0; i5 < m71155a(adPlaybackState, i4); i5++) {
                j4 += adGroupM71050d.f77339h[i5];
            }
            long j7 = adGroupM71050d.f77340i;
            j4 -= j7;
            if (adGroupM71050d.f77334b + j7 > j3) {
                return Math.max(j6, j3 + j4);
            }
        }
        return j3 + j4;
    }
}
