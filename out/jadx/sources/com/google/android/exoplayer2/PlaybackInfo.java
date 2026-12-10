package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.util.Util;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class PlaybackInfo {

    /* JADX INFO: renamed from: t */
    private static final MediaSource.MediaPeriodId f73991t = new MediaSource.MediaPeriodId(new Object());

    /* JADX INFO: renamed from: a */
    public final Timeline f73992a;

    /* JADX INFO: renamed from: b */
    public final MediaSource.MediaPeriodId f73993b;

    /* JADX INFO: renamed from: c */
    public final long f73994c;

    /* JADX INFO: renamed from: d */
    public final long f73995d;

    /* JADX INFO: renamed from: e */
    public final int f73996e;

    /* JADX INFO: renamed from: f */
    public final ExoPlaybackException f73997f;

    /* JADX INFO: renamed from: g */
    public final boolean f73998g;

    /* JADX INFO: renamed from: h */
    public final TrackGroupArray f73999h;

    /* JADX INFO: renamed from: i */
    public final TrackSelectorResult f74000i;

    /* JADX INFO: renamed from: j */
    public final List f74001j;

    /* JADX INFO: renamed from: k */
    public final MediaSource.MediaPeriodId f74002k;

    /* JADX INFO: renamed from: l */
    public final boolean f74003l;

    /* JADX INFO: renamed from: m */
    public final int f74004m;

    /* JADX INFO: renamed from: n */
    public final PlaybackParameters f74005n;

    /* JADX INFO: renamed from: o */
    public final boolean f74006o;

    /* JADX INFO: renamed from: p */
    public volatile long f74007p;

    /* JADX INFO: renamed from: q */
    public volatile long f74008q;

    /* JADX INFO: renamed from: r */
    public volatile long f74009r;

    /* JADX INFO: renamed from: s */
    public volatile long f74010s;

    public PlaybackInfo(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, int i3, ExoPlaybackException exoPlaybackException, boolean z2, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List list, MediaSource.MediaPeriodId mediaPeriodId2, boolean z3, int i4, PlaybackParameters playbackParameters, long j5, long j6, long j7, long j8, boolean z4) {
        this.f73992a = timeline;
        this.f73993b = mediaPeriodId;
        this.f73994c = j3;
        this.f73995d = j4;
        this.f73996e = i3;
        this.f73997f = exoPlaybackException;
        this.f73998g = z2;
        this.f73999h = trackGroupArray;
        this.f74000i = trackSelectorResult;
        this.f74001j = list;
        this.f74002k = mediaPeriodId2;
        this.f74003l = z3;
        this.f74004m = i4;
        this.f74005n = playbackParameters;
        this.f74007p = j5;
        this.f74008q = j6;
        this.f74009r = j7;
        this.f74010s = j8;
        this.f74006o = z4;
    }

    /* JADX INFO: renamed from: k */
    public static MediaSource.MediaPeriodId m67986k() {
        return f73991t;
    }

    /* JADX INFO: renamed from: a */
    public PlaybackInfo m67987a() {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, this.f73996e, this.f73997f, this.f73998g, this.f73999h, this.f74000i, this.f74001j, this.f74002k, this.f74003l, this.f74004m, this.f74005n, this.f74007p, this.f74008q, m67997l(), SystemClock.elapsedRealtime(), this.f74006o);
    }

    /* JADX INFO: renamed from: b */
    public PlaybackInfo m67988b(boolean z2) {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, this.f73996e, this.f73997f, z2, this.f73999h, this.f74000i, this.f74001j, this.f74002k, this.f74003l, this.f74004m, this.f74005n, this.f74007p, this.f74008q, this.f74009r, this.f74010s, this.f74006o);
    }

    /* JADX INFO: renamed from: c */
    public PlaybackInfo m67989c(MediaSource.MediaPeriodId mediaPeriodId) {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, this.f73996e, this.f73997f, this.f73998g, this.f73999h, this.f74000i, this.f74001j, mediaPeriodId, this.f74003l, this.f74004m, this.f74005n, this.f74007p, this.f74008q, this.f74009r, this.f74010s, this.f74006o);
    }

    /* JADX INFO: renamed from: d */
    public PlaybackInfo m67990d(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, long j5, long j6, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List list) {
        return new PlaybackInfo(this.f73992a, mediaPeriodId, j4, j5, this.f73996e, this.f73997f, this.f73998g, trackGroupArray, trackSelectorResult, list, this.f74002k, this.f74003l, this.f74004m, this.f74005n, this.f74007p, j6, j3, SystemClock.elapsedRealtime(), this.f74006o);
    }

    /* JADX INFO: renamed from: e */
    public PlaybackInfo m67991e(boolean z2, int i3) {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, this.f73996e, this.f73997f, this.f73998g, this.f73999h, this.f74000i, this.f74001j, this.f74002k, z2, i3, this.f74005n, this.f74007p, this.f74008q, this.f74009r, this.f74010s, this.f74006o);
    }

    /* JADX INFO: renamed from: f */
    public PlaybackInfo m67992f(ExoPlaybackException exoPlaybackException) {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, this.f73996e, exoPlaybackException, this.f73998g, this.f73999h, this.f74000i, this.f74001j, this.f74002k, this.f74003l, this.f74004m, this.f74005n, this.f74007p, this.f74008q, this.f74009r, this.f74010s, this.f74006o);
    }

    /* JADX INFO: renamed from: g */
    public PlaybackInfo m67993g(PlaybackParameters playbackParameters) {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, this.f73996e, this.f73997f, this.f73998g, this.f73999h, this.f74000i, this.f74001j, this.f74002k, this.f74003l, this.f74004m, playbackParameters, this.f74007p, this.f74008q, this.f74009r, this.f74010s, this.f74006o);
    }

    /* JADX INFO: renamed from: h */
    public PlaybackInfo m67994h(int i3) {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, i3, this.f73997f, this.f73998g, this.f73999h, this.f74000i, this.f74001j, this.f74002k, this.f74003l, this.f74004m, this.f74005n, this.f74007p, this.f74008q, this.f74009r, this.f74010s, this.f74006o);
    }

    /* JADX INFO: renamed from: i */
    public PlaybackInfo m67995i(boolean z2) {
        return new PlaybackInfo(this.f73992a, this.f73993b, this.f73994c, this.f73995d, this.f73996e, this.f73997f, this.f73998g, this.f73999h, this.f74000i, this.f74001j, this.f74002k, this.f74003l, this.f74004m, this.f74005n, this.f74007p, this.f74008q, this.f74009r, this.f74010s, z2);
    }

    /* JADX INFO: renamed from: j */
    public PlaybackInfo m67996j(Timeline timeline) {
        return new PlaybackInfo(timeline, this.f73993b, this.f73994c, this.f73995d, this.f73996e, this.f73997f, this.f73998g, this.f73999h, this.f74000i, this.f74001j, this.f74002k, this.f74003l, this.f74004m, this.f74005n, this.f74007p, this.f74008q, this.f74009r, this.f74010s, this.f74006o);
    }

    /* JADX INFO: renamed from: l */
    public long m67997l() {
        long j3;
        long j4;
        if (!m67998m()) {
            return this.f74009r;
        }
        do {
            j3 = this.f74010s;
            j4 = this.f74009r;
        } while (j3 != this.f74010s);
        return Util.m73960B0(Util.m74032h1(j4) + ((long) ((SystemClock.elapsedRealtime() - j3) * this.f74005n.f74015b)));
    }

    /* JADX INFO: renamed from: m */
    public boolean m67998m() {
        return this.f73996e == 3 && this.f74003l && this.f74004m == 0;
    }

    /* JADX INFO: renamed from: n */
    public void m67999n(long j3) {
        this.f74009r = j3;
        this.f74010s = SystemClock.elapsedRealtime();
    }
}
