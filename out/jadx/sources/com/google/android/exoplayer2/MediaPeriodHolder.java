package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.ClippingMediaPeriod;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class MediaPeriodHolder {

    /* JADX INFO: renamed from: a */
    public final MediaPeriod f73902a;

    /* JADX INFO: renamed from: b */
    public final Object f73903b;

    /* JADX INFO: renamed from: c */
    public final SampleStream[] f73904c;

    /* JADX INFO: renamed from: d */
    public boolean f73905d;

    /* JADX INFO: renamed from: e */
    public boolean f73906e;

    /* JADX INFO: renamed from: f */
    public MediaPeriodInfo f73907f;

    /* JADX INFO: renamed from: g */
    public boolean f73908g;

    /* JADX INFO: renamed from: h */
    private final boolean[] f73909h;

    /* JADX INFO: renamed from: i */
    private final RendererCapabilities[] f73910i;

    /* JADX INFO: renamed from: j */
    private final TrackSelector f73911j;

    /* JADX INFO: renamed from: k */
    private final MediaSourceList f73912k;

    /* JADX INFO: renamed from: l */
    private MediaPeriodHolder f73913l;

    /* JADX INFO: renamed from: m */
    private TrackGroupArray f73914m;

    /* JADX INFO: renamed from: n */
    private TrackSelectorResult f73915n;

    /* JADX INFO: renamed from: o */
    private long f73916o;

    public MediaPeriodHolder(RendererCapabilities[] rendererCapabilitiesArr, long j3, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        this.f73910i = rendererCapabilitiesArr;
        this.f73916o = j3;
        this.f73911j = trackSelector;
        this.f73912k = mediaSourceList;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f73917a;
        this.f73903b = mediaPeriodId.f77055a;
        this.f73907f = mediaPeriodInfo;
        this.f73914m = TrackGroupArray.f77301f;
        this.f73915n = trackSelectorResult;
        this.f73904c = new SampleStream[rendererCapabilitiesArr.length];
        this.f73909h = new boolean[rendererCapabilitiesArr.length];
        this.f73902a = m67822e(mediaPeriodId, mediaSourceList, allocator, mediaPeriodInfo.f73918b, mediaPeriodInfo.f73920d);
    }

    /* JADX INFO: renamed from: c */
    private void m67821c(SampleStream[] sampleStreamArr) {
        int i3 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f73910i;
            if (i3 >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i3].getTrackType() == -2 && this.f73915n.m72852c(i3)) {
                sampleStreamArr[i3] = new EmptySampleStream();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: e */
    private static MediaPeriod m67822e(MediaSource.MediaPeriodId mediaPeriodId, MediaSourceList mediaSourceList, Allocator allocator, long j3, long j4) {
        MediaPeriod mediaPeriodM67911h = mediaSourceList.m67911h(mediaPeriodId, allocator, j3);
        return j4 != C16907C.TIME_UNSET ? new ClippingMediaPeriod(mediaPeriodM67911h, true, 0L, j4) : mediaPeriodM67911h;
    }

    /* JADX INFO: renamed from: f */
    private void m67823f() {
        if (!m67826r()) {
            return;
        }
        int i3 = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.f73915n;
            if (i3 >= trackSelectorResult.f79470a) {
                return;
            }
            boolean zM72852c = trackSelectorResult.m72852c(i3);
            ExoTrackSelection exoTrackSelection = this.f73915n.f79472c[i3];
            if (zM72852c && exoTrackSelection != null) {
                exoTrackSelection.disable();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m67824g(SampleStream[] sampleStreamArr) {
        int i3 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f73910i;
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
    private void m67825h() {
        if (!m67826r()) {
            return;
        }
        int i3 = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.f73915n;
            if (i3 >= trackSelectorResult.f79470a) {
                return;
            }
            boolean zM72852c = trackSelectorResult.m72852c(i3);
            ExoTrackSelection exoTrackSelection = this.f73915n.f79472c[i3];
            if (zM72852c && exoTrackSelection != null) {
                exoTrackSelection.enable();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m67826r() {
        return this.f73913l == null;
    }

    /* JADX INFO: renamed from: u */
    private static void m67827u(MediaSourceList mediaSourceList, MediaPeriod mediaPeriod) {
        try {
            if (mediaPeriod instanceof ClippingMediaPeriod) {
                mediaSourceList.m67906A(((ClippingMediaPeriod) mediaPeriod).f76889b);
            } else {
                mediaSourceList.m67906A(mediaPeriod);
            }
        } catch (RuntimeException e3) {
            Log.m73737d("MediaPeriodHolder", "Period release failed.", e3);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m67828A() {
        MediaPeriod mediaPeriod = this.f73902a;
        if (mediaPeriod instanceof ClippingMediaPeriod) {
            long j3 = this.f73907f.f73920d;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = Long.MIN_VALUE;
            }
            ((ClippingMediaPeriod) mediaPeriod).m70680l(0L, j3);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m67829a(TrackSelectorResult trackSelectorResult, long j3, boolean z2) {
        return m67830b(trackSelectorResult, j3, z2, new boolean[this.f73910i.length]);
    }

    /* JADX INFO: renamed from: b */
    public long m67830b(TrackSelectorResult trackSelectorResult, long j3, boolean z2, boolean[] zArr) {
        int i3 = 0;
        while (true) {
            boolean z3 = true;
            if (i3 >= trackSelectorResult.f79470a) {
                break;
            }
            boolean[] zArr2 = this.f73909h;
            if (z2 || !trackSelectorResult.m72851b(this.f73915n, i3)) {
                z3 = false;
            }
            zArr2[i3] = z3;
            i3++;
        }
        m67824g(this.f73904c);
        m67823f();
        this.f73915n = trackSelectorResult;
        m67825h();
        long jMo70675d = this.f73902a.mo70675d(trackSelectorResult.f79472c, this.f73909h, this.f73904c, zArr, j3);
        m67821c(this.f73904c);
        this.f73906e = false;
        int i4 = 0;
        while (true) {
            SampleStream[] sampleStreamArr = this.f73904c;
            if (i4 >= sampleStreamArr.length) {
                return jMo70675d;
            }
            if (sampleStreamArr[i4] != null) {
                Assertions.m73588g(trackSelectorResult.m72852c(i4));
                if (this.f73910i[i4].getTrackType() != -2) {
                    this.f73906e = true;
                }
            } else {
                Assertions.m73588g(trackSelectorResult.f79472c[i4] == null);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m67831d(long j3) {
        Assertions.m73588g(m67826r());
        this.f73902a.continueLoading(m67846y(j3));
    }

    /* JADX INFO: renamed from: i */
    public long m67832i() {
        if (!this.f73905d) {
            return this.f73907f.f73918b;
        }
        long bufferedPositionUs = this.f73906e ? this.f73902a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f73907f.f73921e : bufferedPositionUs;
    }

    /* JADX INFO: renamed from: j */
    public MediaPeriodHolder m67833j() {
        return this.f73913l;
    }

    /* JADX INFO: renamed from: k */
    public long m67834k() {
        if (this.f73905d) {
            return this.f73902a.getNextLoadPositionUs();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: l */
    public long m67835l() {
        return this.f73916o;
    }

    /* JADX INFO: renamed from: m */
    public long m67836m() {
        return this.f73907f.f73918b + this.f73916o;
    }

    /* JADX INFO: renamed from: n */
    public TrackGroupArray m67837n() {
        return this.f73914m;
    }

    /* JADX INFO: renamed from: o */
    public TrackSelectorResult m67838o() {
        return this.f73915n;
    }

    /* JADX INFO: renamed from: p */
    public void m67839p(float f3, Timeline timeline) {
        this.f73905d = true;
        this.f73914m = this.f73902a.getTrackGroups();
        TrackSelectorResult trackSelectorResultM67843v = m67843v(f3, timeline);
        MediaPeriodInfo mediaPeriodInfo = this.f73907f;
        long jMax = mediaPeriodInfo.f73918b;
        long j3 = mediaPeriodInfo.f73921e;
        if (j3 != C16907C.TIME_UNSET && jMax >= j3) {
            jMax = Math.max(0L, j3 - 1);
        }
        long jM67829a = m67829a(trackSelectorResultM67843v, jMax, false);
        long j4 = this.f73916o;
        MediaPeriodInfo mediaPeriodInfo2 = this.f73907f;
        this.f73916o = j4 + (mediaPeriodInfo2.f73918b - jM67829a);
        this.f73907f = mediaPeriodInfo2.m67849b(jM67829a);
    }

    /* JADX INFO: renamed from: q */
    public boolean m67840q() {
        return this.f73905d && (!this.f73906e || this.f73902a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: s */
    public void m67841s(long j3) {
        Assertions.m73588g(m67826r());
        if (this.f73905d) {
            this.f73902a.reevaluateBuffer(m67846y(j3));
        }
    }

    /* JADX INFO: renamed from: t */
    public void m67842t() {
        m67823f();
        m67827u(this.f73912k, this.f73902a);
    }

    /* JADX INFO: renamed from: v */
    public TrackSelectorResult m67843v(float f3, Timeline timeline) {
        TrackSelectorResult trackSelectorResultMo72771h = this.f73911j.mo72771h(this.f73910i, m67837n(), this.f73907f.f73917a, timeline);
        for (ExoTrackSelection exoTrackSelection : trackSelectorResultMo72771h.f79472c) {
            if (exoTrackSelection != null) {
                exoTrackSelection.onPlaybackSpeed(f3);
            }
        }
        return trackSelectorResultMo72771h;
    }

    /* JADX INFO: renamed from: w */
    public void m67844w(MediaPeriodHolder mediaPeriodHolder) {
        if (mediaPeriodHolder == this.f73913l) {
            return;
        }
        m67823f();
        this.f73913l = mediaPeriodHolder;
        m67825h();
    }

    /* JADX INFO: renamed from: x */
    public void m67845x(long j3) {
        this.f73916o = j3;
    }

    /* JADX INFO: renamed from: y */
    public long m67846y(long j3) {
        return j3 - m67835l();
    }

    /* JADX INFO: renamed from: z */
    public long m67847z(long j3) {
        return j3 + m67835l();
    }
}
