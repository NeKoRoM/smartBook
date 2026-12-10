package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.source.ClippingMediaPeriod;
import androidx.media3.exoplayer.source.EmptySampleStream;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
final class MediaPeriodHolder {

    /* JADX INFO: renamed from: a */
    public final MediaPeriod f40676a;

    /* JADX INFO: renamed from: b */
    public final Object f40677b;

    /* JADX INFO: renamed from: c */
    public final SampleStream[] f40678c;

    /* JADX INFO: renamed from: d */
    public boolean f40679d;

    /* JADX INFO: renamed from: e */
    public boolean f40680e;

    /* JADX INFO: renamed from: f */
    public MediaPeriodInfo f40681f;

    /* JADX INFO: renamed from: g */
    public boolean f40682g;

    /* JADX INFO: renamed from: h */
    private final boolean[] f40683h;

    /* JADX INFO: renamed from: i */
    private final RendererCapabilities[] f40684i;

    /* JADX INFO: renamed from: j */
    private final TrackSelector f40685j;

    /* JADX INFO: renamed from: k */
    private final MediaSourceList f40686k;

    /* JADX INFO: renamed from: l */
    private MediaPeriodHolder f40687l;

    /* JADX INFO: renamed from: m */
    private TrackGroupArray f40688m;

    /* JADX INFO: renamed from: n */
    private TrackSelectorResult f40689n;

    /* JADX INFO: renamed from: o */
    private long f40690o;

    public MediaPeriodHolder(RendererCapabilities[] rendererCapabilitiesArr, long j3, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        this.f40684i = rendererCapabilitiesArr;
        this.f40690o = j3;
        this.f40685j = trackSelector;
        this.f40686k = mediaSourceList;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f40691a;
        this.f40677b = mediaPeriodId.f42654a;
        this.f40681f = mediaPeriodInfo;
        this.f40688m = TrackGroupArray.f42894f;
        this.f40689n = trackSelectorResult;
        this.f40678c = new SampleStream[rendererCapabilitiesArr.length];
        this.f40683h = new boolean[rendererCapabilitiesArr.length];
        this.f40676a = m33842e(mediaPeriodId, mediaSourceList, allocator, mediaPeriodInfo.f40692b, mediaPeriodInfo.f40694d);
    }

    /* JADX INFO: renamed from: c */
    private void m33841c(SampleStream[] sampleStreamArr) {
        int i3 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f40684i;
            if (i3 >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i3].getTrackType() == -2 && this.f40689n.m36649c(i3)) {
                sampleStreamArr[i3] = new EmptySampleStream();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: e */
    private static MediaPeriod m33842e(MediaSource.MediaPeriodId mediaPeriodId, MediaSourceList mediaSourceList, Allocator allocator, long j3, long j4) {
        MediaPeriod mediaPeriodM33932h = mediaSourceList.m33932h(mediaPeriodId, allocator, j3);
        return j4 != C16907C.TIME_UNSET ? new ClippingMediaPeriod(mediaPeriodM33932h, true, 0L, j4) : mediaPeriodM33932h;
    }

    /* JADX INFO: renamed from: f */
    private void m33843f() {
        if (!m33846r()) {
            return;
        }
        int i3 = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.f40689n;
            if (i3 >= trackSelectorResult.f43344a) {
                return;
            }
            boolean zM36649c = trackSelectorResult.m36649c(i3);
            ExoTrackSelection exoTrackSelection = this.f40689n.f43346c[i3];
            if (zM36649c && exoTrackSelection != null) {
                exoTrackSelection.disable();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33844g(SampleStream[] sampleStreamArr) {
        int i3 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f40684i;
            if (i3 >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i3].getTrackType() == -2) {
                sampleStreamArr[i3] = null;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m33845h() {
        if (!m33846r()) {
            return;
        }
        int i3 = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.f40689n;
            if (i3 >= trackSelectorResult.f43344a) {
                return;
            }
            boolean zM36649c = trackSelectorResult.m36649c(i3);
            ExoTrackSelection exoTrackSelection = this.f40689n.f43346c[i3];
            if (zM36649c && exoTrackSelection != null) {
                exoTrackSelection.enable();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m33846r() {
        return this.f40687l == null;
    }

    /* JADX INFO: renamed from: u */
    private static void m33847u(MediaSourceList mediaSourceList, MediaPeriod mediaPeriod) {
        try {
            if (mediaPeriod instanceof ClippingMediaPeriod) {
                mediaSourceList.m33926A(((ClippingMediaPeriod) mediaPeriod).f42486b);
            } else {
                mediaSourceList.m33926A(mediaPeriod);
            }
        } catch (RuntimeException e3) {
            Log.m32762d("MediaPeriodHolder", "Period release failed.", e3);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m33848A() {
        MediaPeriod mediaPeriod = this.f40676a;
        if (mediaPeriod instanceof ClippingMediaPeriod) {
            long j3 = this.f40681f.f40694d;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = Long.MIN_VALUE;
            }
            ((ClippingMediaPeriod) mediaPeriod).m35882m(0L, j3);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m33849a(TrackSelectorResult trackSelectorResult, long j3, boolean z2) {
        return m33850b(trackSelectorResult, j3, z2, new boolean[this.f40684i.length]);
    }

    /* JADX INFO: renamed from: b */
    public long m33850b(TrackSelectorResult trackSelectorResult, long j3, boolean z2, boolean[] zArr) {
        int i3 = 0;
        while (true) {
            boolean z3 = true;
            if (i3 >= trackSelectorResult.f43344a) {
                break;
            }
            boolean[] zArr2 = this.f40683h;
            if (z2 || !trackSelectorResult.m36648b(this.f40689n, i3)) {
                z3 = false;
            }
            zArr2[i3] = z3;
            i3++;
        }
        m33844g(this.f40678c);
        m33843f();
        this.f40689n = trackSelectorResult;
        m33845h();
        long jMo35132e = this.f40676a.mo35132e(trackSelectorResult.f43346c, this.f40683h, this.f40678c, zArr, j3);
        m33841c(this.f40678c);
        this.f40680e = false;
        int i4 = 0;
        while (true) {
            SampleStream[] sampleStreamArr = this.f40678c;
            if (i4 >= sampleStreamArr.length) {
                return jMo35132e;
            }
            if (sampleStreamArr[i4] != null) {
                Assertions.m32646g(trackSelectorResult.m36649c(i4));
                if (this.f40684i[i4].getTrackType() != -2) {
                    this.f40680e = true;
                }
            } else {
                Assertions.m32646g(trackSelectorResult.f43346c[i4] == null);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m33851d(long j3, float f3, long j4) {
        Assertions.m32646g(m33846r());
        this.f40676a.mo35129b(new LoadingInfo.Builder().m33839f(m33866y(j3)).m33840g(f3).m33838e(j4).m33837d());
    }

    /* JADX INFO: renamed from: i */
    public long m33852i() {
        if (!this.f40679d) {
            return this.f40681f.f40692b;
        }
        long bufferedPositionUs = this.f40680e ? this.f40676a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f40681f.f40695e : bufferedPositionUs;
    }

    /* JADX INFO: renamed from: j */
    public MediaPeriodHolder m33853j() {
        return this.f40687l;
    }

    /* JADX INFO: renamed from: k */
    public long m33854k() {
        if (this.f40679d) {
            return this.f40676a.getNextLoadPositionUs();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: l */
    public long m33855l() {
        return this.f40690o;
    }

    /* JADX INFO: renamed from: m */
    public long m33856m() {
        return this.f40681f.f40692b + this.f40690o;
    }

    /* JADX INFO: renamed from: n */
    public TrackGroupArray m33857n() {
        return this.f40688m;
    }

    /* JADX INFO: renamed from: o */
    public TrackSelectorResult m33858o() {
        return this.f40689n;
    }

    /* JADX INFO: renamed from: p */
    public void m33859p(float f3, Timeline timeline) {
        this.f40679d = true;
        this.f40688m = this.f40676a.getTrackGroups();
        TrackSelectorResult trackSelectorResultM33863v = m33863v(f3, timeline);
        MediaPeriodInfo mediaPeriodInfo = this.f40681f;
        long jMax = mediaPeriodInfo.f40692b;
        long j3 = mediaPeriodInfo.f40695e;
        if (j3 != C16907C.TIME_UNSET && jMax >= j3) {
            jMax = Math.max(0L, j3 - 1);
        }
        long jM33849a = m33849a(trackSelectorResultM33863v, jMax, false);
        long j4 = this.f40690o;
        MediaPeriodInfo mediaPeriodInfo2 = this.f40681f;
        this.f40690o = j4 + (mediaPeriodInfo2.f40692b - jM33849a);
        this.f40681f = mediaPeriodInfo2.m33869b(jM33849a);
    }

    /* JADX INFO: renamed from: q */
    public boolean m33860q() {
        return this.f40679d && (!this.f40680e || this.f40676a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: s */
    public void m33861s(long j3) {
        Assertions.m32646g(m33846r());
        if (this.f40679d) {
            this.f40676a.reevaluateBuffer(m33866y(j3));
        }
    }

    /* JADX INFO: renamed from: t */
    public void m33862t() {
        m33843f();
        m33847u(this.f40686k, this.f40676a);
    }

    /* JADX INFO: renamed from: v */
    public TrackSelectorResult m33863v(float f3, Timeline timeline) {
        TrackSelectorResult trackSelectorResultMo36627j = this.f40685j.mo36627j(this.f40684i, m33857n(), this.f40681f.f40691a, timeline);
        for (ExoTrackSelection exoTrackSelection : trackSelectorResultMo36627j.f43346c) {
            if (exoTrackSelection != null) {
                exoTrackSelection.onPlaybackSpeed(f3);
            }
        }
        return trackSelectorResultMo36627j;
    }

    /* JADX INFO: renamed from: w */
    public void m33864w(MediaPeriodHolder mediaPeriodHolder) {
        if (mediaPeriodHolder == this.f40687l) {
            return;
        }
        m33843f();
        this.f40687l = mediaPeriodHolder;
        m33845h();
    }

    /* JADX INFO: renamed from: x */
    public void m33865x(long j3) {
        this.f40690o = j3;
    }

    /* JADX INFO: renamed from: y */
    public long m33866y(long j3) {
        return j3 - m33855l();
    }

    /* JADX INFO: renamed from: z */
    public long m33867z(long j3) {
        return j3 + m33855l();
    }
}
