package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class PlaybackInfo {

    /* JADX INFO: renamed from: t */
    private static final MediaSource.MediaPeriodId f40753t = new MediaSource.MediaPeriodId(new Object());

    /* JADX INFO: renamed from: a */
    public final Timeline f40754a;

    /* JADX INFO: renamed from: b */
    public final MediaSource.MediaPeriodId f40755b;

    /* JADX INFO: renamed from: c */
    public final long f40756c;

    /* JADX INFO: renamed from: d */
    public final long f40757d;

    /* JADX INFO: renamed from: e */
    public final int f40758e;

    /* JADX INFO: renamed from: f */
    public final ExoPlaybackException f40759f;

    /* JADX INFO: renamed from: g */
    public final boolean f40760g;

    /* JADX INFO: renamed from: h */
    public final TrackGroupArray f40761h;

    /* JADX INFO: renamed from: i */
    public final TrackSelectorResult f40762i;

    /* JADX INFO: renamed from: j */
    public final List f40763j;

    /* JADX INFO: renamed from: k */
    public final MediaSource.MediaPeriodId f40764k;

    /* JADX INFO: renamed from: l */
    public final boolean f40765l;

    /* JADX INFO: renamed from: m */
    public final int f40766m;

    /* JADX INFO: renamed from: n */
    public final PlaybackParameters f40767n;

    /* JADX INFO: renamed from: o */
    public final boolean f40768o;

    /* JADX INFO: renamed from: p */
    public volatile long f40769p;

    /* JADX INFO: renamed from: q */
    public volatile long f40770q;

    /* JADX INFO: renamed from: r */
    public volatile long f40771r;

    /* JADX INFO: renamed from: s */
    public volatile long f40772s;

    public PlaybackInfo(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, int i3, ExoPlaybackException exoPlaybackException, boolean z2, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List list, MediaSource.MediaPeriodId mediaPeriodId2, boolean z3, int i4, PlaybackParameters playbackParameters, long j5, long j6, long j7, long j8, boolean z4) {
        this.f40754a = timeline;
        this.f40755b = mediaPeriodId;
        this.f40756c = j3;
        this.f40757d = j4;
        this.f40758e = i3;
        this.f40759f = exoPlaybackException;
        this.f40760g = z2;
        this.f40761h = trackGroupArray;
        this.f40762i = trackSelectorResult;
        this.f40763j = list;
        this.f40764k = mediaPeriodId2;
        this.f40765l = z3;
        this.f40766m = i4;
        this.f40767n = playbackParameters;
        this.f40769p = j5;
        this.f40770q = j6;
        this.f40771r = j7;
        this.f40772s = j8;
        this.f40768o = z4;
    }

    /* JADX INFO: renamed from: k */
    public static PlaybackInfo m33995k(TrackSelectorResult trackSelectorResult) {
        Timeline timeline = Timeline.f39464b;
        MediaSource.MediaPeriodId mediaPeriodId = f40753t;
        return new PlaybackInfo(timeline, mediaPeriodId, C16907C.TIME_UNSET, 0L, 1, null, false, TrackGroupArray.f42894f, trackSelectorResult, ImmutableList.m80208z(), mediaPeriodId, false, 0, PlaybackParameters.f39295f, 0L, 0L, 0L, 0L, false);
    }

    /* JADX INFO: renamed from: l */
    public static MediaSource.MediaPeriodId m33996l() {
        return f40753t;
    }

    /* JADX INFO: renamed from: a */
    public PlaybackInfo m33997a() {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, this.f40758e, this.f40759f, this.f40760g, this.f40761h, this.f40762i, this.f40763j, this.f40764k, this.f40765l, this.f40766m, this.f40767n, this.f40769p, this.f40770q, m34007m(), SystemClock.elapsedRealtime(), this.f40768o);
    }

    /* JADX INFO: renamed from: b */
    public PlaybackInfo m33998b(boolean z2) {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, this.f40758e, this.f40759f, z2, this.f40761h, this.f40762i, this.f40763j, this.f40764k, this.f40765l, this.f40766m, this.f40767n, this.f40769p, this.f40770q, this.f40771r, this.f40772s, this.f40768o);
    }

    /* JADX INFO: renamed from: c */
    public PlaybackInfo m33999c(MediaSource.MediaPeriodId mediaPeriodId) {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, this.f40758e, this.f40759f, this.f40760g, this.f40761h, this.f40762i, this.f40763j, mediaPeriodId, this.f40765l, this.f40766m, this.f40767n, this.f40769p, this.f40770q, this.f40771r, this.f40772s, this.f40768o);
    }

    /* JADX INFO: renamed from: d */
    public PlaybackInfo m34000d(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, long j5, long j6, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult, List list) {
        return new PlaybackInfo(this.f40754a, mediaPeriodId, j4, j5, this.f40758e, this.f40759f, this.f40760g, trackGroupArray, trackSelectorResult, list, this.f40764k, this.f40765l, this.f40766m, this.f40767n, this.f40769p, j6, j3, SystemClock.elapsedRealtime(), this.f40768o);
    }

    /* JADX INFO: renamed from: e */
    public PlaybackInfo m34001e(boolean z2, int i3) {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, this.f40758e, this.f40759f, this.f40760g, this.f40761h, this.f40762i, this.f40763j, this.f40764k, z2, i3, this.f40767n, this.f40769p, this.f40770q, this.f40771r, this.f40772s, this.f40768o);
    }

    /* JADX INFO: renamed from: f */
    public PlaybackInfo m34002f(ExoPlaybackException exoPlaybackException) {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, this.f40758e, exoPlaybackException, this.f40760g, this.f40761h, this.f40762i, this.f40763j, this.f40764k, this.f40765l, this.f40766m, this.f40767n, this.f40769p, this.f40770q, this.f40771r, this.f40772s, this.f40768o);
    }

    /* JADX INFO: renamed from: g */
    public PlaybackInfo m34003g(PlaybackParameters playbackParameters) {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, this.f40758e, this.f40759f, this.f40760g, this.f40761h, this.f40762i, this.f40763j, this.f40764k, this.f40765l, this.f40766m, playbackParameters, this.f40769p, this.f40770q, this.f40771r, this.f40772s, this.f40768o);
    }

    /* JADX INFO: renamed from: h */
    public PlaybackInfo m34004h(int i3) {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, i3, this.f40759f, this.f40760g, this.f40761h, this.f40762i, this.f40763j, this.f40764k, this.f40765l, this.f40766m, this.f40767n, this.f40769p, this.f40770q, this.f40771r, this.f40772s, this.f40768o);
    }

    /* JADX INFO: renamed from: i */
    public PlaybackInfo m34005i(boolean z2) {
        return new PlaybackInfo(this.f40754a, this.f40755b, this.f40756c, this.f40757d, this.f40758e, this.f40759f, this.f40760g, this.f40761h, this.f40762i, this.f40763j, this.f40764k, this.f40765l, this.f40766m, this.f40767n, this.f40769p, this.f40770q, this.f40771r, this.f40772s, z2);
    }

    /* JADX INFO: renamed from: j */
    public PlaybackInfo m34006j(Timeline timeline) {
        return new PlaybackInfo(timeline, this.f40755b, this.f40756c, this.f40757d, this.f40758e, this.f40759f, this.f40760g, this.f40761h, this.f40762i, this.f40763j, this.f40764k, this.f40765l, this.f40766m, this.f40767n, this.f40769p, this.f40770q, this.f40771r, this.f40772s, this.f40768o);
    }

    /* JADX INFO: renamed from: m */
    public long m34007m() {
        long j3;
        long j4;
        if (!m34008n()) {
            return this.f40771r;
        }
        do {
            j3 = this.f40772s;
            j4 = this.f40771r;
        } while (j3 != this.f40772s);
        return Util.m32936G0(Util.m33016n1(j4) + ((long) ((SystemClock.elapsedRealtime() - j3) * this.f40767n.f39299b)));
    }

    /* JADX INFO: renamed from: n */
    public boolean m34008n() {
        return this.f40758e == 3 && this.f40765l && this.f40766m == 0;
    }

    /* JADX INFO: renamed from: o */
    public void m34009o(long j3) {
        this.f40771r = j3;
        this.f40772s = SystemClock.elapsedRealtime();
    }
}
