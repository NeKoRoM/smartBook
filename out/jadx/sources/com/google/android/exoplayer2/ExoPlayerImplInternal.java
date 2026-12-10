package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataRenderer;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.TextRenderer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, TrackSelector.InvalidationListener, MediaSourceList.MediaSourceListInfoRefreshListener, DefaultMediaClock.PlaybackParametersListener, PlayerMessage.Sender {

    /* JADX INFO: renamed from: A */
    private boolean f73469A;

    /* JADX INFO: renamed from: B */
    private boolean f73470B;

    /* JADX INFO: renamed from: C */
    private boolean f73471C;

    /* JADX INFO: renamed from: D */
    private boolean f73472D;

    /* JADX INFO: renamed from: E */
    private boolean f73473E;

    /* JADX INFO: renamed from: F */
    private int f73474F;

    /* JADX INFO: renamed from: G */
    private boolean f73475G;

    /* JADX INFO: renamed from: H */
    private boolean f73476H;

    /* JADX INFO: renamed from: I */
    private boolean f73477I;

    /* JADX INFO: renamed from: J */
    private boolean f73478J;

    /* JADX INFO: renamed from: K */
    private int f73479K;

    /* JADX INFO: renamed from: L */
    private SeekPosition f73480L;

    /* JADX INFO: renamed from: M */
    private long f73481M;

    /* JADX INFO: renamed from: N */
    private int f73482N;

    /* JADX INFO: renamed from: O */
    private boolean f73483O;

    /* JADX INFO: renamed from: P */
    private ExoPlaybackException f73484P;

    /* JADX INFO: renamed from: Q */
    private long f73485Q;

    /* JADX INFO: renamed from: b */
    private final Renderer[] f73486b;

    /* JADX INFO: renamed from: c */
    private final Set f73487c;

    /* JADX INFO: renamed from: d */
    private final RendererCapabilities[] f73488d;

    /* JADX INFO: renamed from: f */
    private final TrackSelector f73489f;

    /* JADX INFO: renamed from: g */
    private final TrackSelectorResult f73490g;

    /* JADX INFO: renamed from: h */
    private final LoadControl f73491h;

    /* JADX INFO: renamed from: i */
    private final BandwidthMeter f73492i;

    /* JADX INFO: renamed from: j */
    private final HandlerWrapper f73493j;

    /* JADX INFO: renamed from: k */
    private final HandlerThread f73494k;

    /* JADX INFO: renamed from: l */
    private final Looper f73495l;

    /* JADX INFO: renamed from: m */
    private final Timeline.Window f73496m;

    /* JADX INFO: renamed from: n */
    private final Timeline.Period f73497n;

    /* JADX INFO: renamed from: o */
    private final long f73498o;

    /* JADX INFO: renamed from: p */
    private final boolean f73499p;

    /* JADX INFO: renamed from: q */
    private final DefaultMediaClock f73500q;

    /* JADX INFO: renamed from: r */
    private final ArrayList f73501r;

    /* JADX INFO: renamed from: s */
    private final Clock f73502s;

    /* JADX INFO: renamed from: t */
    private final PlaybackInfoUpdateListener f73503t;

    /* JADX INFO: renamed from: u */
    private final MediaPeriodQueue f73504u;

    /* JADX INFO: renamed from: v */
    private final MediaSourceList f73505v;

    /* JADX INFO: renamed from: w */
    private final LivePlaybackSpeedControl f73506w;

    /* JADX INFO: renamed from: x */
    private SeekParameters f73507x;

    /* JADX INFO: renamed from: y */
    private PlaybackInfo f73508y;

    /* JADX INFO: renamed from: z */
    private PlaybackInfoUpdate f73509z;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class MediaSourceListUpdateMessage {

        /* JADX INFO: renamed from: a */
        private final List f73511a;

        /* JADX INFO: renamed from: b */
        private final ShuffleOrder f73512b;

        /* JADX INFO: renamed from: c */
        private final int f73513c;

        /* JADX INFO: renamed from: d */
        private final long f73514d;
    }

    private static class MoveMediaItemsMessage {

        /* JADX INFO: renamed from: a */
        public final int f73515a;

        /* JADX INFO: renamed from: b */
        public final int f73516b;

        /* JADX INFO: renamed from: c */
        public final int f73517c;

        /* JADX INFO: renamed from: d */
        public final ShuffleOrder f73518d;
    }

    private static final class PendingMessageInfo implements Comparable<PendingMessageInfo> {

        /* JADX INFO: renamed from: b */
        public final PlayerMessage f73519b;

        /* JADX INFO: renamed from: c */
        public int f73520c;

        /* JADX INFO: renamed from: d */
        public long f73521d;

        /* JADX INFO: renamed from: f */
        public Object f73522f;

        public PendingMessageInfo(PlayerMessage playerMessage) {
            this.f73519b = playerMessage;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(PendingMessageInfo pendingMessageInfo) {
            Object obj = this.f73522f;
            if ((obj == null) != (pendingMessageInfo.f73522f == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i3 = this.f73520c - pendingMessageInfo.f73520c;
            return i3 != 0 ? i3 : Util.m74046o(this.f73521d, pendingMessageInfo.f73521d);
        }

        /* JADX INFO: renamed from: b */
        public void m67556b(int i3, long j3, Object obj) {
            this.f73520c = i3;
            this.f73521d = j3;
            this.f73522f = obj;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class PlaybackInfoUpdate {

        /* JADX INFO: renamed from: a */
        private boolean f73523a;

        /* JADX INFO: renamed from: b */
        public PlaybackInfo f73524b;

        /* JADX INFO: renamed from: c */
        public int f73525c;

        /* JADX INFO: renamed from: d */
        public boolean f73526d;

        /* JADX INFO: renamed from: e */
        public int f73527e;

        /* JADX INFO: renamed from: f */
        public boolean f73528f;

        /* JADX INFO: renamed from: g */
        public int f73529g;

        public PlaybackInfoUpdate(PlaybackInfo playbackInfo) {
            this.f73524b = playbackInfo;
        }

        /* JADX INFO: renamed from: b */
        public void m67558b(int i3) {
            this.f73523a |= i3 > 0;
            this.f73525c += i3;
        }

        /* JADX INFO: renamed from: c */
        public void m67559c(int i3) {
            this.f73523a = true;
            this.f73528f = true;
            this.f73529g = i3;
        }

        /* JADX INFO: renamed from: d */
        public void m67560d(PlaybackInfo playbackInfo) {
            this.f73523a |= this.f73524b != playbackInfo;
            this.f73524b = playbackInfo;
        }

        /* JADX INFO: renamed from: e */
        public void m67561e(int i3) {
            if (this.f73526d && this.f73527e != 5) {
                Assertions.m73582a(i3 == 5);
                return;
            }
            this.f73523a = true;
            this.f73526d = true;
            this.f73527e = i3;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface PlaybackInfoUpdateListener {
        /* JADX INFO: renamed from: a */
        void m67562a(PlaybackInfoUpdate playbackInfoUpdate);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class PositionUpdateForPlaylistChange {

        /* JADX INFO: renamed from: a */
        public final MediaSource.MediaPeriodId f73530a;

        /* JADX INFO: renamed from: b */
        public final long f73531b;

        /* JADX INFO: renamed from: c */
        public final long f73532c;

        /* JADX INFO: renamed from: d */
        public final boolean f73533d;

        /* JADX INFO: renamed from: e */
        public final boolean f73534e;

        /* JADX INFO: renamed from: f */
        public final boolean f73535f;

        public PositionUpdateForPlaylistChange(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, boolean z2, boolean z3, boolean z4) {
            this.f73530a = mediaPeriodId;
            this.f73531b = j3;
            this.f73532c = j4;
            this.f73533d = z2;
            this.f73534e = z3;
            this.f73535f = z4;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class SeekPosition {

        /* JADX INFO: renamed from: a */
        public final Timeline f73536a;

        /* JADX INFO: renamed from: b */
        public final int f73537b;

        /* JADX INFO: renamed from: c */
        public final long f73538c;

        public SeekPosition(Timeline timeline, int i3, long j3) {
            this.f73536a = timeline;
            this.f73537b = i3;
            this.f73538c = j3;
        }
    }

    /* JADX INFO: renamed from: A */
    private long m67434A(long j3) {
        MediaPeriodHolder mediaPeriodHolderM67882l = this.f73504u.m67882l();
        if (mediaPeriodHolderM67882l == null) {
            return 0L;
        }
        return Math.max(0L, j3 - mediaPeriodHolderM67882l.m67846y(this.f73481M));
    }

    /* JADX INFO: renamed from: A0 */
    private long m67435A0(MediaSource.MediaPeriodId mediaPeriodId, long j3, boolean z2) {
        return m67437B0(mediaPeriodId, j3, this.f73504u.m67884r() != this.f73504u.m67885s(), z2);
    }

    /* JADX INFO: renamed from: B */
    private void m67436B(MediaPeriod mediaPeriod) {
        if (this.f73504u.m67887y(mediaPeriod)) {
            this.f73504u.m67871C(this.f73481M);
            m67465R();
        }
    }

    /* JADX INFO: renamed from: B0 */
    private long m67437B0(MediaSource.MediaPeriodId mediaPeriodId, long j3, boolean z2, boolean z3) throws ExoPlaybackException {
        m67491f1();
        this.f73472D = false;
        if (z3 || this.f73508y.f73996e == 3) {
            m67475W0(2);
        }
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        MediaPeriodHolder mediaPeriodHolderM67833j = mediaPeriodHolderM67884r;
        while (mediaPeriodHolderM67833j != null && !mediaPeriodId.equals(mediaPeriodHolderM67833j.f73907f.f73917a)) {
            mediaPeriodHolderM67833j = mediaPeriodHolderM67833j.m67833j();
        }
        if (z2 || mediaPeriodHolderM67884r != mediaPeriodHolderM67833j || (mediaPeriodHolderM67833j != null && mediaPeriodHolderM67833j.m67847z(j3) < 0)) {
            for (Renderer renderer : this.f73486b) {
                m67508m(renderer);
            }
            if (mediaPeriodHolderM67833j != null) {
                while (this.f73504u.m67884r() != mediaPeriodHolderM67833j) {
                    this.f73504u.m67878b();
                }
                this.f73504u.m67872D(mediaPeriodHolderM67833j);
                mediaPeriodHolderM67833j.m67845x(1000000000000L);
                m67514p();
            }
        }
        if (mediaPeriodHolderM67833j != null) {
            this.f73504u.m67872D(mediaPeriodHolderM67833j);
            if (!mediaPeriodHolderM67833j.f73905d) {
                mediaPeriodHolderM67833j.f73907f = mediaPeriodHolderM67833j.f73907f.m67849b(j3);
            } else if (mediaPeriodHolderM67833j.f73906e) {
                j3 = mediaPeriodHolderM67833j.f73902a.seekToUs(j3);
                mediaPeriodHolderM67833j.f73902a.discardBuffer(j3 - this.f73498o, this.f73499p);
            }
            m67515p0(j3);
            m67465R();
        } else {
            this.f73504u.m67880f();
            m67515p0(j3);
        }
        m67440D(false);
        this.f73493j.sendEmptyMessage(2);
        return j3;
    }

    /* JADX INFO: renamed from: C */
    private void m67438C(IOException iOException, int i3) {
        ExoPlaybackException exoPlaybackExceptionM67266j = ExoPlaybackException.m67266j(iOException, i3);
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        if (mediaPeriodHolderM67884r != null) {
            exoPlaybackExceptionM67266j = exoPlaybackExceptionM67266j.m67270g(mediaPeriodHolderM67884r.f73907f.f73917a);
        }
        Log.m73737d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM67266j);
        m67488e1(false, false);
        this.f73508y = this.f73508y.m67992f(exoPlaybackExceptionM67266j);
    }

    /* JADX INFO: renamed from: C0 */
    private void m67439C0(PlayerMessage playerMessage) {
        if (playerMessage.m68020f() == C16907C.TIME_UNSET) {
            m67441D0(playerMessage);
            return;
        }
        if (this.f73508y.f73992a.m68261u()) {
            this.f73501r.add(new PendingMessageInfo(playerMessage));
            return;
        }
        PendingMessageInfo pendingMessageInfo = new PendingMessageInfo(playerMessage);
        Timeline timeline = this.f73508y.f73992a;
        if (!m67519r0(pendingMessageInfo, timeline, timeline, this.f73474F, this.f73475G, this.f73496m, this.f73497n)) {
            playerMessage.m68025k(false);
        } else {
            this.f73501r.add(pendingMessageInfo);
            Collections.sort(this.f73501r);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m67440D(boolean z2) {
        MediaPeriodHolder mediaPeriodHolderM67882l = this.f73504u.m67882l();
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolderM67882l == null ? this.f73508y.f73993b : mediaPeriodHolderM67882l.f73907f.f73917a;
        boolean zEquals = this.f73508y.f74002k.equals(mediaPeriodId);
        if (!zEquals) {
            this.f73508y = this.f73508y.m67989c(mediaPeriodId);
        }
        PlaybackInfo playbackInfo = this.f73508y;
        playbackInfo.f74007p = mediaPeriodHolderM67882l == null ? playbackInfo.f74009r : mediaPeriodHolderM67882l.m67832i();
        this.f73508y.f74008q = m67532z();
        if ((!zEquals || z2) && mediaPeriodHolderM67882l != null && mediaPeriodHolderM67882l.f73905d) {
            m67496h1(mediaPeriodHolderM67882l.f73907f.f73917a, mediaPeriodHolderM67882l.m67837n(), mediaPeriodHolderM67882l.m67838o());
        }
    }

    /* JADX INFO: renamed from: D0 */
    private void m67441D0(PlayerMessage playerMessage) {
        if (playerMessage.m68017c() != this.f73495l) {
            this.f73493j.obtainMessage(15, playerMessage).mo73722a();
            return;
        }
        m67505l(playerMessage);
        int i3 = this.f73508y.f73996e;
        if (i3 == 3 || i3 == 2) {
            this.f73493j.sendEmptyMessage(2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0152  */
    /* JADX WARN: Code duplicated, block: B:81:0x016f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0179 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x018e  */
    /* JADX WARN: Code duplicated, block: B:92:0x019a  */
    /* JADX WARN: Code duplicated, block: B:93:0x019c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c3  */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x007c: MOVE (r5 I:??[long, double]) = (r25 I:??[long, double]), block:B:26:0x007b */
    /* JADX INFO: renamed from: E */
    private void m67442E(Timeline timeline, boolean z2) throws Throwable {
        long j3;
        Object obj;
        boolean z3;
        int i3;
        long j4;
        long j5;
        long jM67435A0;
        PositionUpdateForPlaylistChange positionUpdateForPlaylistChangeM67523t0 = m67523t0(timeline, this.f73508y, this.f73480L, this.f73504u, this.f73474F, this.f73475G, this.f73496m, this.f73497n);
        MediaSource.MediaPeriodId mediaPeriodId = positionUpdateForPlaylistChangeM67523t0.f73530a;
        long j6 = positionUpdateForPlaylistChangeM67523t0.f73532c;
        boolean z4 = positionUpdateForPlaylistChangeM67523t0.f73533d;
        long j7 = positionUpdateForPlaylistChangeM67523t0.f73531b;
        int i4 = 1;
        boolean z5 = (this.f73508y.f73993b.equals(mediaPeriodId) && j7 == this.f73508y.f74009r) ? false : true;
        long j8 = C16907C.TIME_UNSET;
        try {
            if (positionUpdateForPlaylistChangeM67523t0.f73534e) {
                if (this.f73508y.f73996e != 1) {
                    m67475W0(4);
                }
                m67511n0(false, false, false, true);
            }
            try {
                if (z5) {
                    j5 = j7;
                    i4 = -1;
                    if (timeline.m68261u()) {
                        jM67435A0 = j5;
                    } else {
                        try {
                            for (MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r(); mediaPeriodHolderM67884r != null; mediaPeriodHolderM67884r = mediaPeriodHolderM67884r.m67833j()) {
                                if (mediaPeriodHolderM67884r.f73907f.f73917a.equals(mediaPeriodId)) {
                                    mediaPeriodHolderM67884r.f73907f = this.f73504u.m67886t(timeline, mediaPeriodHolderM67884r.f73907f);
                                    mediaPeriodHolderM67884r.m67828A();
                                }
                            }
                            j7 = j5;
                            try {
                                jM67435A0 = m67435A0(mediaPeriodId, j7, z4);
                            } catch (Throwable th) {
                                th = th;
                                PlaybackInfo playbackInfo = this.f73508y;
                                Timeline timeline2 = playbackInfo.f73992a;
                                MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f73993b;
                                if (positionUpdateForPlaylistChangeM67523t0.f73535f) {
                                    j8 = j7;
                                }
                                j3 = j7;
                                m67504k1(timeline, mediaPeriodId, timeline2, mediaPeriodId2, j8, false);
                                if (z5) {
                                    PlaybackInfo playbackInfo2 = this.f73508y;
                                    obj = playbackInfo2.f73993b.f77055a;
                                    Timeline timeline3 = playbackInfo2.f73992a;
                                    if (z5) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    long j9 = this.f73508y.f73995d;
                                    if (timeline.mo67156f(obj) == i4) {
                                        i3 = 4;
                                    } else {
                                        i3 = 3;
                                    }
                                    this.f73508y = m67450I(mediaPeriodId, j3, j6, j9, z3, i3);
                                } else {
                                    PlaybackInfo playbackInfo3 = this.f73508y;
                                    obj = playbackInfo3.f73993b.f77055a;
                                    Timeline timeline4 = playbackInfo3.f73992a;
                                    if (z5) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    long j10 = this.f73508y.f73995d;
                                    if (timeline.mo67156f(obj) == i4) {
                                        i3 = 4;
                                    } else {
                                        i3 = 3;
                                    }
                                    this.f73508y = m67450I(mediaPeriodId, j3, j6, j10, z3, i3);
                                }
                                m67513o0();
                                m67521s0(timeline, this.f73508y.f73992a);
                                this.f73508y = this.f73508y.m67996j(timeline);
                                if (!timeline.m68261u()) {
                                    this.f73480L = 0;
                                }
                                m67440D(false);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j7 = j5;
                        }
                    }
                } else {
                    try {
                        i4 = -1;
                        j5 = j7;
                        if (!this.f73504u.m67875J(timeline, this.f73481M, m67528w())) {
                            m67531y0(false);
                        }
                        jM67435A0 = j5;
                    } catch (Throwable th3) {
                        th = th3;
                        i4 = -1;
                        PlaybackInfo playbackInfo4 = this.f73508y;
                        Timeline timeline5 = playbackInfo4.f73992a;
                        MediaSource.MediaPeriodId mediaPeriodId3 = playbackInfo4.f73993b;
                        if (positionUpdateForPlaylistChangeM67523t0.f73535f) {
                            j8 = j7;
                        }
                        j3 = j7;
                        m67504k1(timeline, mediaPeriodId, timeline5, mediaPeriodId3, j8, false);
                        if (z5 || j6 != this.f73508y.f73994c) {
                            PlaybackInfo playbackInfo5 = this.f73508y;
                            obj = playbackInfo5.f73993b.f77055a;
                            Timeline timeline6 = playbackInfo5.f73992a;
                            if (z5 || !z2 || timeline6.m68261u() || timeline6.mo67160l(obj, this.f73497n).f74237h) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            long j11 = this.f73508y.f73995d;
                            if (timeline.mo67156f(obj) == i4) {
                                i3 = 4;
                            } else {
                                i3 = 3;
                            }
                            this.f73508y = m67450I(mediaPeriodId, j3, j6, j11, z3, i3);
                        }
                        m67513o0();
                        m67521s0(timeline, this.f73508y.f73992a);
                        this.f73508y = this.f73508y.m67996j(timeline);
                        if (!timeline.m68261u()) {
                            this.f73480L = 0;
                        }
                        m67440D(false);
                        throw th;
                    }
                }
                PlaybackInfo playbackInfo6 = this.f73508y;
                m67504k1(timeline, mediaPeriodId, playbackInfo6.f73992a, playbackInfo6.f73993b, positionUpdateForPlaylistChangeM67523t0.f73535f ? jM67435A0 : -9223372036854775807L, false);
                if (z5 || j6 != this.f73508y.f73994c) {
                    PlaybackInfo playbackInfo7 = this.f73508y;
                    Object obj2 = playbackInfo7.f73993b.f77055a;
                    Timeline timeline7 = playbackInfo7.f73992a;
                    this.f73508y = m67450I(mediaPeriodId, jM67435A0, j6, this.f73508y.f73995d, z5 && z2 && !timeline7.m68261u() && !timeline7.mo67160l(obj2, this.f73497n).f74237h, timeline.mo67156f(obj2) == i4 ? 4 : 3);
                }
                m67513o0();
                m67521s0(timeline, this.f73508y.f73992a);
                this.f73508y = this.f73508y.m67996j(timeline);
                if (!timeline.m68261u()) {
                    this.f73480L = null;
                }
                m67440D(false);
            } catch (Throwable th4) {
                th = th4;
                j7 = j4;
            }
        } catch (Throwable th5) {
            th = th5;
            i4 = -1;
        }
    }

    /* JADX INFO: renamed from: E0 */
    private void m67443E0(final PlayerMessage playerMessage) {
        Looper looperM68017c = playerMessage.m68017c();
        if (looperM68017c.getThread().isAlive()) {
            this.f73502s.createHandler(looperM68017c, null).post(new Runnable() { // from class: com.google.android.exoplayer2.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76352b.m67464Q(playerMessage);
                }
            });
        } else {
            Log.m73742i("TAG", "Trying to send message on a dead thread.");
            playerMessage.m68025k(false);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m67444F(MediaPeriod mediaPeriod) throws ExoPlaybackException {
        if (this.f73504u.m67887y(mediaPeriod)) {
            MediaPeriodHolder mediaPeriodHolderM67882l = this.f73504u.m67882l();
            mediaPeriodHolderM67882l.m67839p(this.f73500q.getPlaybackParameters().f74015b, this.f73508y.f73992a);
            m67496h1(mediaPeriodHolderM67882l.f73907f.f73917a, mediaPeriodHolderM67882l.m67837n(), mediaPeriodHolderM67882l.m67838o());
            if (mediaPeriodHolderM67882l == this.f73504u.m67884r()) {
                m67515p0(mediaPeriodHolderM67882l.f73907f.f73918b);
                m67514p();
                PlaybackInfo playbackInfo = this.f73508y;
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f73993b;
                long j3 = mediaPeriodHolderM67882l.f73907f.f73918b;
                this.f73508y = m67450I(mediaPeriodId, j3, playbackInfo.f73994c, j3, false, 5);
            }
            m67465R();
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m67445F0(long j3) {
        for (Renderer renderer : this.f73486b) {
            if (renderer.getStream() != null) {
                m67447G0(renderer, j3);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m67446G(PlaybackParameters playbackParameters, float f3, boolean z2, boolean z3) {
        if (z2) {
            if (z3) {
                this.f73509z.m67558b(1);
            }
            this.f73508y = this.f73508y.m67993g(playbackParameters);
        }
        m67507l1(playbackParameters.f74015b);
        for (Renderer renderer : this.f73486b) {
            if (renderer != null) {
                renderer.mo67208e(f3, playbackParameters.f74015b);
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m67447G0(Renderer renderer, long j3) {
        renderer.setCurrentStreamFinal();
        if (renderer instanceof TextRenderer) {
            ((TextRenderer) renderer).m72262L(j3);
        }
    }

    /* JADX INFO: renamed from: H */
    private void m67448H(PlaybackParameters playbackParameters, boolean z2) {
        m67446G(playbackParameters, playbackParameters.f74015b, true, z2);
    }

    /* JADX INFO: renamed from: H0 */
    private void m67449H0(boolean z2, AtomicBoolean atomicBoolean) {
        if (this.f73476H != z2) {
            this.f73476H = z2;
            if (!z2) {
                for (Renderer renderer : this.f73486b) {
                    if (!m67459N(renderer) && this.f73487c.remove(renderer)) {
                        renderer.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private PlaybackInfo m67450I(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, long j5, boolean z2, int i3) {
        List listM80208z;
        TrackGroupArray trackGroupArray;
        TrackSelectorResult trackSelectorResult;
        this.f73483O = (!this.f73483O && j3 == this.f73508y.f74009r && mediaPeriodId.equals(this.f73508y.f73993b)) ? false : true;
        m67513o0();
        PlaybackInfo playbackInfo = this.f73508y;
        TrackGroupArray trackGroupArray2 = playbackInfo.f73999h;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.f74000i;
        List list = playbackInfo.f74001j;
        if (this.f73505v.m67915t()) {
            MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
            TrackGroupArray trackGroupArrayM67837n = mediaPeriodHolderM67884r == null ? TrackGroupArray.f77301f : mediaPeriodHolderM67884r.m67837n();
            TrackSelectorResult trackSelectorResultM67838o = mediaPeriodHolderM67884r == null ? this.f73490g : mediaPeriodHolderM67884r.m67838o();
            ImmutableList immutableListM67520s = m67520s(trackSelectorResultM67838o.f79472c);
            if (mediaPeriodHolderM67884r != null) {
                MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderM67884r.f73907f;
                if (mediaPeriodInfo.f73919c != j4) {
                    mediaPeriodHolderM67884r.f73907f = mediaPeriodInfo.m67848a(j4);
                }
            }
            trackGroupArray = trackGroupArrayM67837n;
            trackSelectorResult = trackSelectorResultM67838o;
            listM80208z = immutableListM67520s;
        } else if (mediaPeriodId.equals(this.f73508y.f73993b)) {
            listM80208z = list;
            trackGroupArray = trackGroupArray2;
            trackSelectorResult = trackSelectorResult2;
        } else {
            trackGroupArray = TrackGroupArray.f77301f;
            trackSelectorResult = this.f73490g;
            listM80208z = ImmutableList.m80208z();
        }
        if (z2) {
            this.f73509z.m67561e(i3);
        }
        return this.f73508y.m67990d(mediaPeriodId, j3, j4, j5, m67532z(), trackGroupArray, trackSelectorResult, listM80208z);
    }

    /* JADX INFO: renamed from: I0 */
    private void m67451I0(PlaybackParameters playbackParameters) {
        this.f73493j.removeMessages(16);
        this.f73500q.mo67248b(playbackParameters);
    }

    /* JADX INFO: renamed from: J */
    private boolean m67452J(Renderer renderer, MediaPeriodHolder mediaPeriodHolder) {
        MediaPeriodHolder mediaPeriodHolderM67833j = mediaPeriodHolder.m67833j();
        return mediaPeriodHolder.f73907f.f73922f && mediaPeriodHolderM67833j.f73905d && ((renderer instanceof TextRenderer) || (renderer instanceof MetadataRenderer) || renderer.mo67206c() >= mediaPeriodHolderM67833j.m67836m());
    }

    /* JADX INFO: renamed from: J0 */
    private void m67453J0(MediaSourceListUpdateMessage mediaSourceListUpdateMessage) throws Throwable {
        this.f73509z.m67558b(1);
        if (mediaSourceListUpdateMessage.f73513c != -1) {
            this.f73480L = new SeekPosition(new PlaylistTimeline(mediaSourceListUpdateMessage.f73511a, mediaSourceListUpdateMessage.f73512b), mediaSourceListUpdateMessage.f73513c, mediaSourceListUpdateMessage.f73514d);
        }
        m67442E(this.f73505v.m67908D(mediaSourceListUpdateMessage.f73511a, mediaSourceListUpdateMessage.f73512b), false);
    }

    /* JADX INFO: renamed from: K */
    private boolean m67454K() {
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        if (!mediaPeriodHolderM67885s.f73905d) {
            return false;
        }
        int i3 = 0;
        while (true) {
            Renderer[] rendererArr = this.f73486b;
            if (i3 >= rendererArr.length) {
                return true;
            }
            Renderer renderer = rendererArr[i3];
            SampleStream sampleStream = mediaPeriodHolderM67885s.f73904c[i3];
            if (renderer.getStream() != sampleStream || (sampleStream != null && !renderer.hasReadStreamToEnd() && !m67452J(renderer, mediaPeriodHolderM67885s))) {
                return false;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m67455K0(boolean z2) {
        if (z2 == this.f73478J) {
            return;
        }
        this.f73478J = z2;
        if (z2 || !this.f73508y.f74006o) {
            return;
        }
        this.f73493j.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: L */
    private static boolean m67456L(boolean z2, MediaSource.MediaPeriodId mediaPeriodId, long j3, MediaSource.MediaPeriodId mediaPeriodId2, Timeline.Period period, long j4) {
        if (z2 || j3 != j4 || !mediaPeriodId.f77055a.equals(mediaPeriodId2.f77055a)) {
            return false;
        }
        if (mediaPeriodId.m70807c() && period.m68284v(mediaPeriodId.f77056b)) {
            return (period.m68273k(mediaPeriodId.f77056b, mediaPeriodId.f77057c) == 4 || period.m68273k(mediaPeriodId.f77056b, mediaPeriodId.f77057c) == 2) ? false : true;
        }
        return mediaPeriodId2.m70807c() && period.m68284v(mediaPeriodId2.f77056b);
    }

    /* JADX INFO: renamed from: L0 */
    private void m67457L0(boolean z2) throws ExoPlaybackException {
        this.f73470B = z2;
        m67513o0();
        if (!this.f73471C || this.f73504u.m67885s() == this.f73504u.m67884r()) {
            return;
        }
        m67531y0(true);
        m67440D(false);
    }

    /* JADX INFO: renamed from: M */
    private boolean m67458M() {
        MediaPeriodHolder mediaPeriodHolderM67882l = this.f73504u.m67882l();
        return (mediaPeriodHolderM67882l == null || mediaPeriodHolderM67882l.m67834k() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: N */
    private static boolean m67459N(Renderer renderer) {
        return renderer.getState() != 0;
    }

    /* JADX INFO: renamed from: N0 */
    private void m67460N0(boolean z2, int i3, boolean z3, int i4) {
        this.f73509z.m67558b(z3 ? 1 : 0);
        this.f73509z.m67559c(i4);
        this.f73508y = this.f73508y.m67991e(z2, i3);
        this.f73472D = false;
        m67484b0(z2);
        if (!m67481Z0()) {
            m67491f1();
            m67501j1();
            return;
        }
        int i5 = this.f73508y.f73996e;
        if (i5 == 3) {
            m67487c1();
            this.f73493j.sendEmptyMessage(2);
        } else if (i5 == 2) {
            this.f73493j.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: renamed from: O */
    private boolean m67461O() {
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        long j3 = mediaPeriodHolderM67884r.f73907f.f73921e;
        return mediaPeriodHolderM67884r.f73905d && (j3 == C16907C.TIME_UNSET || this.f73508y.f74009r < j3 || !m67481Z0());
    }

    /* JADX INFO: renamed from: P */
    private static boolean m67462P(PlaybackInfo playbackInfo, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f73993b;
        Timeline timeline = playbackInfo.f73992a;
        return timeline.m68261u() || timeline.mo67160l(mediaPeriodId.f77055a, period).f74237h;
    }

    /* JADX INFO: renamed from: P0 */
    private void m67463P0(PlaybackParameters playbackParameters) {
        m67451I0(playbackParameters);
        m67448H(this.f73500q.getPlaybackParameters(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ void m67464Q(PlayerMessage playerMessage) {
        try {
            m67505l(playerMessage);
        } catch (ExoPlaybackException e3) {
            Log.m73737d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e3);
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: R */
    private void m67465R() {
        boolean zM67479Y0 = m67479Y0();
        this.f73473E = zM67479Y0;
        if (zM67479Y0) {
            this.f73504u.m67882l().m67831d(this.f73481M);
        }
        m67493g1();
    }

    /* JADX INFO: renamed from: R0 */
    private void m67466R0(int i3) throws ExoPlaybackException {
        this.f73474F = i3;
        if (!this.f73504u.m67876K(this.f73508y.f73992a, i3)) {
            m67531y0(true);
        }
        m67440D(false);
    }

    /* JADX INFO: renamed from: S */
    private void m67467S() {
        this.f73509z.m67560d(this.f73508y);
        if (this.f73509z.f73523a) {
            this.f73503t.m67562a(this.f73509z);
            this.f73509z = new PlaybackInfoUpdate(this.f73508y);
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m67468S0(SeekParameters seekParameters) {
        this.f73507x = seekParameters;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* JADX INFO: renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m67469T(long j3, long j4) {
        if (this.f73501r.isEmpty() || this.f73508y.f73993b.m70807c()) {
            return;
        }
        if (this.f73483O) {
            j3--;
            this.f73483O = false;
        }
        PlaybackInfo playbackInfo = this.f73508y;
        int iMo67156f = playbackInfo.f73992a.mo67156f(playbackInfo.f73993b.f77055a);
        int iMin = Math.min(this.f73482N, this.f73501r.size());
        PendingMessageInfo pendingMessageInfo = iMin > 0 ? (PendingMessageInfo) this.f73501r.get(iMin - 1) : null;
        while (pendingMessageInfo != null) {
            int i3 = pendingMessageInfo.f73520c;
            if (i3 <= iMo67156f && (i3 != iMo67156f || pendingMessageInfo.f73521d <= j3)) {
                break;
            }
            int i4 = iMin - 1;
            pendingMessageInfo = i4 > 0 ? (PendingMessageInfo) this.f73501r.get(iMin - 2) : null;
            iMin = i4;
        }
        if (iMin < this.f73501r.size()) {
            PendingMessageInfo pendingMessageInfo2 = (PendingMessageInfo) this.f73501r.get(iMin);
            while (pendingMessageInfo2 != null && pendingMessageInfo2.f73522f != null) {
                int i5 = pendingMessageInfo2.f73520c;
                if (i5 >= iMo67156f && (i5 != iMo67156f || pendingMessageInfo2.f73521d > j3)) {
                    break;
                }
                iMin++;
                pendingMessageInfo2 = iMin < this.f73501r.size() ? (PendingMessageInfo) this.f73501r.get(iMin) : null;
            }
            while (pendingMessageInfo2 != null && pendingMessageInfo2.f73522f != null && pendingMessageInfo2.f73520c == iMo67156f) {
                long j5 = pendingMessageInfo2.f73521d;
                if (j5 <= j3 || j5 > j4) {
                    break;
                }
                try {
                    m67441D0(pendingMessageInfo2.f73519b);
                    if (pendingMessageInfo2.f73519b.m68016b() || pendingMessageInfo2.f73519b.m68024j()) {
                        this.f73501r.remove(iMin);
                    } else {
                        iMin++;
                    }
                    pendingMessageInfo2 = iMin < this.f73501r.size() ? (PendingMessageInfo) this.f73501r.get(iMin) : null;
                } catch (Throwable th) {
                    if (pendingMessageInfo2.f73519b.m68016b() || pendingMessageInfo2.f73519b.m68024j()) {
                        this.f73501r.remove(iMin);
                    }
                    throw th;
                }
            }
            this.f73482N = iMin;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m67470U() {
        MediaPeriodInfo mediaPeriodInfoM67883q;
        this.f73504u.m67871C(this.f73481M);
        if (this.f73504u.m67874H() && (mediaPeriodInfoM67883q = this.f73504u.m67883q(this.f73481M, this.f73508y)) != null) {
            MediaPeriodHolder mediaPeriodHolderM67881g = this.f73504u.m67881g(this.f73488d, this.f73489f, this.f73491h.getAllocator(), this.f73505v, mediaPeriodInfoM67883q, this.f73490g);
            mediaPeriodHolderM67881g.f73902a.mo70676f(this, mediaPeriodInfoM67883q.f73918b);
            if (this.f73504u.m67884r() == mediaPeriodHolderM67881g) {
                m67515p0(mediaPeriodInfoM67883q.f73918b);
            }
            m67440D(false);
        }
        if (!this.f73473E) {
            m67465R();
        } else {
            this.f73473E = m67458M();
            m67493g1();
        }
    }

    /* JADX INFO: renamed from: U0 */
    private void m67471U0(boolean z2) throws ExoPlaybackException {
        this.f73475G = z2;
        if (!this.f73504u.m67877L(this.f73508y.f73992a, z2)) {
            m67531y0(true);
        }
        m67440D(false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX INFO: renamed from: V */
    private void m67472V() {
        boolean z2;
        boolean z3 = false;
        while (m67477X0()) {
            if (z3) {
                m67467S();
            }
            MediaPeriodHolder mediaPeriodHolder = (MediaPeriodHolder) Assertions.m73586e(this.f73504u.m67878b());
            if (this.f73508y.f73993b.f77055a.equals(mediaPeriodHolder.f73907f.f73917a.f77055a)) {
                MediaSource.MediaPeriodId mediaPeriodId = this.f73508y.f73993b;
                if (mediaPeriodId.f77056b == -1) {
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodHolder.f73907f.f73917a;
                    if (mediaPeriodId2.f77056b != -1 || mediaPeriodId.f77059e == mediaPeriodId2.f77059e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f73907f;
            MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodInfo.f73917a;
            long j3 = mediaPeriodInfo.f73918b;
            this.f73508y = m67450I(mediaPeriodId3, j3, mediaPeriodInfo.f73919c, j3, !z2, 0);
            m67513o0();
            m67501j1();
            z3 = true;
        }
    }

    /* JADX INFO: renamed from: V0 */
    private void m67473V0(ShuffleOrder shuffleOrder) throws Throwable {
        this.f73509z.m67558b(1);
        m67442E(this.f73505v.m67909E(shuffleOrder), false);
    }

    /* JADX INFO: renamed from: W */
    private void m67474W() {
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        if (mediaPeriodHolderM67885s == null) {
            return;
        }
        int i3 = 0;
        if (mediaPeriodHolderM67885s.m67833j() != null && !this.f73471C) {
            if (m67454K()) {
                if (mediaPeriodHolderM67885s.m67833j().f73905d || this.f73481M >= mediaPeriodHolderM67885s.m67833j().m67836m()) {
                    TrackSelectorResult trackSelectorResultM67838o = mediaPeriodHolderM67885s.m67838o();
                    MediaPeriodHolder mediaPeriodHolderM67879c = this.f73504u.m67879c();
                    TrackSelectorResult trackSelectorResultM67838o2 = mediaPeriodHolderM67879c.m67838o();
                    Timeline timeline = this.f73508y.f73992a;
                    m67504k1(timeline, mediaPeriodHolderM67879c.f73907f.f73917a, timeline, mediaPeriodHolderM67885s.f73907f.f73917a, C16907C.TIME_UNSET, false);
                    if (mediaPeriodHolderM67879c.f73905d && mediaPeriodHolderM67879c.f73902a.readDiscontinuity() != C16907C.TIME_UNSET) {
                        m67445F0(mediaPeriodHolderM67879c.m67836m());
                        return;
                    }
                    for (int i4 = 0; i4 < this.f73486b.length; i4++) {
                        boolean zM72852c = trackSelectorResultM67838o.m72852c(i4);
                        boolean zM72852c2 = trackSelectorResultM67838o2.m72852c(i4);
                        if (zM72852c && !this.f73486b[i4].isCurrentStreamFinal()) {
                            boolean z2 = this.f73488d[i4].getTrackType() == -2;
                            RendererConfiguration rendererConfiguration = trackSelectorResultM67838o.f79471b[i4];
                            RendererConfiguration rendererConfiguration2 = trackSelectorResultM67838o2.f79471b[i4];
                            if (!zM72852c2 || !rendererConfiguration2.equals(rendererConfiguration) || z2) {
                                m67447G0(this.f73486b[i4], mediaPeriodHolderM67879c.m67836m());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!mediaPeriodHolderM67885s.f73907f.f73925i && !this.f73471C) {
            return;
        }
        while (true) {
            Renderer[] rendererArr = this.f73486b;
            if (i3 >= rendererArr.length) {
                return;
            }
            Renderer renderer = rendererArr[i3];
            SampleStream sampleStream = mediaPeriodHolderM67885s.f73904c[i3];
            if (sampleStream != null && renderer.getStream() == sampleStream && renderer.hasReadStreamToEnd()) {
                long j3 = mediaPeriodHolderM67885s.f73907f.f73921e;
                m67447G0(renderer, (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? -9223372036854775807L : mediaPeriodHolderM67885s.m67835l() + mediaPeriodHolderM67885s.f73907f.f73921e);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: W0 */
    private void m67475W0(int i3) {
        PlaybackInfo playbackInfo = this.f73508y;
        if (playbackInfo.f73996e != i3) {
            if (i3 != 2) {
                this.f73485Q = C16907C.TIME_UNSET;
            }
            this.f73508y = playbackInfo.m67994h(i3);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m67476X() throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        if (mediaPeriodHolderM67885s == null || this.f73504u.m67884r() == mediaPeriodHolderM67885s || mediaPeriodHolderM67885s.f73908g || !m67503k0()) {
            return;
        }
        m67514p();
    }

    /* JADX INFO: renamed from: X0 */
    private boolean m67477X0() {
        MediaPeriodHolder mediaPeriodHolderM67884r;
        MediaPeriodHolder mediaPeriodHolderM67833j;
        return m67481Z0() && !this.f73471C && (mediaPeriodHolderM67884r = this.f73504u.m67884r()) != null && (mediaPeriodHolderM67833j = mediaPeriodHolderM67884r.m67833j()) != null && this.f73481M >= mediaPeriodHolderM67833j.m67836m() && mediaPeriodHolderM67833j.f73908g;
    }

    /* JADX INFO: renamed from: Y */
    private void m67478Y() throws Throwable {
        m67442E(this.f73505v.m67912i(), true);
    }

    /* JADX INFO: renamed from: Y0 */
    private boolean m67479Y0() {
        if (!m67458M()) {
            return false;
        }
        MediaPeriodHolder mediaPeriodHolderM67882l = this.f73504u.m67882l();
        long jM67434A = m67434A(mediaPeriodHolderM67882l.m67834k());
        long jM67846y = mediaPeriodHolderM67882l == this.f73504u.m67884r() ? mediaPeriodHolderM67882l.m67846y(this.f73481M) : mediaPeriodHolderM67882l.m67846y(this.f73481M) - mediaPeriodHolderM67882l.f73907f.f73918b;
        boolean zMo67241a = this.f73491h.mo67241a(jM67846y, jM67434A, this.f73500q.getPlaybackParameters().f74015b);
        if (zMo67241a || jM67434A >= 500000) {
            return zMo67241a;
        }
        if (this.f73498o <= 0 && !this.f73499p) {
            return zMo67241a;
        }
        this.f73504u.m67884r().f73902a.discardBuffer(this.f73508y.f74009r, false);
        return this.f73491h.mo67241a(jM67846y, jM67434A, this.f73500q.getPlaybackParameters().f74015b);
    }

    /* JADX INFO: renamed from: Z */
    private void m67480Z(MoveMediaItemsMessage moveMediaItemsMessage) throws Throwable {
        this.f73509z.m67558b(1);
        m67442E(this.f73505v.m67916w(moveMediaItemsMessage.f73515a, moveMediaItemsMessage.f73516b, moveMediaItemsMessage.f73517c, moveMediaItemsMessage.f73518d), false);
    }

    /* JADX INFO: renamed from: Z0 */
    private boolean m67481Z0() {
        PlaybackInfo playbackInfo = this.f73508y;
        return playbackInfo.f74003l && playbackInfo.f74004m == 0;
    }

    /* JADX INFO: renamed from: a0 */
    private void m67482a0() {
        for (MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r(); mediaPeriodHolderM67884r != null; mediaPeriodHolderM67884r = mediaPeriodHolderM67884r.m67833j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM67884r.m67838o().f79472c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo70848d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a1 */
    private boolean m67483a1(boolean z2) {
        if (this.f73479K == 0) {
            return m67461O();
        }
        if (!z2) {
            return false;
        }
        if (!this.f73508y.f73998g) {
            return true;
        }
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        long jMo67235b = m67485b1(this.f73508y.f73992a, mediaPeriodHolderM67884r.f73907f.f73917a) ? this.f73506w.mo67235b() : C16907C.TIME_UNSET;
        MediaPeriodHolder mediaPeriodHolderM67882l = this.f73504u.m67882l();
        return (mediaPeriodHolderM67882l.m67840q() && mediaPeriodHolderM67882l.f73907f.f73925i) || (mediaPeriodHolderM67882l.f73907f.f73917a.m70807c() && !mediaPeriodHolderM67882l.f73905d) || this.f73491h.mo67242b(this.f73508y.f73992a, mediaPeriodHolderM67884r.f73907f.f73917a, m67532z(), this.f73500q.getPlaybackParameters().f74015b, this.f73472D, jMo67235b);
    }

    /* JADX INFO: renamed from: b0 */
    private void m67484b0(boolean z2) {
        for (MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r(); mediaPeriodHolderM67884r != null; mediaPeriodHolderM67884r = mediaPeriodHolderM67884r.m67833j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM67884r.m67838o().f79472c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo70850f(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b1 */
    private boolean m67485b1(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (mediaPeriodId.m70807c() || timeline.m68261u()) {
            return false;
        }
        timeline.m68260r(timeline.mo67160l(mediaPeriodId.f77055a, this.f73497n).f74234d, this.f73496m);
        if (!this.f73496m.m68294h()) {
            return false;
        }
        Timeline.Window window = this.f73496m;
        return window.f74268k && window.f74265h != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: c0 */
    private void m67486c0() {
        for (MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r(); mediaPeriodHolderM67884r != null; mediaPeriodHolderM67884r = mediaPeriodHolderM67884r.m67833j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM67884r.m67838o().f79472c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo70849e();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    private void m67487c1() {
        this.f73472D = false;
        this.f73500q.m67251f();
        for (Renderer renderer : this.f73486b) {
            if (m67459N(renderer)) {
                renderer.start();
            }
        }
    }

    /* JADX INFO: renamed from: e1 */
    private void m67488e1(boolean z2, boolean z3) {
        m67511n0(z2 || !this.f73476H, false, true, false);
        this.f73509z.m67558b(z3 ? 1 : 0);
        this.f73491h.onStopped();
        m67475W0(1);
    }

    /* JADX INFO: renamed from: f0 */
    private void m67490f0() {
        this.f73509z.m67558b(1);
        m67511n0(false, false, false, true);
        this.f73491h.onPrepared();
        m67475W0(this.f73508y.f73992a.m68261u() ? 4 : 2);
        this.f73505v.m67917x(this.f73492i.mo70473d());
        this.f73493j.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: f1 */
    private void m67491f1() {
        this.f73500q.m67252g();
        for (Renderer renderer : this.f73486b) {
            if (m67459N(renderer)) {
                m67518r(renderer);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m67492g0() {
        m67511n0(true, false, true, false);
        m67495h0();
        this.f73491h.onReleased();
        m67475W0(1);
        HandlerThread handlerThread = this.f73494k;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        synchronized (this) {
            this.f73469A = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m67493g1() {
        MediaPeriodHolder mediaPeriodHolderM67882l = this.f73504u.m67882l();
        boolean z2 = this.f73473E || (mediaPeriodHolderM67882l != null && mediaPeriodHolderM67882l.f73902a.isLoading());
        PlaybackInfo playbackInfo = this.f73508y;
        if (z2 != playbackInfo.f73998g) {
            this.f73508y = playbackInfo.m67988b(z2);
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m67495h0() {
        for (int i3 = 0; i3 < this.f73486b.length; i3++) {
            this.f73488d[i3].mo67207d();
            this.f73486b[i3].release();
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m67496h1(MediaSource.MediaPeriodId mediaPeriodId, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
        this.f73491h.mo67243c(this.f73508y.f73992a, mediaPeriodId, this.f73486b, trackGroupArray, trackSelectorResult.f79472c);
    }

    /* JADX INFO: renamed from: i0 */
    private void m67498i0(int i3, int i4, ShuffleOrder shuffleOrder) throws Throwable {
        this.f73509z.m67558b(1);
        m67442E(this.f73505v.m67907B(i3, i4, shuffleOrder), false);
    }

    /* JADX INFO: renamed from: i1 */
    private void m67499i1() throws ExoPlaybackException {
        if (this.f73508y.f73992a.m68261u() || !this.f73505v.m67915t()) {
            return;
        }
        m67470U();
        m67474W();
        m67476X();
        m67472V();
    }

    /* JADX INFO: renamed from: j */
    private void m67500j(MediaSourceListUpdateMessage mediaSourceListUpdateMessage, int i3) throws Throwable {
        this.f73509z.m67558b(1);
        MediaSourceList mediaSourceList = this.f73505v;
        if (i3 == -1) {
            i3 = mediaSourceList.m67914r();
        }
        m67442E(mediaSourceList.m67910f(i3, mediaSourceListUpdateMessage.f73511a, mediaSourceListUpdateMessage.f73512b), false);
    }

    /* JADX INFO: renamed from: j1 */
    private void m67501j1() {
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        if (mediaPeriodHolderM67884r == null) {
            return;
        }
        long discontinuity = mediaPeriodHolderM67884r.f73905d ? mediaPeriodHolderM67884r.f73902a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C16907C.TIME_UNSET) {
            m67515p0(discontinuity);
            if (discontinuity != this.f73508y.f74009r) {
                PlaybackInfo playbackInfo = this.f73508y;
                this.f73508y = m67450I(playbackInfo.f73993b, discontinuity, playbackInfo.f73994c, discontinuity, true, 5);
            }
        } else {
            long jM67253h = this.f73500q.m67253h(mediaPeriodHolderM67884r != this.f73504u.m67885s());
            this.f73481M = jM67253h;
            long jM67846y = mediaPeriodHolderM67884r.m67846y(jM67253h);
            m67469T(this.f73508y.f74009r, jM67846y);
            this.f73508y.m67999n(jM67846y);
        }
        this.f73508y.f74007p = this.f73504u.m67882l().m67832i();
        this.f73508y.f74008q = m67532z();
        PlaybackInfo playbackInfo2 = this.f73508y;
        if (playbackInfo2.f74003l && playbackInfo2.f73996e == 3 && m67485b1(playbackInfo2.f73992a, playbackInfo2.f73993b) && this.f73508y.f74005n.f74015b == 1.0f) {
            float fMo67234a = this.f73506w.mo67234a(m67522t(), m67532z());
            if (this.f73500q.getPlaybackParameters().f74015b != fMo67234a) {
                m67451I0(this.f73508y.f74005n.m68003d(fMo67234a));
                m67446G(this.f73508y.f74005n, this.f73500q.getPlaybackParameters().f74015b, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m67502k() throws ExoPlaybackException {
        m67509m0();
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m67503k0() {
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        TrackSelectorResult trackSelectorResultM67838o = mediaPeriodHolderM67885s.m67838o();
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            Renderer[] rendererArr = this.f73486b;
            if (i3 >= rendererArr.length) {
                return !z2;
            }
            Renderer renderer = rendererArr[i3];
            if (m67459N(renderer)) {
                boolean z3 = renderer.getStream() != mediaPeriodHolderM67885s.f73904c[i3];
                if (!trackSelectorResultM67838o.m72852c(i3) || z3) {
                    if (!renderer.isCurrentStreamFinal()) {
                        renderer.mo67209f(m67524u(trackSelectorResultM67838o.f79472c[i3]), mediaPeriodHolderM67885s.f73904c[i3], mediaPeriodHolderM67885s.m67836m(), mediaPeriodHolderM67885s.m67835l());
                    } else if (renderer.isEnded()) {
                        m67508m(renderer);
                    } else {
                        z2 = true;
                    }
                }
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: k1 */
    private void m67504k1(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline2, MediaSource.MediaPeriodId mediaPeriodId2, long j3, boolean z2) {
        if (!m67485b1(timeline, mediaPeriodId)) {
            PlaybackParameters playbackParameters = mediaPeriodId.m70807c() ? PlaybackParameters.f74011f : this.f73508y.f74005n;
            if (this.f73500q.getPlaybackParameters().equals(playbackParameters)) {
                return;
            }
            m67451I0(playbackParameters);
            m67446G(this.f73508y.f74005n, playbackParameters.f74015b, false, false);
            return;
        }
        timeline.m68260r(timeline.mo67160l(mediaPeriodId.f77055a, this.f73497n).f74234d, this.f73496m);
        this.f73506w.mo67238e((MediaItem.LiveConfiguration) Util.m74036j(this.f73496m.f74270m));
        if (j3 != C16907C.TIME_UNSET) {
            this.f73506w.mo67237d(m67526v(timeline, mediaPeriodId.f77055a, j3));
            return;
        }
        if (!Util.m74015c(!timeline2.m68261u() ? timeline2.m68260r(timeline2.mo67160l(mediaPeriodId2.f77055a, this.f73497n).f74234d, this.f73496m).f74260b : null, this.f73496m.f74260b) || z2) {
            this.f73506w.mo67237d(C16907C.TIME_UNSET);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m67505l(PlayerMessage playerMessage) {
        if (playerMessage.m68024j()) {
            return;
        }
        try {
            playerMessage.m68021g().handleMessage(playerMessage.m68023i(), playerMessage.m68019e());
        } finally {
            playerMessage.m68025k(true);
        }
    }

    /* JADX INFO: renamed from: l0 */
    private void m67506l0() throws ExoPlaybackException {
        float f3 = this.f73500q.getPlaybackParameters().f74015b;
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        boolean z2 = true;
        for (MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r(); mediaPeriodHolderM67884r != null && mediaPeriodHolderM67884r.f73905d; mediaPeriodHolderM67884r = mediaPeriodHolderM67884r.m67833j()) {
            TrackSelectorResult trackSelectorResultM67843v = mediaPeriodHolderM67884r.m67843v(f3, this.f73508y.f73992a);
            if (!trackSelectorResultM67843v.m72850a(mediaPeriodHolderM67884r.m67838o())) {
                if (z2) {
                    MediaPeriodHolder mediaPeriodHolderM67884r2 = this.f73504u.m67884r();
                    boolean zM67872D = this.f73504u.m67872D(mediaPeriodHolderM67884r2);
                    boolean[] zArr = new boolean[this.f73486b.length];
                    long jM67830b = mediaPeriodHolderM67884r2.m67830b(trackSelectorResultM67843v, this.f73508y.f74009r, zM67872D, zArr);
                    PlaybackInfo playbackInfo = this.f73508y;
                    boolean z3 = (playbackInfo.f73996e == 4 || jM67830b == playbackInfo.f74009r) ? false : true;
                    PlaybackInfo playbackInfo2 = this.f73508y;
                    this.f73508y = m67450I(playbackInfo2.f73993b, jM67830b, playbackInfo2.f73994c, playbackInfo2.f73995d, z3, 5);
                    if (z3) {
                        m67515p0(jM67830b);
                    }
                    boolean[] zArr2 = new boolean[this.f73486b.length];
                    int i3 = 0;
                    while (true) {
                        Renderer[] rendererArr = this.f73486b;
                        if (i3 >= rendererArr.length) {
                            break;
                        }
                        Renderer renderer = rendererArr[i3];
                        boolean zM67459N = m67459N(renderer);
                        zArr2[i3] = zM67459N;
                        SampleStream sampleStream = mediaPeriodHolderM67884r2.f73904c[i3];
                        if (zM67459N) {
                            if (sampleStream != renderer.getStream()) {
                                m67508m(renderer);
                            } else if (zArr[i3]) {
                                renderer.resetPosition(this.f73481M);
                            }
                        }
                        i3++;
                    }
                    m67516q(zArr2);
                } else {
                    this.f73504u.m67872D(mediaPeriodHolderM67884r);
                    if (mediaPeriodHolderM67884r.f73905d) {
                        mediaPeriodHolderM67884r.m67829a(trackSelectorResultM67843v, Math.max(mediaPeriodHolderM67884r.f73907f.f73918b, mediaPeriodHolderM67884r.m67846y(this.f73481M)), false);
                    }
                }
                m67440D(true);
                if (this.f73508y.f73996e != 4) {
                    m67465R();
                    m67501j1();
                    this.f73493j.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (mediaPeriodHolderM67884r == mediaPeriodHolderM67885s) {
                z2 = false;
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    private void m67507l1(float f3) {
        for (MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r(); mediaPeriodHolderM67884r != null; mediaPeriodHolderM67884r = mediaPeriodHolderM67884r.m67833j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM67884r.m67838o().f79472c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onPlaybackSpeed(f3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m67508m(Renderer renderer) {
        if (m67459N(renderer)) {
            this.f73500q.m67247a(renderer);
            m67518r(renderer);
            renderer.disable();
            this.f73479K--;
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m67509m0() throws ExoPlaybackException {
        m67506l0();
        m67531y0(true);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01a3  */
    /* JADX INFO: renamed from: n */
    private void m67510n() throws ExoPlaybackException {
        boolean z2;
        boolean z3;
        int i3;
        long jUptimeMillis = this.f73502s.uptimeMillis();
        this.f73493j.removeMessages(2);
        m67499i1();
        int i4 = this.f73508y.f73996e;
        if (i4 == 1 || i4 == 4) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        if (mediaPeriodHolderM67884r == null) {
            m67529w0(jUptimeMillis, 10L);
            return;
        }
        TraceUtil.m73948a("doSomeWork");
        m67501j1();
        if (mediaPeriodHolderM67884r.f73905d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            mediaPeriodHolderM67884r.f73902a.discardBuffer(this.f73508y.f74009r - this.f73498o, this.f73499p);
            int i5 = 0;
            z2 = true;
            z3 = true;
            while (true) {
                Renderer[] rendererArr = this.f73486b;
                if (i5 >= rendererArr.length) {
                    break;
                }
                Renderer renderer = rendererArr[i5];
                if (m67459N(renderer)) {
                    renderer.render(this.f73481M, jElapsedRealtime);
                    z2 = z2 && renderer.isEnded();
                    boolean z4 = mediaPeriodHolderM67884r.f73904c[i5] != renderer.getStream();
                    boolean z5 = z4 || (!z4 && renderer.hasReadStreamToEnd()) || renderer.isReady() || renderer.isEnded();
                    z3 = z3 && z5;
                    if (!z5) {
                        renderer.maybeThrowStreamError();
                    }
                }
                i5++;
            }
        } else {
            mediaPeriodHolderM67884r.f73902a.maybeThrowPrepareError();
            z2 = true;
            z3 = true;
        }
        long j3 = mediaPeriodHolderM67884r.f73907f.f73921e;
        boolean z6 = z2 && mediaPeriodHolderM67884r.f73905d && (j3 == C16907C.TIME_UNSET || j3 <= this.f73508y.f74009r);
        if (z6 && this.f73471C) {
            this.f73471C = false;
            m67460N0(false, this.f73508y.f74004m, false, 5);
        }
        if (z6 && mediaPeriodHolderM67884r.f73907f.f73925i) {
            m67475W0(4);
            m67491f1();
        } else if (this.f73508y.f73996e == 2 && m67483a1(z3)) {
            m67475W0(3);
            this.f73484P = null;
            if (m67481Z0()) {
                m67487c1();
            }
        } else if (this.f73508y.f73996e == 3 && (this.f73479K != 0 ? !z3 : !m67461O())) {
            this.f73472D = m67481Z0();
            m67475W0(2);
            if (this.f73472D) {
                m67486c0();
                this.f73506w.mo67236c();
            }
            m67491f1();
        }
        if (this.f73508y.f73996e == 2) {
            int i6 = 0;
            while (true) {
                Renderer[] rendererArr2 = this.f73486b;
                if (i6 >= rendererArr2.length) {
                    break;
                }
                if (m67459N(rendererArr2[i6]) && this.f73486b[i6].getStream() == mediaPeriodHolderM67884r.f73904c[i6]) {
                    this.f73486b[i6].maybeThrowStreamError();
                }
                i6++;
            }
            PlaybackInfo playbackInfo = this.f73508y;
            if (playbackInfo.f73998g || playbackInfo.f74008q >= 500000 || !m67458M()) {
                this.f73485Q = C16907C.TIME_UNSET;
            } else if (this.f73485Q == C16907C.TIME_UNSET) {
                this.f73485Q = this.f73502s.elapsedRealtime();
            } else if (this.f73502s.elapsedRealtime() - this.f73485Q >= 4000) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        } else {
            this.f73485Q = C16907C.TIME_UNSET;
        }
        boolean z7 = m67481Z0() && this.f73508y.f73996e == 3;
        boolean z8 = this.f73478J && this.f73477I && z7;
        PlaybackInfo playbackInfo2 = this.f73508y;
        if (playbackInfo2.f74006o != z8) {
            this.f73508y = playbackInfo2.m67995i(z8);
        }
        this.f73477I = false;
        if (!z8 && (i3 = this.f73508y.f73996e) != 4) {
            if (z7 || i3 == 2) {
                m67529w0(jUptimeMillis, 10L);
            } else if (i3 == 3 && this.f73479K != 0) {
                m67529w0(jUptimeMillis, 1000L);
            }
        }
        TraceUtil.m73950c();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5 A[PHI: r4 r5 r7
      0x00a5: PHI (r4v3 com.google.android.exoplayer2.source.MediaSource$MediaPeriodId) = 
      (r4v2 com.google.android.exoplayer2.source.MediaSource$MediaPeriodId)
      (r4v7 com.google.android.exoplayer2.source.MediaSource$MediaPeriodId)
     binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r5v2 long) = (r5v1 long), (r5v15 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef A[PHI: r3
      0x00ef: PHI (r3v3 com.google.android.exoplayer2.Timeline) = 
      (r3v2 com.google.android.exoplayer2.Timeline)
      (r3v2 com.google.android.exoplayer2.Timeline)
      (r3v6 com.google.android.exoplayer2.Timeline)
      (r3v6 com.google.android.exoplayer2.Timeline)
     binds: [B:36:0x00b4, B:38:0x00b8, B:40:0x00c9, B:42:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: n0 */
    private void m67511n0(boolean z2, boolean z3, boolean z4, boolean z5) {
        long j3;
        long j4;
        boolean z6;
        Timeline timeline;
        MediaSource.MediaPeriodId mediaPeriodId;
        this.f73493j.removeMessages(2);
        this.f73484P = null;
        this.f73472D = false;
        this.f73500q.m67252g();
        this.f73481M = 1000000000000L;
        for (Renderer renderer : this.f73486b) {
            try {
                m67508m(renderer);
            } catch (ExoPlaybackException | RuntimeException e3) {
                Log.m73737d("ExoPlayerImplInternal", "Disable failed.", e3);
            }
        }
        if (z2) {
            for (Renderer renderer2 : this.f73486b) {
                if (this.f73487c.remove(renderer2)) {
                    try {
                        renderer2.reset();
                    } catch (RuntimeException e4) {
                        Log.m73737d("ExoPlayerImplInternal", "Reset failed.", e4);
                    }
                }
            }
        }
        this.f73479K = 0;
        PlaybackInfo playbackInfo = this.f73508y;
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f73993b;
        long jLongValue = playbackInfo.f74009r;
        long j5 = (this.f73508y.f73993b.m70807c() || m67462P(this.f73508y, this.f73497n)) ? this.f73508y.f73994c : this.f73508y.f74009r;
        if (z3) {
            this.f73480L = null;
            Pair pairM67530x = m67530x(this.f73508y.f73992a);
            mediaPeriodId2 = (MediaSource.MediaPeriodId) pairM67530x.first;
            jLongValue = ((Long) pairM67530x.second).longValue();
            boolean zEquals = mediaPeriodId2.equals(this.f73508y.f73993b);
            j5 = C16907C.TIME_UNSET;
            if (zEquals) {
                j3 = jLongValue;
                j4 = j5;
                z6 = false;
            } else {
                z6 = true;
                j3 = jLongValue;
                j4 = -9223372036854775807L;
            }
        } else {
            j3 = jLongValue;
            j4 = j5;
            z6 = false;
        }
        this.f73504u.m67880f();
        this.f73473E = false;
        Timeline timelineM68031I = this.f73508y.f73992a;
        if (z4 && (timelineM68031I instanceof PlaylistTimeline)) {
            timelineM68031I = ((PlaylistTimeline) timelineM68031I).m68031I(this.f73505v.m67913q());
            if (mediaPeriodId2.f77056b != -1) {
                timelineM68031I.mo67160l(mediaPeriodId2.f77055a, this.f73497n);
                if (timelineM68031I.m68260r(this.f73497n.f74234d, this.f73496m).m68294h()) {
                    timeline = timelineM68031I;
                    mediaPeriodId = new MediaSource.MediaPeriodId(mediaPeriodId2.f77055a, mediaPeriodId2.f77058d);
                } else {
                    timeline = timelineM68031I;
                    mediaPeriodId = mediaPeriodId2;
                }
            } else {
                timeline = timelineM68031I;
                mediaPeriodId = mediaPeriodId2;
            }
        } else {
            timeline = timelineM68031I;
            mediaPeriodId = mediaPeriodId2;
        }
        PlaybackInfo playbackInfo2 = this.f73508y;
        int i3 = playbackInfo2.f73996e;
        ExoPlaybackException exoPlaybackException = z5 ? null : playbackInfo2.f73997f;
        TrackGroupArray trackGroupArray = z6 ? TrackGroupArray.f77301f : playbackInfo2.f73999h;
        TrackSelectorResult trackSelectorResult = z6 ? this.f73490g : playbackInfo2.f74000i;
        List listM80208z = z6 ? ImmutableList.m80208z() : playbackInfo2.f74001j;
        PlaybackInfo playbackInfo3 = this.f73508y;
        this.f73508y = new PlaybackInfo(timeline, mediaPeriodId, j4, j3, i3, exoPlaybackException, false, trackGroupArray, trackSelectorResult, listM80208z, mediaPeriodId, playbackInfo3.f74003l, playbackInfo3.f74004m, playbackInfo3.f74005n, j3, 0L, j3, 0L, false);
        if (z4) {
            this.f73505v.m67918z();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m67512o(int i3, boolean z2) throws ExoPlaybackException {
        Renderer renderer = this.f73486b[i3];
        if (m67459N(renderer)) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        boolean z3 = mediaPeriodHolderM67885s == this.f73504u.m67884r();
        TrackSelectorResult trackSelectorResultM67838o = mediaPeriodHolderM67885s.m67838o();
        RendererConfiguration rendererConfiguration = trackSelectorResultM67838o.f79471b[i3];
        Format[] formatArrM67524u = m67524u(trackSelectorResultM67838o.f79472c[i3]);
        boolean z4 = m67481Z0() && this.f73508y.f73996e == 3;
        boolean z5 = !z2 && z4;
        this.f73479K++;
        this.f73487c.add(renderer);
        renderer.mo67210g(rendererConfiguration, formatArrM67524u, mediaPeriodHolderM67885s.f73904c[i3], this.f73481M, z5, z3, mediaPeriodHolderM67885s.m67836m(), mediaPeriodHolderM67885s.m67835l());
        renderer.handleMessage(11, new Renderer.WakeupListener() { // from class: com.google.android.exoplayer2.ExoPlayerImplInternal.1
            @Override // com.google.android.exoplayer2.Renderer.WakeupListener
            /* JADX INFO: renamed from: a */
            public void mo67549a() {
                ExoPlayerImplInternal.this.f73477I = true;
            }

            @Override // com.google.android.exoplayer2.Renderer.WakeupListener
            /* JADX INFO: renamed from: b */
            public void mo67550b() {
                ExoPlayerImplInternal.this.f73493j.sendEmptyMessage(2);
            }
        });
        this.f73500q.m67249c(renderer);
        if (z4) {
            renderer.start();
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m67513o0() {
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        this.f73471C = mediaPeriodHolderM67884r != null && mediaPeriodHolderM67884r.f73907f.f73924h && this.f73470B;
    }

    /* JADX INFO: renamed from: p */
    private void m67514p() throws ExoPlaybackException {
        m67516q(new boolean[this.f73486b.length]);
    }

    /* JADX INFO: renamed from: p0 */
    private void m67515p0(long j3) {
        MediaPeriodHolder mediaPeriodHolderM67884r = this.f73504u.m67884r();
        long jM67847z = mediaPeriodHolderM67884r == null ? j3 + 1000000000000L : mediaPeriodHolderM67884r.m67847z(j3);
        this.f73481M = jM67847z;
        this.f73500q.m67250d(jM67847z);
        for (Renderer renderer : this.f73486b) {
            if (m67459N(renderer)) {
                renderer.resetPosition(this.f73481M);
            }
        }
        m67482a0();
    }

    /* JADX INFO: renamed from: q */
    private void m67516q(boolean[] zArr) throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        TrackSelectorResult trackSelectorResultM67838o = mediaPeriodHolderM67885s.m67838o();
        for (int i3 = 0; i3 < this.f73486b.length; i3++) {
            if (!trackSelectorResultM67838o.m72852c(i3) && this.f73487c.remove(this.f73486b[i3])) {
                this.f73486b[i3].reset();
            }
        }
        for (int i4 = 0; i4 < this.f73486b.length; i4++) {
            if (trackSelectorResultM67838o.m72852c(i4)) {
                m67512o(i4, zArr[i4]);
            }
        }
        mediaPeriodHolderM67885s.f73908g = true;
    }

    /* JADX INFO: renamed from: q0 */
    private static void m67517q0(Timeline timeline, PendingMessageInfo pendingMessageInfo, Timeline.Window window, Timeline.Period period) {
        int i3 = timeline.m68260r(timeline.mo67160l(pendingMessageInfo.f73522f, period).f74234d, window).f74275r;
        Object obj = timeline.mo67159k(i3, period, true).f74233c;
        long j3 = period.f74235f;
        pendingMessageInfo.m67556b(i3, j3 != C16907C.TIME_UNSET ? j3 - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX INFO: renamed from: r */
    private void m67518r(Renderer renderer) {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    /* JADX INFO: renamed from: r0 */
    private static boolean m67519r0(PendingMessageInfo pendingMessageInfo, Timeline timeline, Timeline timeline2, int i3, boolean z2, Timeline.Window window, Timeline.Period period) {
        Object obj = pendingMessageInfo.f73522f;
        if (obj == null) {
            Pair pairM67525u0 = m67525u0(timeline, new SeekPosition(pendingMessageInfo.f73519b.m68022h(), pendingMessageInfo.f73519b.m68018d(), pendingMessageInfo.f73519b.m68020f() == Long.MIN_VALUE ? C16907C.TIME_UNSET : Util.m73960B0(pendingMessageInfo.f73519b.m68020f())), false, i3, z2, window, period);
            if (pairM67525u0 == null) {
                return false;
            }
            pendingMessageInfo.m67556b(timeline.mo67156f(pairM67525u0.first), ((Long) pairM67525u0.second).longValue(), pairM67525u0.first);
            if (pendingMessageInfo.f73519b.m68020f() == Long.MIN_VALUE) {
                m67517q0(timeline, pendingMessageInfo, window, period);
            }
            return true;
        }
        int iMo67156f = timeline.mo67156f(obj);
        if (iMo67156f == -1) {
            return false;
        }
        if (pendingMessageInfo.f73519b.m68020f() == Long.MIN_VALUE) {
            m67517q0(timeline, pendingMessageInfo, window, period);
            return true;
        }
        pendingMessageInfo.f73520c = iMo67156f;
        timeline2.mo67160l(pendingMessageInfo.f73522f, period);
        if (period.f74237h && timeline2.m68260r(period.f74234d, window).f74274q == timeline2.mo67156f(pendingMessageInfo.f73522f)) {
            Pair pairM68258n = timeline.m68258n(window, period, timeline.mo67160l(pendingMessageInfo.f73522f, period).f74234d, pendingMessageInfo.f73521d + period.m68280r());
            pendingMessageInfo.m67556b(timeline.mo67156f(pairM68258n.first), ((Long) pairM68258n.second).longValue(), pairM68258n.first);
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private ImmutableList m67520s(ExoTrackSelection[] exoTrackSelectionArr) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        boolean z2 = false;
        for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
            if (exoTrackSelection != null) {
                Metadata metadata = exoTrackSelection.getFormat(0).f73595l;
                if (metadata == null) {
                    builder.mo80186a(new Metadata(new Metadata.Entry[0]));
                } else {
                    builder.mo80186a(metadata);
                    z2 = true;
                }
            }
        }
        return z2 ? builder.m80218m() : ImmutableList.m80208z();
    }

    /* JADX INFO: renamed from: s0 */
    private void m67521s0(Timeline timeline, Timeline timeline2) {
        if (timeline.m68261u() && timeline2.m68261u()) {
            return;
        }
        for (int size = this.f73501r.size() - 1; size >= 0; size--) {
            if (!m67519r0((PendingMessageInfo) this.f73501r.get(size), timeline, timeline2, this.f73474F, this.f73475G, this.f73496m, this.f73497n)) {
                ((PendingMessageInfo) this.f73501r.get(size)).f73519b.m68025k(false);
                this.f73501r.remove(size);
            }
        }
        Collections.sort(this.f73501r);
    }

    /* JADX INFO: renamed from: t */
    private long m67522t() {
        PlaybackInfo playbackInfo = this.f73508y;
        return m67526v(playbackInfo.f73992a, playbackInfo.f73993b.f77055a, playbackInfo.f74009r);
    }

    /* JADX INFO: renamed from: t0 */
    private static PositionUpdateForPlaylistChange m67523t0(Timeline timeline, PlaybackInfo playbackInfo, SeekPosition seekPosition, MediaPeriodQueue mediaPeriodQueue, int i3, boolean z2, Timeline.Window window, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        int iMo67155e;
        int iMo67155e2;
        boolean z6;
        long j3;
        int i6;
        boolean z7;
        int iMo67155e3;
        boolean z8;
        boolean z9;
        if (timeline.m68261u()) {
            return new PositionUpdateForPlaylistChange(PlaybackInfo.m67986k(), 0L, C16907C.TIME_UNSET, false, true, false);
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f73993b;
        Object obj = mediaPeriodId2.f77055a;
        boolean zM67462P = m67462P(playbackInfo, period);
        long jLongValue = (playbackInfo.f73993b.m70807c() || zM67462P) ? playbackInfo.f73994c : playbackInfo.f74009r;
        if (seekPosition != null) {
            i4 = -1;
            Pair pairM67525u0 = m67525u0(timeline, seekPosition, true, i3, z2, window, period);
            if (pairM67525u0 == null) {
                iMo67155e3 = timeline.mo67155e(z2);
                jLongValue = jLongValue;
                z7 = false;
                z8 = false;
                z9 = true;
            } else {
                if (seekPosition.f73538c == C16907C.TIME_UNSET) {
                    iMo67155e3 = timeline.mo67160l(pairM67525u0.first, period).f74234d;
                    jLongValue = jLongValue;
                    z7 = false;
                } else {
                    obj = pairM67525u0.first;
                    jLongValue = ((Long) pairM67525u0.second).longValue();
                    z7 = true;
                    iMo67155e3 = -1;
                }
                z8 = playbackInfo.f73996e == 4;
                z9 = false;
            }
            z5 = z7;
            z3 = z8;
            z4 = z9;
            i5 = iMo67155e3;
            mediaPeriodId = mediaPeriodId2;
        } else {
            mediaPeriodId = mediaPeriodId2;
            i4 = -1;
            if (playbackInfo.f73992a.m68261u()) {
                iMo67155e = timeline.mo67155e(z2);
            } else if (timeline.mo67156f(obj) == -1) {
                Object objM67527v0 = m67527v0(window, period, i3, z2, obj, playbackInfo.f73992a, timeline);
                if (objM67527v0 == null) {
                    iMo67155e2 = timeline.mo67155e(z2);
                    z6 = true;
                } else {
                    iMo67155e2 = timeline.mo67160l(objM67527v0, period).f74234d;
                    z6 = false;
                }
                i5 = iMo67155e2;
                z4 = z6;
                jLongValue = jLongValue;
                mediaPeriodId = mediaPeriodId;
                z3 = false;
                z5 = false;
            } else if (jLongValue == C16907C.TIME_UNSET) {
                iMo67155e = timeline.mo67160l(obj, period).f74234d;
            } else if (zM67462P) {
                mediaPeriodId = mediaPeriodId;
                playbackInfo.f73992a.mo67160l(mediaPeriodId.f77055a, period);
                if (playbackInfo.f73992a.m68260r(period.f74234d, window).f74274q == playbackInfo.f73992a.mo67156f(mediaPeriodId.f77055a)) {
                    Pair pairM68258n = timeline.m68258n(window, period, timeline.mo67160l(obj, period).f74234d, jLongValue + period.m68280r());
                    obj = pairM68258n.first;
                    jLongValue = ((Long) pairM68258n.second).longValue();
                } else {
                    jLongValue = jLongValue;
                }
                i5 = -1;
                z3 = false;
                z4 = false;
                z5 = true;
            } else {
                i5 = -1;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            i5 = iMo67155e;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if (i5 != i4) {
            Pair pairM68258n2 = timeline.m68258n(window, period, i5, C16907C.TIME_UNSET);
            obj = pairM68258n2.first;
            jLongValue = ((Long) pairM68258n2.second).longValue();
            j3 = -9223372036854775807L;
        } else {
            j3 = jLongValue;
        }
        MediaSource.MediaPeriodId mediaPeriodIdM67873F = mediaPeriodQueue.m67873F(timeline, obj, jLongValue);
        int i7 = mediaPeriodIdM67873F.f77059e;
        boolean z10 = mediaPeriodId.f77055a.equals(obj) && !mediaPeriodId.m70807c() && !mediaPeriodIdM67873F.m70807c() && (i7 == i4 || ((i6 = mediaPeriodId.f77059e) != i4 && i7 >= i6));
        MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodId;
        boolean zM67456L = m67456L(zM67462P, mediaPeriodId, jLongValue, mediaPeriodIdM67873F, timeline.mo67160l(obj, period), j3);
        if (z10 || zM67456L) {
            mediaPeriodIdM67873F = mediaPeriodId3;
        }
        if (mediaPeriodIdM67873F.m70807c()) {
            if (mediaPeriodIdM67873F.equals(mediaPeriodId3)) {
                jLongValue = playbackInfo.f74009r;
            } else {
                timeline.mo67160l(mediaPeriodIdM67873F.f77055a, period);
                jLongValue = mediaPeriodIdM67873F.f77057c == period.m68277o(mediaPeriodIdM67873F.f77056b) ? period.m68272j() : 0L;
            }
        }
        return new PositionUpdateForPlaylistChange(mediaPeriodIdM67873F, jLongValue, j3, z3, z4, z5);
    }

    /* JADX INFO: renamed from: u */
    private static Format[] m67524u(ExoTrackSelection exoTrackSelection) {
        int length = exoTrackSelection != null ? exoTrackSelection.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i3 = 0; i3 < length; i3++) {
            formatArr[i3] = exoTrackSelection.getFormat(i3);
        }
        return formatArr;
    }

    /* JADX INFO: renamed from: u0 */
    private static Pair m67525u0(Timeline timeline, SeekPosition seekPosition, boolean z2, int i3, boolean z3, Timeline.Window window, Timeline.Period period) {
        Object objM67527v0;
        Timeline timeline2 = seekPosition.f73536a;
        if (timeline.m68261u()) {
            return null;
        }
        Timeline timeline3 = timeline2.m68261u() ? timeline : timeline2;
        try {
            Pair pairM68258n = timeline3.m68258n(window, period, seekPosition.f73537b, seekPosition.f73538c);
            if (timeline.equals(timeline3)) {
                return pairM68258n;
            }
            if (timeline.mo67156f(pairM68258n.first) != -1) {
                return (timeline3.mo67160l(pairM68258n.first, period).f74237h && timeline3.m68260r(period.f74234d, window).f74274q == timeline3.mo67156f(pairM68258n.first)) ? timeline.m68258n(window, period, timeline.mo67160l(pairM68258n.first, period).f74234d, seekPosition.f73538c) : pairM68258n;
            }
            if (z2 && (objM67527v0 = m67527v0(window, period, i3, z3, pairM68258n.first, timeline3, timeline)) != null) {
                return timeline.m68258n(window, period, timeline.mo67160l(objM67527v0, period).f74234d, C16907C.TIME_UNSET);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: renamed from: v */
    private long m67526v(Timeline timeline, Object obj, long j3) {
        timeline.m68260r(timeline.mo67160l(obj, this.f73497n).f74234d, this.f73496m);
        Timeline.Window window = this.f73496m;
        if (window.f74265h != C16907C.TIME_UNSET && window.m68294h()) {
            Timeline.Window window2 = this.f73496m;
            if (window2.f74268k) {
                return Util.m73960B0(window2.m68289c() - this.f73496m.f74265h) - (j3 + this.f73497n.m68280r());
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: v0 */
    static Object m67527v0(Timeline.Window window, Timeline.Period period, int i3, boolean z2, Object obj, Timeline timeline, Timeline timeline2) {
        int iMo67156f = timeline.mo67156f(obj);
        int iMo68032m = timeline.mo68032m();
        int iM68256h = iMo67156f;
        int iMo67156f2 = -1;
        for (int i4 = 0; i4 < iMo68032m && iMo67156f2 == -1; i4++) {
            iM68256h = timeline.m68256h(iM68256h, period, window, i3, z2);
            if (iM68256h == -1) {
                break;
            }
            iMo67156f2 = timeline2.mo67156f(timeline.mo67162q(iM68256h));
        }
        if (iMo67156f2 == -1) {
            return null;
        }
        return timeline2.mo67162q(iMo67156f2);
    }

    /* JADX INFO: renamed from: w */
    private long m67528w() {
        MediaPeriodHolder mediaPeriodHolderM67885s = this.f73504u.m67885s();
        if (mediaPeriodHolderM67885s == null) {
            return 0L;
        }
        long jM67835l = mediaPeriodHolderM67885s.m67835l();
        if (!mediaPeriodHolderM67885s.f73905d) {
            return jM67835l;
        }
        int i3 = 0;
        while (true) {
            Renderer[] rendererArr = this.f73486b;
            if (i3 >= rendererArr.length) {
                return jM67835l;
            }
            if (m67459N(rendererArr[i3]) && this.f73486b[i3].getStream() == mediaPeriodHolderM67885s.f73904c[i3]) {
                long jMo67206c = this.f73486b[i3].mo67206c();
                if (jMo67206c == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM67835l = Math.max(jMo67206c, jM67835l);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m67529w0(long j3, long j4) {
        this.f73493j.sendEmptyMessageAtTime(2, j3 + j4);
    }

    /* JADX INFO: renamed from: x */
    private Pair m67530x(Timeline timeline) {
        if (timeline.m68261u()) {
            return Pair.create(PlaybackInfo.m67986k(), 0L);
        }
        Pair pairM68258n = timeline.m68258n(this.f73496m, this.f73497n, timeline.mo67155e(this.f73475G), C16907C.TIME_UNSET);
        MediaSource.MediaPeriodId mediaPeriodIdM67873F = this.f73504u.m67873F(timeline, pairM68258n.first, 0L);
        long jLongValue = ((Long) pairM68258n.second).longValue();
        if (mediaPeriodIdM67873F.m70807c()) {
            timeline.mo67160l(mediaPeriodIdM67873F.f77055a, this.f73497n);
            jLongValue = mediaPeriodIdM67873F.f77057c == this.f73497n.m68277o(mediaPeriodIdM67873F.f77056b) ? this.f73497n.m68272j() : 0L;
        }
        return Pair.create(mediaPeriodIdM67873F, Long.valueOf(jLongValue));
    }

    /* JADX INFO: renamed from: y0 */
    private void m67531y0(boolean z2) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.f73504u.m67884r().f73907f.f73917a;
        long jM67437B0 = m67437B0(mediaPeriodId, this.f73508y.f74009r, true, false);
        if (jM67437B0 != this.f73508y.f74009r) {
            PlaybackInfo playbackInfo = this.f73508y;
            this.f73508y = m67450I(mediaPeriodId, jM67437B0, playbackInfo.f73994c, playbackInfo.f73995d, z2, 5);
        }
    }

    /* JADX INFO: renamed from: z */
    private long m67532z() {
        return m67434A(this.f73508y.f74007p);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ab A[Catch: all -> 0x00ae, TryCatch #1 {all -> 0x00ae, blocks: (B:22:0x00a1, B:24:0x00ab, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00c4, B:36:0x00ce, B:38:0x00d6, B:42:0x00de, B:44:0x00e8, B:46:0x00f8, B:50:0x0102, B:54:0x0114, B:58:0x011d), top: B:74:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5 A[Catch: all -> 0x00ae, TryCatch #1 {all -> 0x00ae, blocks: (B:22:0x00a1, B:24:0x00ab, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00c4, B:36:0x00ce, B:38:0x00d6, B:42:0x00de, B:44:0x00e8, B:46:0x00f8, B:50:0x0102, B:54:0x0114, B:58:0x011d), top: B:74:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb A[Catch: all -> 0x00ae, TryCatch #1 {all -> 0x00ae, blocks: (B:22:0x00a1, B:24:0x00ab, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00c4, B:36:0x00ce, B:38:0x00d6, B:42:0x00de, B:44:0x00e8, B:46:0x00f8, B:50:0x0102, B:54:0x0114, B:58:0x011d), top: B:74:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4 A[Catch: all -> 0x00ae, TryCatch #1 {all -> 0x00ae, blocks: (B:22:0x00a1, B:24:0x00ab, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00c4, B:36:0x00ce, B:38:0x00d6, B:42:0x00de, B:44:0x00e8, B:46:0x00f8, B:50:0x0102, B:54:0x0114, B:58:0x011d), top: B:74:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce A[Catch: all -> 0x00ae, TryCatch #1 {all -> 0x00ae, blocks: (B:22:0x00a1, B:24:0x00ab, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00c4, B:36:0x00ce, B:38:0x00d6, B:42:0x00de, B:44:0x00e8, B:46:0x00f8, B:50:0x0102, B:54:0x0114, B:58:0x011d), top: B:74:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0126  */
    /* JADX INFO: renamed from: z0 */
    private void m67533z0(SeekPosition seekPosition) throws Throwable {
        long jLongValue;
        long j3;
        boolean z2;
        MediaSource.MediaPeriodId mediaPeriodId;
        long jM68272j;
        long j4;
        long j5;
        long jMo70674b;
        boolean z3;
        long jM67435A0;
        long j6;
        MediaPeriodHolder mediaPeriodHolderM67884r;
        PlaybackInfo playbackInfo;
        int i3;
        this.f73509z.m67558b(1);
        Pair pairM67525u0 = m67525u0(this.f73508y.f73992a, seekPosition, true, this.f73474F, this.f73475G, this.f73496m, this.f73497n);
        try {
            if (pairM67525u0 != null) {
                Object obj = pairM67525u0.first;
                jLongValue = ((Long) pairM67525u0.second).longValue();
                long j7 = seekPosition.f73538c == C16907C.TIME_UNSET ? -9223372036854775807L : jLongValue;
                MediaSource.MediaPeriodId mediaPeriodIdM67873F = this.f73504u.m67873F(this.f73508y.f73992a, obj, jLongValue);
                if (mediaPeriodIdM67873F.m70807c()) {
                    this.f73508y.f73992a.mo67160l(mediaPeriodIdM67873F.f77055a, this.f73497n);
                    jM68272j = this.f73497n.m68277o(mediaPeriodIdM67873F.f77056b) == mediaPeriodIdM67873F.f77057c ? this.f73497n.m68272j() : 0L;
                    j4 = j7;
                    z2 = true;
                    mediaPeriodId = mediaPeriodIdM67873F;
                } else {
                    j3 = j7;
                    z2 = seekPosition.f73538c == C16907C.TIME_UNSET;
                    mediaPeriodId = mediaPeriodIdM67873F;
                }
                if (this.f73508y.f73992a.m68261u()) {
                    if (pairM67525u0 == null) {
                        if (this.f73508y.f73996e != 1) {
                            m67475W0(4);
                        }
                        m67511n0(false, true, false, true);
                    } else {
                        if (mediaPeriodId.equals(this.f73508y.f73993b)) {
                            mediaPeriodHolderM67884r = this.f73504u.m67884r();
                            if (mediaPeriodHolderM67884r == null && mediaPeriodHolderM67884r.f73905d && jM68272j != 0) {
                                jMo70674b = mediaPeriodHolderM67884r.f73902a.mo70674b(jM68272j, this.f73507x);
                            } else {
                                jMo70674b = jM68272j;
                            }
                            if (Util.m74032h1(jMo70674b) == Util.m74032h1(this.f73508y.f74009r) && ((i3 = (playbackInfo = this.f73508y).f73996e) == 2 || i3 == 3)) {
                                long j8 = playbackInfo.f74009r;
                                this.f73508y = m67450I(mediaPeriodId, j8, j4, j8, z2, 2);
                                return;
                            }
                        } else {
                            jMo70674b = jM68272j;
                        }
                        if (this.f73508y.f73996e == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        jM67435A0 = m67435A0(mediaPeriodId, jMo70674b, z3);
                        z2 |= jM68272j != jM67435A0;
                        try {
                            PlaybackInfo playbackInfo2 = this.f73508y;
                            Timeline timeline = playbackInfo2.f73992a;
                            m67504k1(timeline, mediaPeriodId, timeline, playbackInfo2.f73993b, j4, true);
                            j6 = jM67435A0;
                        } catch (Throwable th) {
                            th = th;
                            j5 = jM67435A0;
                            this.f73508y = m67450I(mediaPeriodId, j5, j4, j5, z2, 2);
                            throw th;
                        }
                    }
                    this.f73508y = m67450I(mediaPeriodId, j6, j4, j6, z2, 2);
                    return;
                }
                this.f73480L = seekPosition;
                j6 = jM68272j;
                this.f73508y = m67450I(mediaPeriodId, j6, j4, j6, z2, 2);
                return;
            }
            Pair pairM67530x = m67530x(this.f73508y.f73992a);
            mediaPeriodId = (MediaSource.MediaPeriodId) pairM67530x.first;
            jLongValue = ((Long) pairM67530x.second).longValue();
            z2 = !this.f73508y.f73992a.m68261u();
            j3 = -9223372036854775807L;
            if (this.f73508y.f73992a.m68261u()) {
                if (pairM67525u0 == null) {
                    if (this.f73508y.f73996e != 1) {
                        m67475W0(4);
                    }
                    m67511n0(false, true, false, true);
                } else {
                    if (mediaPeriodId.equals(this.f73508y.f73993b)) {
                        mediaPeriodHolderM67884r = this.f73504u.m67884r();
                        if (mediaPeriodHolderM67884r == null) {
                            jMo70674b = jM68272j;
                        } else {
                            jMo70674b = jM68272j;
                        }
                        if (Util.m74032h1(jMo70674b) == Util.m74032h1(this.f73508y.f74009r)) {
                            long j9 = playbackInfo.f74009r;
                            this.f73508y = m67450I(mediaPeriodId, j9, j4, j9, z2, 2);
                            return;
                        }
                    } else {
                        jMo70674b = jM68272j;
                    }
                    if (this.f73508y.f73996e == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jM67435A0 = m67435A0(mediaPeriodId, jMo70674b, z3);
                    z2 |= jM68272j != jM67435A0;
                    PlaybackInfo playbackInfo3 = this.f73508y;
                    Timeline timeline2 = playbackInfo3.f73992a;
                    m67504k1(timeline2, mediaPeriodId, timeline2, playbackInfo3.f73993b, j4, true);
                    j6 = jM67435A0;
                }
                this.f73508y = m67450I(mediaPeriodId, j6, j4, j6, z2, 2);
                return;
            }
            this.f73480L = seekPosition;
            j6 = jM68272j;
            this.f73508y = m67450I(mediaPeriodId, j6, j4, j6, z2, 2);
            return;
        } catch (Throwable th2) {
            th = th2;
            j5 = jM68272j;
        }
        jM68272j = jLongValue;
        j4 = j3;
    }

    /* JADX INFO: renamed from: M0 */
    public void m67534M0(boolean z2, int i3) {
        this.f73493j.obtainMessage(1, z2 ? 1 : 0, i3).mo73722a();
    }

    /* JADX INFO: renamed from: O0 */
    public void m67535O0(PlaybackParameters playbackParameters) {
        this.f73493j.obtainMessage(4, playbackParameters).mo73722a();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m67536Q0(int i3) {
        this.f73493j.obtainMessage(11, i3, 0).mo73722a();
    }

    /* JADX INFO: renamed from: T0 */
    public void m67537T0(boolean z2) {
        this.f73493j.obtainMessage(12, z2 ? 1 : 0, 0).mo73722a();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    /* JADX INFO: renamed from: a */
    public void mo67538a(Renderer renderer) {
        this.f73493j.sendEmptyMessage(26);
    }

    @Override // com.google.android.exoplayer2.MediaSourceList.MediaSourceListInfoRefreshListener
    /* JADX INFO: renamed from: b */
    public void mo67539b() {
        this.f73493j.sendEmptyMessage(22);
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Sender
    /* JADX INFO: renamed from: d */
    public synchronized void mo67540d(PlayerMessage playerMessage) {
        if (!this.f73469A && this.f73495l.getThread().isAlive()) {
            this.f73493j.obtainMessage(14, playerMessage).mo73722a();
            return;
        }
        Log.m73742i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        playerMessage.m68025k(false);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void mo67543e(MediaPeriod mediaPeriod) {
        this.f73493j.obtainMessage(9, mediaPeriod).mo73722a();
    }

    /* JADX INFO: renamed from: d1 */
    public void m67542d1() {
        this.f73493j.obtainMessage(6).mo73722a();
    }

    /* JADX INFO: renamed from: e0 */
    public void m67544e0() {
        this.f73493j.obtainMessage(0).mo73722a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo67545g(MediaPeriod mediaPeriod) {
        this.f73493j.obtainMessage(8, mediaPeriod).mo73722a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        MediaPeriodHolder mediaPeriodHolderM67885s;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 0:
                    m67490f0();
                    break;
                case 1:
                    m67460N0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m67510n();
                    break;
                case 3:
                    m67533z0((SeekPosition) message.obj);
                    break;
                case 4:
                    m67463P0((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m67468S0((SeekParameters) message.obj);
                    break;
                case 6:
                    m67488e1(false, true);
                    break;
                case 7:
                    m67492g0();
                    return true;
                case 8:
                    m67444F((MediaPeriod) message.obj);
                    break;
                case 9:
                    m67436B((MediaPeriod) message.obj);
                    break;
                case 10:
                    m67506l0();
                    break;
                case 11:
                    m67466R0(message.arg1);
                    break;
                case 12:
                    m67471U0(message.arg1 != 0);
                    break;
                case 13:
                    m67449H0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m67439C0((PlayerMessage) message.obj);
                    break;
                case 15:
                    m67443E0((PlayerMessage) message.obj);
                    break;
                case 16:
                    m67448H((PlaybackParameters) message.obj, false);
                    break;
                case 17:
                    m67453J0((MediaSourceListUpdateMessage) message.obj);
                    break;
                case 18:
                    m67500j((MediaSourceListUpdateMessage) message.obj, message.arg1);
                    break;
                case 19:
                    m67480Z((MoveMediaItemsMessage) message.obj);
                    break;
                case 20:
                    m67498i0(message.arg1, message.arg2, (ShuffleOrder) message.obj);
                    break;
                case 21:
                    m67473V0((ShuffleOrder) message.obj);
                    break;
                case 22:
                    m67478Y();
                    break;
                case 23:
                    m67457L0(message.arg1 != 0);
                    break;
                case 24:
                    m67455K0(message.arg1 == 1);
                    break;
                case 25:
                    m67502k();
                    break;
                case 26:
                    m67509m0();
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e3) {
            e = e3;
            if (e.f73402k == 1 && (mediaPeriodHolderM67885s = this.f73504u.m67885s()) != null) {
                e = e.m67270g(mediaPeriodHolderM67885s.f73907f.f73917a);
            }
            if (e.f73408q && this.f73484P == null) {
                Log.m73743j("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f73484P = e;
                HandlerWrapper handlerWrapper = this.f73493j;
                handlerWrapper.mo73721c(handlerWrapper.obtainMessage(25, e));
            } else {
                ExoPlaybackException exoPlaybackException = this.f73484P;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f73484P;
                }
                Log.m73737d("ExoPlayerImplInternal", "Playback error", e);
                if (e.f73402k == 1 && this.f73504u.m67884r() != this.f73504u.m67885s()) {
                    while (this.f73504u.m67884r() != this.f73504u.m67885s()) {
                        this.f73504u.m67878b();
                    }
                    MediaPeriodInfo mediaPeriodInfo = ((MediaPeriodHolder) Assertions.m73586e(this.f73504u.m67884r())).f73907f;
                    MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f73917a;
                    long j3 = mediaPeriodInfo.f73918b;
                    this.f73508y = m67450I(mediaPeriodId, j3, mediaPeriodInfo.f73919c, j3, true, 0);
                }
                m67488e1(true, false);
                this.f73508y = this.f73508y.m67992f(e);
            }
        } catch (ParserException e4) {
            int i4 = e4.f73979c;
            if (i4 == 1) {
                i3 = e4.f73978b ? 3001 : 3003;
            } else if (i4 == 4) {
                i3 = e4.f73978b ? 3002 : 3004;
            }
            m67438C(e4, i3);
        } catch (DrmSession.DrmSessionException e5) {
            m67438C(e5, e5.f75159b);
        } catch (BehindLiveWindowException e6) {
            m67438C(e6, 1002);
        } catch (DataSourceException e7) {
            m67438C(e7, e7.f80028b);
        } catch (IOException e8) {
            m67438C(e8, 2000);
        } catch (RuntimeException e9) {
            ExoPlaybackException exoPlaybackExceptionM67268m = ExoPlaybackException.m67268m(e9, ((e9 instanceof IllegalStateException) || (e9 instanceof IllegalArgumentException)) ? 1004 : 1000);
            Log.m73737d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM67268m);
            m67488e1(true, false);
            this.f73508y = this.f73508y.m67992f(exoPlaybackExceptionM67268m);
        }
        m67467S();
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    public void m67546j0(int i3, int i4, ShuffleOrder shuffleOrder) {
        this.f73493j.obtainMessage(20, i3, i4, shuffleOrder).mo73722a();
    }

    @Override // com.google.android.exoplayer2.DefaultMediaClock.PlaybackParametersListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.f73493j.obtainMessage(16, playbackParameters).mo73722a();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        this.f73493j.sendEmptyMessage(10);
    }

    /* JADX INFO: renamed from: x0 */
    public void m67547x0(Timeline timeline, int i3, long j3) {
        this.f73493j.obtainMessage(3, new SeekPosition(timeline, i3, j3)).mo73722a();
    }

    /* JADX INFO: renamed from: y */
    public Looper m67548y() {
        return this.f73495l;
    }
}
