package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.metadata.MetadataRenderer;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.text.TextRenderer;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, TrackSelector.InvalidationListener, MediaSourceList.MediaSourceListInfoRefreshListener, DefaultMediaClock.PlaybackParametersListener, PlayerMessage.Sender {

    /* JADX INFO: renamed from: A */
    private PlaybackInfoUpdate f40594A;

    /* JADX INFO: renamed from: B */
    private boolean f40595B;

    /* JADX INFO: renamed from: C */
    private boolean f40596C;

    /* JADX INFO: renamed from: D */
    private boolean f40597D;

    /* JADX INFO: renamed from: E */
    private boolean f40598E;

    /* JADX INFO: renamed from: G */
    private boolean f40600G;

    /* JADX INFO: renamed from: H */
    private int f40601H;

    /* JADX INFO: renamed from: I */
    private boolean f40602I;

    /* JADX INFO: renamed from: J */
    private boolean f40603J;

    /* JADX INFO: renamed from: K */
    private boolean f40604K;

    /* JADX INFO: renamed from: L */
    private boolean f40605L;

    /* JADX INFO: renamed from: M */
    private int f40606M;

    /* JADX INFO: renamed from: N */
    private SeekPosition f40607N;

    /* JADX INFO: renamed from: O */
    private long f40608O;

    /* JADX INFO: renamed from: P */
    private int f40609P;

    /* JADX INFO: renamed from: Q */
    private boolean f40610Q;

    /* JADX INFO: renamed from: R */
    private ExoPlaybackException f40611R;

    /* JADX INFO: renamed from: S */
    private long f40612S;

    /* JADX INFO: renamed from: b */
    private final Renderer[] f40614b;

    /* JADX INFO: renamed from: c */
    private final Set f40615c;

    /* JADX INFO: renamed from: d */
    private final RendererCapabilities[] f40616d;

    /* JADX INFO: renamed from: f */
    private final TrackSelector f40617f;

    /* JADX INFO: renamed from: g */
    private final TrackSelectorResult f40618g;

    /* JADX INFO: renamed from: h */
    private final LoadControl f40619h;

    /* JADX INFO: renamed from: i */
    private final BandwidthMeter f40620i;

    /* JADX INFO: renamed from: j */
    private final HandlerWrapper f40621j;

    /* JADX INFO: renamed from: k */
    private final HandlerThread f40622k;

    /* JADX INFO: renamed from: l */
    private final Looper f40623l;

    /* JADX INFO: renamed from: m */
    private final Timeline.Window f40624m;

    /* JADX INFO: renamed from: n */
    private final Timeline.Period f40625n;

    /* JADX INFO: renamed from: o */
    private final long f40626o;

    /* JADX INFO: renamed from: p */
    private final boolean f40627p;

    /* JADX INFO: renamed from: q */
    private final DefaultMediaClock f40628q;

    /* JADX INFO: renamed from: r */
    private final ArrayList f40629r;

    /* JADX INFO: renamed from: s */
    private final Clock f40630s;

    /* JADX INFO: renamed from: t */
    private final PlaybackInfoUpdateListener f40631t;

    /* JADX INFO: renamed from: u */
    private final MediaPeriodQueue f40632u;

    /* JADX INFO: renamed from: v */
    private final MediaSourceList f40633v;

    /* JADX INFO: renamed from: w */
    private final LivePlaybackSpeedControl f40634w;

    /* JADX INFO: renamed from: x */
    private final long f40635x;

    /* JADX INFO: renamed from: y */
    private SeekParameters f40636y;

    /* JADX INFO: renamed from: z */
    private PlaybackInfo f40637z;

    /* JADX INFO: renamed from: T */
    private long f40613T = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: F */
    private long f40599F = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class MediaSourceListUpdateMessage {

        /* JADX INFO: renamed from: a */
        private final List f40639a;

        /* JADX INFO: renamed from: b */
        private final ShuffleOrder f40640b;

        /* JADX INFO: renamed from: c */
        private final int f40641c;

        /* JADX INFO: renamed from: d */
        private final long f40642d;

        private MediaSourceListUpdateMessage(List list, ShuffleOrder shuffleOrder, int i3, long j3) {
            this.f40639a = list;
            this.f40640b = shuffleOrder;
            this.f40641c = i3;
            this.f40642d = j3;
        }
    }

    private static class MoveMediaItemsMessage {

        /* JADX INFO: renamed from: a */
        public final int f40643a;

        /* JADX INFO: renamed from: b */
        public final int f40644b;

        /* JADX INFO: renamed from: c */
        public final int f40645c;

        /* JADX INFO: renamed from: d */
        public final ShuffleOrder f40646d;
    }

    private static final class PendingMessageInfo implements Comparable<PendingMessageInfo> {

        /* JADX INFO: renamed from: b */
        public final PlayerMessage f40647b;

        /* JADX INFO: renamed from: c */
        public int f40648c;

        /* JADX INFO: renamed from: d */
        public long f40649d;

        /* JADX INFO: renamed from: f */
        public Object f40650f;

        public PendingMessageInfo(PlayerMessage playerMessage) {
            this.f40647b = playerMessage;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(PendingMessageInfo pendingMessageInfo) {
            Object obj = this.f40650f;
            if ((obj == null) != (pendingMessageInfo.f40650f == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i3 = this.f40648c - pendingMessageInfo.f40648c;
            return i3 != 0 ? i3 : Util.m33014n(this.f40649d, pendingMessageInfo.f40649d);
        }

        /* JADX INFO: renamed from: b */
        public void m33823b(int i3, long j3, Object obj) {
            this.f40648c = i3;
            this.f40649d = j3;
            this.f40650f = obj;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class PlaybackInfoUpdate {

        /* JADX INFO: renamed from: a */
        private boolean f40651a;

        /* JADX INFO: renamed from: b */
        public PlaybackInfo f40652b;

        /* JADX INFO: renamed from: c */
        public int f40653c;

        /* JADX INFO: renamed from: d */
        public boolean f40654d;

        /* JADX INFO: renamed from: e */
        public int f40655e;

        /* JADX INFO: renamed from: f */
        public boolean f40656f;

        /* JADX INFO: renamed from: g */
        public int f40657g;

        public PlaybackInfoUpdate(PlaybackInfo playbackInfo) {
            this.f40652b = playbackInfo;
        }

        /* JADX INFO: renamed from: b */
        public void m33825b(int i3) {
            this.f40651a |= i3 > 0;
            this.f40653c += i3;
        }

        /* JADX INFO: renamed from: c */
        public void m33826c(int i3) {
            this.f40651a = true;
            this.f40656f = true;
            this.f40657g = i3;
        }

        /* JADX INFO: renamed from: d */
        public void m33827d(PlaybackInfo playbackInfo) {
            this.f40651a |= this.f40652b != playbackInfo;
            this.f40652b = playbackInfo;
        }

        /* JADX INFO: renamed from: e */
        public void m33828e(int i3) {
            if (this.f40654d && this.f40655e != 5) {
                Assertions.m32640a(i3 == 5);
                return;
            }
            this.f40651a = true;
            this.f40654d = true;
            this.f40655e = i3;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface PlaybackInfoUpdateListener {
        /* JADX INFO: renamed from: a */
        void mo33829a(PlaybackInfoUpdate playbackInfoUpdate);
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class PositionUpdateForPlaylistChange {

        /* JADX INFO: renamed from: a */
        public final MediaSource.MediaPeriodId f40658a;

        /* JADX INFO: renamed from: b */
        public final long f40659b;

        /* JADX INFO: renamed from: c */
        public final long f40660c;

        /* JADX INFO: renamed from: d */
        public final boolean f40661d;

        /* JADX INFO: renamed from: e */
        public final boolean f40662e;

        /* JADX INFO: renamed from: f */
        public final boolean f40663f;

        public PositionUpdateForPlaylistChange(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, boolean z2, boolean z3, boolean z4) {
            this.f40658a = mediaPeriodId;
            this.f40659b = j3;
            this.f40660c = j4;
            this.f40661d = z2;
            this.f40662e = z3;
            this.f40663f = z4;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class SeekPosition {

        /* JADX INFO: renamed from: a */
        public final Timeline f40664a;

        /* JADX INFO: renamed from: b */
        public final int f40665b;

        /* JADX INFO: renamed from: c */
        public final long f40666c;

        public SeekPosition(Timeline timeline, int i3, long j3) {
            this.f40664a = timeline;
            this.f40665b = i3;
            this.f40666c = j3;
        }
    }

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, BandwidthMeter bandwidthMeter, int i3, boolean z2, AnalyticsCollector analyticsCollector, SeekParameters seekParameters, LivePlaybackSpeedControl livePlaybackSpeedControl, long j3, boolean z3, Looper looper, Clock clock, PlaybackInfoUpdateListener playbackInfoUpdateListener, PlayerId playerId, Looper looper2) {
        this.f40631t = playbackInfoUpdateListener;
        this.f40614b = rendererArr;
        this.f40617f = trackSelector;
        this.f40618g = trackSelectorResult;
        this.f40619h = loadControl;
        this.f40620i = bandwidthMeter;
        this.f40601H = i3;
        this.f40602I = z2;
        this.f40636y = seekParameters;
        this.f40634w = livePlaybackSpeedControl;
        this.f40635x = j3;
        this.f40612S = j3;
        this.f40596C = z3;
        this.f40630s = clock;
        this.f40626o = loadControl.getBackBufferDurationUs();
        this.f40627p = loadControl.retainBackBufferFromKeyframe();
        PlaybackInfo playbackInfoM33995k = PlaybackInfo.m33995k(trackSelectorResult);
        this.f40637z = playbackInfoM33995k;
        this.f40594A = new PlaybackInfoUpdate(playbackInfoM33995k);
        this.f40616d = new RendererCapabilities[rendererArr.length];
        RendererCapabilities.Listener listenerMo36506c = trackSelector.mo36506c();
        for (int i4 = 0; i4 < rendererArr.length; i4++) {
            rendererArr[i4].mo33448i(i4, playerId, clock);
            this.f40616d[i4] = rendererArr[i4].getCapabilities();
            if (listenerMo36506c != null) {
                this.f40616d[i4].mo33451l(listenerMo36506c);
            }
        }
        this.f40628q = new DefaultMediaClock(this, clock);
        this.f40629r = new ArrayList();
        this.f40615c = Sets.m80992j();
        this.f40624m = new Timeline.Window();
        this.f40625n = new Timeline.Period();
        trackSelector.m36644d(this, bandwidthMeter);
        this.f40610Q = true;
        HandlerWrapper handlerWrapperCreateHandler = clock.createHandler(looper, null);
        this.f40632u = new MediaPeriodQueue(analyticsCollector, handlerWrapperCreateHandler);
        this.f40633v = new MediaSourceList(this, analyticsCollector, handlerWrapperCreateHandler, playerId);
        if (looper2 != null) {
            this.f40622k = null;
            this.f40623l = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f40622k = handlerThread;
            handlerThread.start();
            this.f40623l = handlerThread.getLooper();
        }
        this.f40621j = clock.createHandler(this.f40623l, this);
    }

    /* JADX INFO: renamed from: A */
    private Pair m33694A(Timeline timeline) {
        if (timeline.m32362u()) {
            return Pair.create(PlaybackInfo.m33996l(), 0L);
        }
        Pair pairM32359n = timeline.m32359n(this.f40624m, this.f40625n, timeline.mo32280e(this.f40602I), C16907C.TIME_UNSET);
        MediaSource.MediaPeriodId mediaPeriodIdM33893F = this.f40632u.m33893F(timeline, pairM32359n.first, 0L);
        long jLongValue = ((Long) pairM32359n.second).longValue();
        if (mediaPeriodIdM33893F.m36008c()) {
            timeline.mo32285l(mediaPeriodIdM33893F.f42654a, this.f40625n);
            jLongValue = mediaPeriodIdM33893F.f42656c == this.f40625n.m32378o(mediaPeriodIdM33893F.f42655b) ? this.f40625n.m32373j() : 0L;
        }
        return Pair.create(mediaPeriodIdM33893F, Long.valueOf(jLongValue));
    }

    /* JADX INFO: renamed from: A0 */
    private static Pair m33695A0(Timeline timeline, SeekPosition seekPosition, boolean z2, int i3, boolean z3, Timeline.Window window, Timeline.Period period) {
        Object objM33696B0;
        Timeline timeline2 = seekPosition.f40664a;
        if (timeline.m32362u()) {
            return null;
        }
        Timeline timeline3 = timeline2.m32362u() ? timeline : timeline2;
        try {
            Pair pairM32359n = timeline3.m32359n(window, period, seekPosition.f40665b, seekPosition.f40666c);
            if (timeline.equals(timeline3)) {
                return pairM32359n;
            }
            if (timeline.mo32281f(pairM32359n.first) != -1) {
                return (timeline3.mo32285l(pairM32359n.first, period).f39480h && timeline3.m32361r(period.f39477d, window).f39517q == timeline3.mo32281f(pairM32359n.first)) ? timeline.m32359n(window, period, timeline.mo32285l(pairM32359n.first, period).f39477d, seekPosition.f40666c) : pairM32359n;
            }
            if (z2 && (objM33696B0 = m33696B0(window, period, i3, z3, pairM32359n.first, timeline3, timeline)) != null) {
                return timeline.m32359n(window, period, timeline.mo32285l(objM33696B0, period).f39477d, C16907C.TIME_UNSET);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: renamed from: B0 */
    static Object m33696B0(Timeline.Window window, Timeline.Period period, int i3, boolean z2, Object obj, Timeline timeline, Timeline timeline2) {
        int iMo32281f = timeline.mo32281f(obj);
        int iMo32286m = timeline.mo32286m();
        int iM32357h = iMo32281f;
        int iMo32281f2 = -1;
        for (int i4 = 0; i4 < iMo32286m && iMo32281f2 == -1; i4++) {
            iM32357h = timeline.m32357h(iM32357h, period, window, i3, z2);
            if (iM32357h == -1) {
                break;
            }
            iMo32281f2 = timeline2.mo32281f(timeline.mo32288q(iM32357h));
        }
        if (iMo32281f2 == -1) {
            return null;
        }
        return timeline2.mo32288q(iMo32281f2);
    }

    /* JADX INFO: renamed from: C */
    private long m33697C() {
        return m33699D(this.f40637z.f40769p);
    }

    /* JADX INFO: renamed from: C0 */
    private void m33698C0(long j3, long j4) {
        this.f40621j.sendEmptyMessageAtTime(2, j3 + j4);
    }

    /* JADX INFO: renamed from: D */
    private long m33699D(long j3) {
        MediaPeriodHolder mediaPeriodHolderM33902l = this.f40632u.m33902l();
        if (mediaPeriodHolderM33902l == null) {
            return 0L;
        }
        return Math.max(0L, j3 - mediaPeriodHolderM33902l.m33866y(this.f40608O));
    }

    /* JADX INFO: renamed from: E */
    private void m33700E(MediaPeriod mediaPeriod) {
        if (this.f40632u.m33907y(mediaPeriod)) {
            this.f40632u.m33891C(this.f40608O);
            m33732V();
        }
    }

    /* JADX INFO: renamed from: E0 */
    private void m33701E0(boolean z2) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.f40632u.m33904r().f40681f.f40691a;
        long jM33707H0 = m33707H0(mediaPeriodId, this.f40637z.f40771r, true, false);
        if (jM33707H0 != this.f40637z.f40771r) {
            PlaybackInfo playbackInfo = this.f40637z;
            this.f40637z = m33714L(mediaPeriodId, jM33707H0, playbackInfo.f40756c, playbackInfo.f40757d, z2, 5);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m33702F(IOException iOException, int i3) {
        ExoPlaybackException exoPlaybackExceptionM33503j = ExoPlaybackException.m33503j(iOException, i3);
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        if (mediaPeriodHolderM33904r != null) {
            exoPlaybackExceptionM33503j = exoPlaybackExceptionM33503j.m33507g(mediaPeriodHolderM33904r.f40681f.f40691a);
        }
        Log.m32762d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM33503j);
        m33760i1(false, false);
        this.f40637z = this.f40637z.m34002f(exoPlaybackExceptionM33503j);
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
    /* JADX INFO: renamed from: F0 */
    private void m33703F0(SeekPosition seekPosition) throws Throwable {
        long jLongValue;
        long j3;
        boolean z2;
        MediaSource.MediaPeriodId mediaPeriodId;
        long jM32373j;
        long j4;
        long j5;
        long jMo35131d;
        boolean z3;
        long jM33705G0;
        long j6;
        MediaPeriodHolder mediaPeriodHolderM33904r;
        PlaybackInfo playbackInfo;
        int i3;
        this.f40594A.m33825b(1);
        Pair pairM33695A0 = m33695A0(this.f40637z.f40754a, seekPosition, true, this.f40601H, this.f40602I, this.f40624m, this.f40625n);
        try {
            if (pairM33695A0 != null) {
                Object obj = pairM33695A0.first;
                jLongValue = ((Long) pairM33695A0.second).longValue();
                long j7 = seekPosition.f40666c == C16907C.TIME_UNSET ? -9223372036854775807L : jLongValue;
                MediaSource.MediaPeriodId mediaPeriodIdM33893F = this.f40632u.m33893F(this.f40637z.f40754a, obj, jLongValue);
                if (mediaPeriodIdM33893F.m36008c()) {
                    this.f40637z.f40754a.mo32285l(mediaPeriodIdM33893F.f42654a, this.f40625n);
                    jM32373j = this.f40625n.m32378o(mediaPeriodIdM33893F.f42655b) == mediaPeriodIdM33893F.f42656c ? this.f40625n.m32373j() : 0L;
                    j4 = j7;
                    z2 = true;
                    mediaPeriodId = mediaPeriodIdM33893F;
                } else {
                    j3 = j7;
                    z2 = seekPosition.f40666c == C16907C.TIME_UNSET;
                    mediaPeriodId = mediaPeriodIdM33893F;
                }
                if (this.f40637z.f40754a.m32362u()) {
                    if (pairM33695A0 == null) {
                        if (this.f40637z.f40758e != 1) {
                            m33743a1(4);
                        }
                        m33789t0(false, true, false, true);
                    } else {
                        if (mediaPeriodId.equals(this.f40637z.f40755b)) {
                            mediaPeriodHolderM33904r = this.f40632u.m33904r();
                            if (mediaPeriodHolderM33904r == null && mediaPeriodHolderM33904r.f40679d && jM32373j != 0) {
                                jMo35131d = mediaPeriodHolderM33904r.f40676a.mo35131d(jM32373j, this.f40636y);
                            } else {
                                jMo35131d = jM32373j;
                            }
                            if (Util.m33016n1(jMo35131d) == Util.m33016n1(this.f40637z.f40771r) && ((i3 = (playbackInfo = this.f40637z).f40758e) == 2 || i3 == 3)) {
                                long j8 = playbackInfo.f40771r;
                                this.f40637z = m33714L(mediaPeriodId, j8, j4, j8, z2, 2);
                                return;
                            }
                        } else {
                            jMo35131d = jM32373j;
                        }
                        if (this.f40637z.f40758e == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        jM33705G0 = m33705G0(mediaPeriodId, jMo35131d, z3);
                        z2 |= jM32373j != jM33705G0;
                        try {
                            PlaybackInfo playbackInfo2 = this.f40637z;
                            Timeline timeline = playbackInfo2.f40754a;
                            m33778p1(timeline, mediaPeriodId, timeline, playbackInfo2.f40755b, j4, true);
                            j6 = jM33705G0;
                        } catch (Throwable th) {
                            th = th;
                            j5 = jM33705G0;
                            this.f40637z = m33714L(mediaPeriodId, j5, j4, j5, z2, 2);
                            throw th;
                        }
                    }
                    this.f40637z = m33714L(mediaPeriodId, j6, j4, j6, z2, 2);
                    return;
                }
                this.f40607N = seekPosition;
                j6 = jM32373j;
                this.f40637z = m33714L(mediaPeriodId, j6, j4, j6, z2, 2);
                return;
            }
            Pair pairM33694A = m33694A(this.f40637z.f40754a);
            mediaPeriodId = (MediaSource.MediaPeriodId) pairM33694A.first;
            jLongValue = ((Long) pairM33694A.second).longValue();
            z2 = !this.f40637z.f40754a.m32362u();
            j3 = -9223372036854775807L;
            if (this.f40637z.f40754a.m32362u()) {
                if (pairM33695A0 == null) {
                    if (this.f40637z.f40758e != 1) {
                        m33743a1(4);
                    }
                    m33789t0(false, true, false, true);
                } else {
                    if (mediaPeriodId.equals(this.f40637z.f40755b)) {
                        mediaPeriodHolderM33904r = this.f40632u.m33904r();
                        if (mediaPeriodHolderM33904r == null) {
                            jMo35131d = jM32373j;
                        } else {
                            jMo35131d = jM32373j;
                        }
                        if (Util.m33016n1(jMo35131d) == Util.m33016n1(this.f40637z.f40771r)) {
                            long j9 = playbackInfo.f40771r;
                            this.f40637z = m33714L(mediaPeriodId, j9, j4, j9, z2, 2);
                            return;
                        }
                    } else {
                        jMo35131d = jM32373j;
                    }
                    if (this.f40637z.f40758e == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jM33705G0 = m33705G0(mediaPeriodId, jMo35131d, z3);
                    z2 |= jM32373j != jM33705G0;
                    PlaybackInfo playbackInfo3 = this.f40637z;
                    Timeline timeline2 = playbackInfo3.f40754a;
                    m33778p1(timeline2, mediaPeriodId, timeline2, playbackInfo3.f40755b, j4, true);
                    j6 = jM33705G0;
                }
                this.f40637z = m33714L(mediaPeriodId, j6, j4, j6, z2, 2);
                return;
            }
            this.f40607N = seekPosition;
            j6 = jM32373j;
            this.f40637z = m33714L(mediaPeriodId, j6, j4, j6, z2, 2);
            return;
        } catch (Throwable th2) {
            th = th2;
            j5 = jM32373j;
        }
        jM32373j = jLongValue;
        j4 = j3;
    }

    /* JADX INFO: renamed from: G */
    private void m33704G(boolean z2) {
        MediaPeriodHolder mediaPeriodHolderM33902l = this.f40632u.m33902l();
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolderM33902l == null ? this.f40637z.f40755b : mediaPeriodHolderM33902l.f40681f.f40691a;
        boolean zEquals = this.f40637z.f40764k.equals(mediaPeriodId);
        if (!zEquals) {
            this.f40637z = this.f40637z.m33999c(mediaPeriodId);
        }
        PlaybackInfo playbackInfo = this.f40637z;
        playbackInfo.f40769p = mediaPeriodHolderM33902l == null ? playbackInfo.f40771r : mediaPeriodHolderM33902l.m33852i();
        this.f40637z.f40770q = m33697C();
        if ((!zEquals || z2) && mediaPeriodHolderM33902l != null && mediaPeriodHolderM33902l.f40679d) {
            m33767l1(mediaPeriodHolderM33902l.f40681f.f40691a, mediaPeriodHolderM33902l.m33857n(), mediaPeriodHolderM33902l.m33858o());
        }
    }

    /* JADX INFO: renamed from: G0 */
    private long m33705G0(MediaSource.MediaPeriodId mediaPeriodId, long j3, boolean z2) {
        return m33707H0(mediaPeriodId, j3, this.f40632u.m33904r() != this.f40632u.m33905s(), z2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x0161  */
    /* JADX WARN: Code duplicated, block: B:85:0x017e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0188 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x019d  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ab  */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x008b: MOVE (r5 I:??[long, double]) = (r25 I:??[long, double]), block:B:30:0x008a */
    /* JADX INFO: renamed from: H */
    private void m33706H(Timeline timeline, boolean z2) throws Throwable {
        long j3;
        Object obj;
        boolean z3;
        int i3;
        long j4;
        long j5;
        long jM33705G0;
        PositionUpdateForPlaylistChange positionUpdateForPlaylistChangeM33800z0 = m33800z0(timeline, this.f40637z, this.f40607N, this.f40632u, this.f40601H, this.f40602I, this.f40624m, this.f40625n);
        MediaSource.MediaPeriodId mediaPeriodId = positionUpdateForPlaylistChangeM33800z0.f40658a;
        long j6 = positionUpdateForPlaylistChangeM33800z0.f40660c;
        boolean z4 = positionUpdateForPlaylistChangeM33800z0.f40661d;
        long j7 = positionUpdateForPlaylistChangeM33800z0.f40659b;
        int i4 = 1;
        boolean z5 = (this.f40637z.f40755b.equals(mediaPeriodId) && j7 == this.f40637z.f40771r) ? false : true;
        long j8 = C16907C.TIME_UNSET;
        try {
            if (positionUpdateForPlaylistChangeM33800z0.f40662e) {
                if (this.f40637z.f40758e != 1) {
                    m33743a1(4);
                }
                m33789t0(false, false, false, true);
            }
            for (Renderer renderer : this.f40614b) {
                renderer.mo33450k(timeline);
            }
            try {
                if (z5) {
                    j5 = j7;
                    i4 = -1;
                    if (timeline.m32362u()) {
                        jM33705G0 = j5;
                    } else {
                        try {
                            for (MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r(); mediaPeriodHolderM33904r != null; mediaPeriodHolderM33904r = mediaPeriodHolderM33904r.m33853j()) {
                                if (mediaPeriodHolderM33904r.f40681f.f40691a.equals(mediaPeriodId)) {
                                    mediaPeriodHolderM33904r.f40681f = this.f40632u.m33906t(timeline, mediaPeriodHolderM33904r.f40681f);
                                    mediaPeriodHolderM33904r.m33848A();
                                }
                            }
                            j7 = j5;
                            try {
                                jM33705G0 = m33705G0(mediaPeriodId, j7, z4);
                            } catch (Throwable th) {
                                th = th;
                                PlaybackInfo playbackInfo = this.f40637z;
                                Timeline timeline2 = playbackInfo.f40754a;
                                MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f40755b;
                                if (positionUpdateForPlaylistChangeM33800z0.f40663f) {
                                    j8 = j7;
                                }
                                j3 = j7;
                                m33778p1(timeline, mediaPeriodId, timeline2, mediaPeriodId2, j8, false);
                                if (z5 || j6 != this.f40637z.f40756c) {
                                    PlaybackInfo playbackInfo2 = this.f40637z;
                                    obj = playbackInfo2.f40755b.f42654a;
                                    Timeline timeline3 = playbackInfo2.f40754a;
                                    if (z5 || !z2 || timeline3.m32362u() || timeline3.mo32285l(obj, this.f40625n).f39480h) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    long j9 = this.f40637z.f40757d;
                                    if (timeline.mo32281f(obj) == i4) {
                                        i3 = 4;
                                    } else {
                                        i3 = 3;
                                    }
                                    this.f40637z = m33714L(mediaPeriodId, j3, j6, j9, z3, i3);
                                }
                                m33790u0();
                                m33798y0(timeline, this.f40637z.f40754a);
                                this.f40637z = this.f40637z.m34006j(timeline);
                                if (!timeline.m32362u()) {
                                    this.f40607N = 0;
                                }
                                m33704G(false);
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
                        if (!this.f40632u.m33895J(timeline, this.f40608O, m33799z())) {
                            m33701E0(false);
                        }
                        jM33705G0 = j5;
                    } catch (Throwable th3) {
                        th = th3;
                        i4 = -1;
                        PlaybackInfo playbackInfo3 = this.f40637z;
                        Timeline timeline4 = playbackInfo3.f40754a;
                        MediaSource.MediaPeriodId mediaPeriodId3 = playbackInfo3.f40755b;
                        if (positionUpdateForPlaylistChangeM33800z0.f40663f) {
                            j8 = j7;
                        }
                        j3 = j7;
                        m33778p1(timeline, mediaPeriodId, timeline4, mediaPeriodId3, j8, false);
                        if (z5) {
                            PlaybackInfo playbackInfo4 = this.f40637z;
                            obj = playbackInfo4.f40755b.f42654a;
                            Timeline timeline5 = playbackInfo4.f40754a;
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            long j10 = this.f40637z.f40757d;
                            if (timeline.mo32281f(obj) == i4) {
                                i3 = 4;
                            } else {
                                i3 = 3;
                            }
                            this.f40637z = m33714L(mediaPeriodId, j3, j6, j10, z3, i3);
                        } else {
                            PlaybackInfo playbackInfo5 = this.f40637z;
                            obj = playbackInfo5.f40755b.f42654a;
                            Timeline timeline6 = playbackInfo5.f40754a;
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            long j11 = this.f40637z.f40757d;
                            if (timeline.mo32281f(obj) == i4) {
                                i3 = 4;
                            } else {
                                i3 = 3;
                            }
                            this.f40637z = m33714L(mediaPeriodId, j3, j6, j11, z3, i3);
                        }
                        m33790u0();
                        m33798y0(timeline, this.f40637z.f40754a);
                        this.f40637z = this.f40637z.m34006j(timeline);
                        if (!timeline.m32362u()) {
                            this.f40607N = 0;
                        }
                        m33704G(false);
                        throw th;
                    }
                }
                PlaybackInfo playbackInfo6 = this.f40637z;
                m33778p1(timeline, mediaPeriodId, playbackInfo6.f40754a, playbackInfo6.f40755b, positionUpdateForPlaylistChangeM33800z0.f40663f ? jM33705G0 : -9223372036854775807L, false);
                if (z5 || j6 != this.f40637z.f40756c) {
                    PlaybackInfo playbackInfo7 = this.f40637z;
                    Object obj2 = playbackInfo7.f40755b.f42654a;
                    Timeline timeline7 = playbackInfo7.f40754a;
                    this.f40637z = m33714L(mediaPeriodId, jM33705G0, j6, this.f40637z.f40757d, z5 && z2 && !timeline7.m32362u() && !timeline7.mo32285l(obj2, this.f40625n).f39480h, timeline.mo32281f(obj2) == i4 ? 4 : 3);
                }
                m33790u0();
                m33798y0(timeline, this.f40637z.f40754a);
                this.f40637z = this.f40637z.m34006j(timeline);
                if (!timeline.m32362u()) {
                    this.f40607N = null;
                }
                m33704G(false);
            } catch (Throwable th4) {
                th = th4;
                j7 = j4;
            }
        } catch (Throwable th5) {
            th = th5;
            i4 = -1;
        }
    }

    /* JADX INFO: renamed from: H0 */
    private long m33707H0(MediaSource.MediaPeriodId mediaPeriodId, long j3, boolean z2, boolean z3) throws ExoPlaybackException {
        m33762j1();
        m33781q1(false, true);
        if (z3 || this.f40637z.f40758e == 3) {
            m33743a1(2);
        }
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        MediaPeriodHolder mediaPeriodHolderM33853j = mediaPeriodHolderM33904r;
        while (mediaPeriodHolderM33853j != null && !mediaPeriodId.equals(mediaPeriodHolderM33853j.f40681f.f40691a)) {
            mediaPeriodHolderM33853j = mediaPeriodHolderM33853j.m33853j();
        }
        if (z2 || mediaPeriodHolderM33904r != mediaPeriodHolderM33853j || (mediaPeriodHolderM33853j != null && mediaPeriodHolderM33853j.m33867z(j3) < 0)) {
            for (Renderer renderer : this.f40614b) {
                m33774o(renderer);
            }
            if (mediaPeriodHolderM33853j != null) {
                while (this.f40632u.m33904r() != mediaPeriodHolderM33853j) {
                    this.f40632u.m33898b();
                }
                this.f40632u.m33892D(mediaPeriodHolderM33853j);
                mediaPeriodHolderM33853j.m33865x(1000000000000L);
                m33782r();
            }
        }
        if (mediaPeriodHolderM33853j != null) {
            this.f40632u.m33892D(mediaPeriodHolderM33853j);
            if (!mediaPeriodHolderM33853j.f40679d) {
                mediaPeriodHolderM33853j.f40681f = mediaPeriodHolderM33853j.f40681f.m33869b(j3);
            } else if (mediaPeriodHolderM33853j.f40680e) {
                j3 = mediaPeriodHolderM33853j.f40676a.seekToUs(j3);
                mediaPeriodHolderM33853j.f40676a.discardBuffer(j3 - this.f40626o, this.f40627p);
            }
            m33792v0(j3);
            m33732V();
        } else {
            this.f40632u.m33900f();
            m33792v0(j3);
        }
        m33704G(false);
        this.f40621j.sendEmptyMessage(2);
        return j3;
    }

    /* JADX INFO: renamed from: I */
    private void m33708I(MediaPeriod mediaPeriod) throws ExoPlaybackException {
        if (this.f40632u.m33907y(mediaPeriod)) {
            MediaPeriodHolder mediaPeriodHolderM33902l = this.f40632u.m33902l();
            mediaPeriodHolderM33902l.m33859p(this.f40628q.getPlaybackParameters().f39299b, this.f40637z.f40754a);
            m33767l1(mediaPeriodHolderM33902l.f40681f.f40691a, mediaPeriodHolderM33902l.m33857n(), mediaPeriodHolderM33902l.m33858o());
            if (mediaPeriodHolderM33902l == this.f40632u.m33904r()) {
                m33792v0(mediaPeriodHolderM33902l.f40681f.f40692b);
                m33782r();
                PlaybackInfo playbackInfo = this.f40637z;
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f40755b;
                long j3 = mediaPeriodHolderM33902l.f40681f.f40692b;
                this.f40637z = m33714L(mediaPeriodId, j3, playbackInfo.f40756c, j3, false, 5);
            }
            m33732V();
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m33709I0(PlayerMessage playerMessage) {
        if (playerMessage.m34015f() == C16907C.TIME_UNSET) {
            m33711J0(playerMessage);
            return;
        }
        if (this.f40637z.f40754a.m32362u()) {
            this.f40629r.add(new PendingMessageInfo(playerMessage));
            return;
        }
        PendingMessageInfo pendingMessageInfo = new PendingMessageInfo(playerMessage);
        Timeline timeline = this.f40637z.f40754a;
        if (!m33796x0(pendingMessageInfo, timeline, timeline, this.f40601H, this.f40602I, this.f40624m, this.f40625n)) {
            playerMessage.m34020k(false);
        } else {
            this.f40629r.add(pendingMessageInfo);
            Collections.sort(this.f40629r);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m33710J(PlaybackParameters playbackParameters, float f3, boolean z2, boolean z3) {
        if (z2) {
            if (z3) {
                this.f40594A.m33825b(1);
            }
            this.f40637z = this.f40637z.m34003g(playbackParameters);
        }
        m33784r1(playbackParameters.f39299b);
        for (Renderer renderer : this.f40614b) {
            if (renderer != null) {
                renderer.mo33445e(f3, playbackParameters.f39299b);
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    private void m33711J0(PlayerMessage playerMessage) {
        if (playerMessage.m34012c() != this.f40623l) {
            this.f40621j.obtainMessage(15, playerMessage).mo32741a();
            return;
        }
        m33771n(playerMessage);
        int i3 = this.f40637z.f40758e;
        if (i3 == 3 || i3 == 2) {
            this.f40621j.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m33712K(PlaybackParameters playbackParameters, boolean z2) {
        m33710J(playbackParameters, playbackParameters.f39299b, true, z2);
    }

    /* JADX INFO: renamed from: K0 */
    private void m33713K0(final PlayerMessage playerMessage) {
        Looper looperM34012c = playerMessage.m34012c();
        if (looperM34012c.getThread().isAlive()) {
            this.f40630s.createHandler(looperM34012c, null).post(new Runnable() { // from class: androidx.media3.exoplayer.a1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40837b.m33730U(playerMessage);
                }
            });
        } else {
            Log.m32767i("TAG", "Trying to send message on a dead thread.");
            playerMessage.m34020k(false);
        }
    }

    /* JADX INFO: renamed from: L */
    private PlaybackInfo m33714L(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, long j5, boolean z2, int i3) {
        List listM80208z;
        TrackGroupArray trackGroupArray;
        TrackSelectorResult trackSelectorResult;
        this.f40610Q = (!this.f40610Q && j3 == this.f40637z.f40771r && mediaPeriodId.equals(this.f40637z.f40755b)) ? false : true;
        m33790u0();
        PlaybackInfo playbackInfo = this.f40637z;
        TrackGroupArray trackGroupArray2 = playbackInfo.f40761h;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.f40762i;
        List list = playbackInfo.f40763j;
        if (this.f40633v.m33936t()) {
            MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
            TrackGroupArray trackGroupArrayM33857n = mediaPeriodHolderM33904r == null ? TrackGroupArray.f42894f : mediaPeriodHolderM33904r.m33857n();
            TrackSelectorResult trackSelectorResultM33858o = mediaPeriodHolderM33904r == null ? this.f40618g : mediaPeriodHolderM33904r.m33858o();
            ImmutableList immutableListM33791v = m33791v(trackSelectorResultM33858o.f43346c);
            if (mediaPeriodHolderM33904r != null) {
                MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderM33904r.f40681f;
                if (mediaPeriodInfo.f40693c != j4) {
                    mediaPeriodHolderM33904r.f40681f = mediaPeriodInfo.m33868a(j4);
                }
            }
            m33740Z();
            trackGroupArray = trackGroupArrayM33857n;
            trackSelectorResult = trackSelectorResultM33858o;
            listM80208z = immutableListM33791v;
        } else if (mediaPeriodId.equals(this.f40637z.f40755b)) {
            listM80208z = list;
            trackGroupArray = trackGroupArray2;
            trackSelectorResult = trackSelectorResult2;
        } else {
            trackGroupArray = TrackGroupArray.f42894f;
            trackSelectorResult = this.f40618g;
            listM80208z = ImmutableList.m80208z();
        }
        if (z2) {
            this.f40594A.m33828e(i3);
        }
        return this.f40637z.m34000d(mediaPeriodId, j3, j4, j5, m33697C(), trackGroupArray, trackSelectorResult, listM80208z);
    }

    /* JADX INFO: renamed from: L0 */
    private void m33715L0(long j3) {
        for (Renderer renderer : this.f40614b) {
            if (renderer.getStream() != null) {
                m33717M0(renderer, j3);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    private boolean m33716M(Renderer renderer, MediaPeriodHolder mediaPeriodHolder) {
        MediaPeriodHolder mediaPeriodHolderM33853j = mediaPeriodHolder.m33853j();
        return mediaPeriodHolder.f40681f.f40696f && mediaPeriodHolderM33853j.f40679d && ((renderer instanceof TextRenderer) || (renderer instanceof MetadataRenderer) || renderer.mo33443c() >= mediaPeriodHolderM33853j.m33856m());
    }

    /* JADX INFO: renamed from: M0 */
    private void m33717M0(Renderer renderer, long j3) {
        renderer.setCurrentStreamFinal();
        if (renderer instanceof TextRenderer) {
            ((TextRenderer) renderer).m36447a0(j3);
        }
    }

    /* JADX INFO: renamed from: N */
    private boolean m33718N() {
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        if (!mediaPeriodHolderM33905s.f40679d) {
            return false;
        }
        int i3 = 0;
        while (true) {
            Renderer[] rendererArr = this.f40614b;
            if (i3 >= rendererArr.length) {
                return true;
            }
            Renderer renderer = rendererArr[i3];
            SampleStream sampleStream = mediaPeriodHolderM33905s.f40678c[i3];
            if (renderer.getStream() != sampleStream || (sampleStream != null && !renderer.hasReadStreamToEnd() && !m33716M(renderer, mediaPeriodHolderM33905s))) {
                return false;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: N0 */
    private void m33719N0(boolean z2, AtomicBoolean atomicBoolean) {
        if (this.f40603J != z2) {
            this.f40603J = z2;
            if (!z2) {
                for (Renderer renderer : this.f40614b) {
                    if (!m33724Q(renderer) && this.f40615c.remove(renderer)) {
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

    /* JADX INFO: renamed from: O */
    private static boolean m33720O(boolean z2, MediaSource.MediaPeriodId mediaPeriodId, long j3, MediaSource.MediaPeriodId mediaPeriodId2, Timeline.Period period, long j4) {
        if (z2 || j3 != j4 || !mediaPeriodId.f42654a.equals(mediaPeriodId2.f42654a)) {
            return false;
        }
        if (mediaPeriodId.m36008c() && period.m32385v(mediaPeriodId.f42655b)) {
            return (period.m32374k(mediaPeriodId.f42655b, mediaPeriodId.f42656c) == 4 || period.m32374k(mediaPeriodId.f42655b, mediaPeriodId.f42656c) == 2) ? false : true;
        }
        return mediaPeriodId2.m36008c() && period.m32385v(mediaPeriodId2.f42655b);
    }

    /* JADX INFO: renamed from: O0 */
    private void m33721O0(PlaybackParameters playbackParameters) {
        this.f40621j.removeMessages(16);
        this.f40628q.mo33486b(playbackParameters);
    }

    /* JADX INFO: renamed from: P */
    private boolean m33722P() {
        MediaPeriodHolder mediaPeriodHolderM33902l = this.f40632u.m33902l();
        return (mediaPeriodHolderM33902l == null || mediaPeriodHolderM33902l.m33854k() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: P0 */
    private void m33723P0(MediaSourceListUpdateMessage mediaSourceListUpdateMessage) throws Throwable {
        this.f40594A.m33825b(1);
        if (mediaSourceListUpdateMessage.f40641c != -1) {
            this.f40607N = new SeekPosition(new PlaylistTimeline(mediaSourceListUpdateMessage.f40639a, mediaSourceListUpdateMessage.f40640b), mediaSourceListUpdateMessage.f40641c, mediaSourceListUpdateMessage.f40642d);
        }
        m33706H(this.f40633v.m33928D(mediaSourceListUpdateMessage.f40639a, mediaSourceListUpdateMessage.f40640b), false);
    }

    /* JADX INFO: renamed from: Q */
    private static boolean m33724Q(Renderer renderer) {
        return renderer.getState() != 0;
    }

    /* JADX INFO: renamed from: R */
    private boolean m33725R() {
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        long j3 = mediaPeriodHolderM33904r.f40681f.f40695e;
        return mediaPeriodHolderM33904r.f40679d && (j3 == C16907C.TIME_UNSET || this.f40637z.f40771r < j3 || !m33749d1());
    }

    /* JADX INFO: renamed from: R0 */
    private void m33726R0(boolean z2) {
        if (z2 == this.f40605L) {
            return;
        }
        this.f40605L = z2;
        if (z2 || !this.f40637z.f40768o) {
            return;
        }
        this.f40621j.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: S */
    private static boolean m33727S(PlaybackInfo playbackInfo, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f40755b;
        Timeline timeline = playbackInfo.f40754a;
        return timeline.m32362u() || timeline.mo32285l(mediaPeriodId.f42654a, period).f39480h;
    }

    /* JADX INFO: renamed from: S0 */
    private void m33728S0(boolean z2) throws ExoPlaybackException {
        this.f40596C = z2;
        m33790u0();
        if (!this.f40597D || this.f40632u.m33905s() == this.f40632u.m33904r()) {
            return;
        }
        m33701E0(true);
        m33704G(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public /* synthetic */ Boolean m33729T() {
        return Boolean.valueOf(this.f40595B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public /* synthetic */ void m33730U(PlayerMessage playerMessage) {
        try {
            m33771n(playerMessage);
        } catch (ExoPlaybackException e3) {
            Log.m32762d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e3);
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: U0 */
    private void m33731U0(boolean z2, int i3, boolean z3, int i4) {
        this.f40594A.m33825b(z3 ? 1 : 0);
        this.f40594A.m33826c(i4);
        this.f40637z = this.f40637z.m34001e(z2, i3);
        m33781q1(false, false);
        m33756g0(z2);
        if (!m33749d1()) {
            m33762j1();
            m33776o1();
            return;
        }
        int i5 = this.f40637z.f40758e;
        if (i5 == 3) {
            m33757g1();
            this.f40621j.sendEmptyMessage(2);
        } else if (i5 == 2) {
            this.f40621j.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m33732V() {
        boolean zM33747c1 = m33747c1();
        this.f40600G = zM33747c1;
        if (zM33747c1) {
            this.f40632u.m33902l().m33851d(this.f40608O, this.f40628q.getPlaybackParameters().f39299b, this.f40599F);
        }
        m33765k1();
    }

    /* JADX INFO: renamed from: V0 */
    private void m33733V0(PlaybackParameters playbackParameters) {
        m33721O0(playbackParameters);
        m33712K(this.f40628q.getPlaybackParameters(), true);
    }

    /* JADX INFO: renamed from: W */
    private void m33734W() {
        this.f40594A.m33827d(this.f40637z);
        if (this.f40594A.f40651a) {
            this.f40631t.mo33829a(this.f40594A);
            this.f40594A = new PlaybackInfoUpdate(this.f40637z);
        }
    }

    /* JADX INFO: renamed from: W0 */
    private void m33735W0(int i3) throws ExoPlaybackException {
        this.f40601H = i3;
        if (!this.f40632u.m33896K(this.f40637z.f40754a, i3)) {
            m33701E0(true);
        }
        m33704G(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* JADX INFO: renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m33736X(long j3, long j4) {
        if (this.f40629r.isEmpty() || this.f40637z.f40755b.m36008c()) {
            return;
        }
        if (this.f40610Q) {
            j3--;
            this.f40610Q = false;
        }
        PlaybackInfo playbackInfo = this.f40637z;
        int iMo32281f = playbackInfo.f40754a.mo32281f(playbackInfo.f40755b.f42654a);
        int iMin = Math.min(this.f40609P, this.f40629r.size());
        PendingMessageInfo pendingMessageInfo = iMin > 0 ? (PendingMessageInfo) this.f40629r.get(iMin - 1) : null;
        while (pendingMessageInfo != null) {
            int i3 = pendingMessageInfo.f40648c;
            if (i3 <= iMo32281f && (i3 != iMo32281f || pendingMessageInfo.f40649d <= j3)) {
                break;
            }
            int i4 = iMin - 1;
            pendingMessageInfo = i4 > 0 ? (PendingMessageInfo) this.f40629r.get(iMin - 2) : null;
            iMin = i4;
        }
        if (iMin < this.f40629r.size()) {
            PendingMessageInfo pendingMessageInfo2 = (PendingMessageInfo) this.f40629r.get(iMin);
            while (pendingMessageInfo2 != null && pendingMessageInfo2.f40650f != null) {
                int i5 = pendingMessageInfo2.f40648c;
                if (i5 >= iMo32281f && (i5 != iMo32281f || pendingMessageInfo2.f40649d > j3)) {
                    break;
                }
                iMin++;
                pendingMessageInfo2 = iMin < this.f40629r.size() ? (PendingMessageInfo) this.f40629r.get(iMin) : null;
            }
            while (pendingMessageInfo2 != null && pendingMessageInfo2.f40650f != null && pendingMessageInfo2.f40648c == iMo32281f) {
                long j5 = pendingMessageInfo2.f40649d;
                if (j5 <= j3 || j5 > j4) {
                    break;
                }
                try {
                    m33711J0(pendingMessageInfo2.f40647b);
                    if (pendingMessageInfo2.f40647b.m34011b() || pendingMessageInfo2.f40647b.m34019j()) {
                        this.f40629r.remove(iMin);
                    } else {
                        iMin++;
                    }
                    pendingMessageInfo2 = iMin < this.f40629r.size() ? (PendingMessageInfo) this.f40629r.get(iMin) : null;
                } catch (Throwable th) {
                    if (pendingMessageInfo2.f40647b.m34011b() || pendingMessageInfo2.f40647b.m34019j()) {
                        this.f40629r.remove(iMin);
                    }
                    throw th;
                }
            }
            this.f40609P = iMin;
        }
    }

    /* JADX INFO: renamed from: X0 */
    private void m33737X0(SeekParameters seekParameters) {
        this.f40636y = seekParameters;
    }

    /* JADX INFO: renamed from: Y */
    private void m33738Y() {
        MediaPeriodInfo mediaPeriodInfoM33903q;
        this.f40632u.m33891C(this.f40608O);
        if (this.f40632u.m33894H() && (mediaPeriodInfoM33903q = this.f40632u.m33903q(this.f40608O, this.f40637z)) != null) {
            MediaPeriodHolder mediaPeriodHolderM33901g = this.f40632u.m33901g(this.f40616d, this.f40617f, this.f40619h.getAllocator(), this.f40633v, mediaPeriodInfoM33903q, this.f40618g);
            mediaPeriodHolderM33901g.f40676a.mo35133f(this, mediaPeriodInfoM33903q.f40692b);
            if (this.f40632u.m33904r() == mediaPeriodHolderM33901g) {
                m33792v0(mediaPeriodInfoM33903q.f40692b);
            }
            m33704G(false);
        }
        if (!this.f40600G) {
            m33732V();
        } else {
            this.f40600G = m33722P();
            m33765k1();
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m33739Y0(boolean z2) throws ExoPlaybackException {
        this.f40602I = z2;
        if (!this.f40632u.m33897L(this.f40637z.f40754a, z2)) {
            m33701E0(true);
        }
        m33704G(false);
    }

    /* JADX INFO: renamed from: Z */
    private void m33740Z() {
        boolean z2;
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        if (mediaPeriodHolderM33904r != null) {
            TrackSelectorResult trackSelectorResultM33858o = mediaPeriodHolderM33904r.m33858o();
            boolean z3 = false;
            int i3 = 0;
            boolean z4 = false;
            while (true) {
                if (i3 >= this.f40614b.length) {
                    z2 = true;
                    break;
                }
                if (trackSelectorResultM33858o.m36649c(i3)) {
                    if (this.f40614b[i3].getTrackType() != 1) {
                        z2 = false;
                        break;
                    } else if (trackSelectorResultM33858o.f43345b[i3].f40803a != 0) {
                        z4 = true;
                    }
                }
                i3++;
            }
            if (z4 && z2) {
                z3 = true;
            }
            m33726R0(z3);
        }
    }

    /* JADX INFO: renamed from: Z0 */
    private void m33741Z0(ShuffleOrder shuffleOrder) throws Throwable {
        this.f40594A.m33825b(1);
        m33706H(this.f40633v.m33929E(shuffleOrder), false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX INFO: renamed from: a0 */
    private void m33742a0() {
        boolean z2;
        boolean z3 = false;
        while (m33745b1()) {
            if (z3) {
                m33734W();
            }
            MediaPeriodHolder mediaPeriodHolder = (MediaPeriodHolder) Assertions.m32644e(this.f40632u.m33898b());
            if (this.f40637z.f40755b.f42654a.equals(mediaPeriodHolder.f40681f.f40691a.f42654a)) {
                MediaSource.MediaPeriodId mediaPeriodId = this.f40637z.f40755b;
                if (mediaPeriodId.f42655b == -1) {
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodHolder.f40681f.f40691a;
                    if (mediaPeriodId2.f42655b != -1 || mediaPeriodId.f42658e == mediaPeriodId2.f42658e) {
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
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f40681f;
            MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodInfo.f40691a;
            long j3 = mediaPeriodInfo.f40692b;
            this.f40637z = m33714L(mediaPeriodId3, j3, mediaPeriodInfo.f40693c, j3, !z2, 0);
            m33790u0();
            m33776o1();
            m33766l();
            z3 = true;
        }
    }

    /* JADX INFO: renamed from: a1 */
    private void m33743a1(int i3) {
        PlaybackInfo playbackInfo = this.f40637z;
        if (playbackInfo.f40758e != i3) {
            if (i3 != 2) {
                this.f40613T = C16907C.TIME_UNSET;
            }
            this.f40637z = playbackInfo.m34004h(i3);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m33744b0() {
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        if (mediaPeriodHolderM33905s == null) {
            return;
        }
        int i3 = 0;
        if (mediaPeriodHolderM33905s.m33853j() != null && !this.f40597D) {
            if (m33718N()) {
                if (mediaPeriodHolderM33905s.m33853j().f40679d || this.f40608O >= mediaPeriodHolderM33905s.m33853j().m33856m()) {
                    TrackSelectorResult trackSelectorResultM33858o = mediaPeriodHolderM33905s.m33858o();
                    MediaPeriodHolder mediaPeriodHolderM33899c = this.f40632u.m33899c();
                    TrackSelectorResult trackSelectorResultM33858o2 = mediaPeriodHolderM33899c.m33858o();
                    Timeline timeline = this.f40637z.f40754a;
                    m33778p1(timeline, mediaPeriodHolderM33899c.f40681f.f40691a, timeline, mediaPeriodHolderM33905s.f40681f.f40691a, C16907C.TIME_UNSET, false);
                    if (mediaPeriodHolderM33899c.f40679d && mediaPeriodHolderM33899c.f40676a.readDiscontinuity() != C16907C.TIME_UNSET) {
                        m33715L0(mediaPeriodHolderM33899c.m33856m());
                        if (mediaPeriodHolderM33899c.m33860q()) {
                            return;
                        }
                        this.f40632u.m33892D(mediaPeriodHolderM33899c);
                        m33704G(false);
                        m33732V();
                        return;
                    }
                    for (int i4 = 0; i4 < this.f40614b.length; i4++) {
                        boolean zM36649c = trackSelectorResultM33858o.m36649c(i4);
                        boolean zM36649c2 = trackSelectorResultM33858o2.m36649c(i4);
                        if (zM36649c && !this.f40614b[i4].isCurrentStreamFinal()) {
                            boolean z2 = this.f40616d[i4].getTrackType() == -2;
                            RendererConfiguration rendererConfiguration = trackSelectorResultM33858o.f43345b[i4];
                            RendererConfiguration rendererConfiguration2 = trackSelectorResultM33858o2.f43345b[i4];
                            if (!zM36649c2 || !rendererConfiguration2.equals(rendererConfiguration) || z2) {
                                m33717M0(this.f40614b[i4], mediaPeriodHolderM33899c.m33856m());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!mediaPeriodHolderM33905s.f40681f.f40699i && !this.f40597D) {
            return;
        }
        while (true) {
            Renderer[] rendererArr = this.f40614b;
            if (i3 >= rendererArr.length) {
                return;
            }
            Renderer renderer = rendererArr[i3];
            SampleStream sampleStream = mediaPeriodHolderM33905s.f40678c[i3];
            if (sampleStream != null && renderer.getStream() == sampleStream && renderer.hasReadStreamToEnd()) {
                long j3 = mediaPeriodHolderM33905s.f40681f.f40695e;
                m33717M0(renderer, (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? -9223372036854775807L : mediaPeriodHolderM33905s.m33855l() + mediaPeriodHolderM33905s.f40681f.f40695e);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b1 */
    private boolean m33745b1() {
        MediaPeriodHolder mediaPeriodHolderM33904r;
        MediaPeriodHolder mediaPeriodHolderM33853j;
        return m33749d1() && !this.f40597D && (mediaPeriodHolderM33904r = this.f40632u.m33904r()) != null && (mediaPeriodHolderM33853j = mediaPeriodHolderM33904r.m33853j()) != null && this.f40608O >= mediaPeriodHolderM33853j.m33856m() && mediaPeriodHolderM33853j.f40682g;
    }

    /* JADX INFO: renamed from: c0 */
    private void m33746c0() throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        if (mediaPeriodHolderM33905s == null || this.f40632u.m33904r() == mediaPeriodHolderM33905s || mediaPeriodHolderM33905s.f40682g || !m33780q0()) {
            return;
        }
        m33782r();
    }

    /* JADX INFO: renamed from: c1 */
    private boolean m33747c1() {
        if (!m33722P()) {
            return false;
        }
        MediaPeriodHolder mediaPeriodHolderM33902l = this.f40632u.m33902l();
        long jM33699D = m33699D(mediaPeriodHolderM33902l.m33854k());
        long jM33866y = mediaPeriodHolderM33902l == this.f40632u.m33904r() ? mediaPeriodHolderM33902l.m33866y(this.f40608O) : mediaPeriodHolderM33902l.m33866y(this.f40608O) - mediaPeriodHolderM33902l.f40681f.f40692b;
        boolean zMo33479a = this.f40619h.mo33479a(jM33866y, jM33699D, this.f40628q.getPlaybackParameters().f39299b);
        if (zMo33479a || jM33699D >= 500000) {
            return zMo33479a;
        }
        if (this.f40626o <= 0 && !this.f40627p) {
            return zMo33479a;
        }
        this.f40632u.m33904r().f40676a.discardBuffer(this.f40637z.f40771r, false);
        return this.f40619h.mo33479a(jM33866y, jM33699D, this.f40628q.getPlaybackParameters().f39299b);
    }

    /* JADX INFO: renamed from: d0 */
    private void m33748d0() throws Throwable {
        m33706H(this.f40633v.m33933i(), true);
    }

    /* JADX INFO: renamed from: d1 */
    private boolean m33749d1() {
        PlaybackInfo playbackInfo = this.f40637z;
        return playbackInfo.f40765l && playbackInfo.f40766m == 0;
    }

    /* JADX INFO: renamed from: e0 */
    private void m33751e0(MoveMediaItemsMessage moveMediaItemsMessage) throws Throwable {
        this.f40594A.m33825b(1);
        m33706H(this.f40633v.m33937w(moveMediaItemsMessage.f40643a, moveMediaItemsMessage.f40644b, moveMediaItemsMessage.f40645c, moveMediaItemsMessage.f40646d), false);
    }

    /* JADX INFO: renamed from: e1 */
    private boolean m33752e1(boolean z2) {
        if (this.f40606M == 0) {
            return m33725R();
        }
        if (!z2) {
            return false;
        }
        if (!this.f40637z.f40760g) {
            return true;
        }
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        long jMo33471b = m33755f1(this.f40637z.f40754a, mediaPeriodHolderM33904r.f40681f.f40691a) ? this.f40634w.mo33471b() : C16907C.TIME_UNSET;
        MediaPeriodHolder mediaPeriodHolderM33902l = this.f40632u.m33902l();
        return (mediaPeriodHolderM33902l.m33860q() && mediaPeriodHolderM33902l.f40681f.f40699i) || (mediaPeriodHolderM33902l.f40681f.f40691a.m36008c() && !mediaPeriodHolderM33902l.f40679d) || this.f40619h.mo33481c(this.f40637z.f40754a, mediaPeriodHolderM33904r.f40681f.f40691a, m33697C(), this.f40628q.getPlaybackParameters().f39299b, this.f40598E, jMo33471b);
    }

    /* JADX INFO: renamed from: f0 */
    private void m33754f0() {
        for (MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r(); mediaPeriodHolderM33904r != null; mediaPeriodHolderM33904r = mediaPeriodHolderM33904r.m33853j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM33904r.m33858o().f43346c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo36047d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    private boolean m33755f1(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (mediaPeriodId.m36008c() || timeline.m32362u()) {
            return false;
        }
        timeline.m32361r(timeline.mo32285l(mediaPeriodId.f42654a, this.f40625n).f39477d, this.f40624m);
        if (!this.f40624m.m32395h()) {
            return false;
        }
        Timeline.Window window = this.f40624m;
        return window.f39511k && window.f39508h != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: g0 */
    private void m33756g0(boolean z2) {
        for (MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r(); mediaPeriodHolderM33904r != null; mediaPeriodHolderM33904r = mediaPeriodHolderM33904r.m33853j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM33904r.m33858o().f43346c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo36049f(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m33757g1() {
        m33781q1(false, false);
        this.f40628q.m33489f();
        for (Renderer renderer : this.f40614b) {
            if (m33724Q(renderer)) {
                renderer.start();
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m33758h0() {
        for (MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r(); mediaPeriodHolderM33904r != null; mediaPeriodHolderM33904r = mediaPeriodHolderM33904r.m33853j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM33904r.m33858o().f43346c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo36048e();
                }
            }
        }
    }

    /* JADX INFO: renamed from: i1 */
    private void m33760i1(boolean z2, boolean z3) {
        m33789t0(z2 || !this.f40603J, false, true, false);
        this.f40594A.m33825b(z3 ? 1 : 0);
        this.f40619h.onStopped();
        m33743a1(1);
    }

    /* JADX INFO: renamed from: j1 */
    private void m33762j1() {
        this.f40628q.m33490g();
        for (Renderer renderer : this.f40614b) {
            if (m33724Q(renderer)) {
                m33788t(renderer);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m33763k(MediaSourceListUpdateMessage mediaSourceListUpdateMessage, int i3) throws Throwable {
        this.f40594A.m33825b(1);
        MediaSourceList mediaSourceList = this.f40633v;
        if (i3 == -1) {
            i3 = mediaSourceList.m33935r();
        }
        m33706H(mediaSourceList.m33931f(i3, mediaSourceListUpdateMessage.f40639a, mediaSourceListUpdateMessage.f40640b), false);
    }

    /* JADX INFO: renamed from: k0 */
    private void m33764k0() {
        this.f40594A.m33825b(1);
        m33789t0(false, false, false, true);
        this.f40619h.onPrepared();
        m33743a1(this.f40637z.f40754a.m32362u() ? 4 : 2);
        this.f40633v.m33938x(this.f40620i.mo35674d());
        this.f40621j.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: k1 */
    private void m33765k1() {
        MediaPeriodHolder mediaPeriodHolderM33902l = this.f40632u.m33902l();
        boolean z2 = this.f40600G || (mediaPeriodHolderM33902l != null && mediaPeriodHolderM33902l.f40676a.isLoading());
        PlaybackInfo playbackInfo = this.f40637z;
        if (z2 != playbackInfo.f40760g) {
            this.f40637z = playbackInfo.m33998b(z2);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m33766l() {
        TrackSelectorResult trackSelectorResultM33858o = this.f40632u.m33904r().m33858o();
        for (int i3 = 0; i3 < this.f40614b.length; i3++) {
            if (trackSelectorResultM33858o.m36649c(i3)) {
                this.f40614b[i3].mo33449j();
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    private void m33767l1(MediaSource.MediaPeriodId mediaPeriodId, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
        this.f40619h.mo33480b(this.f40637z.f40754a, mediaPeriodId, this.f40614b, trackGroupArray, trackSelectorResult.f43346c);
    }

    /* JADX INFO: renamed from: m */
    private void m33768m() throws ExoPlaybackException {
        m33786s0();
    }

    /* JADX INFO: renamed from: m0 */
    private void m33769m0() {
        m33789t0(true, false, true, false);
        m33772n0();
        this.f40619h.onReleased();
        m33743a1(1);
        HandlerThread handlerThread = this.f40622k;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        synchronized (this) {
            this.f40595B = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: m1 */
    private void m33770m1(int i3, int i4, List list) throws Throwable {
        this.f40594A.m33825b(1);
        m33706H(this.f40633v.m33930F(i3, i4, list), false);
    }

    /* JADX INFO: renamed from: n */
    private void m33771n(PlayerMessage playerMessage) {
        if (playerMessage.m34019j()) {
            return;
        }
        try {
            playerMessage.m34016g().handleMessage(playerMessage.m34018i(), playerMessage.m34014e());
        } finally {
            playerMessage.m34020k(true);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m33772n0() {
        for (int i3 = 0; i3 < this.f40614b.length; i3++) {
            this.f40616d[i3].mo33444d();
            this.f40614b[i3].release();
        }
    }

    /* JADX INFO: renamed from: n1 */
    private void m33773n1() throws ExoPlaybackException {
        if (this.f40637z.f40754a.m32362u() || !this.f40633v.m33936t()) {
            return;
        }
        m33738Y();
        m33744b0();
        m33746c0();
        m33742a0();
    }

    /* JADX INFO: renamed from: o */
    private void m33774o(Renderer renderer) {
        if (m33724Q(renderer)) {
            this.f40628q.m33485a(renderer);
            m33788t(renderer);
            renderer.disable();
            this.f40606M--;
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m33775o0(int i3, int i4, ShuffleOrder shuffleOrder) throws Throwable {
        this.f40594A.m33825b(1);
        m33706H(this.f40633v.m33927B(i3, i4, shuffleOrder), false);
    }

    /* JADX INFO: renamed from: o1 */
    private void m33776o1() {
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        if (mediaPeriodHolderM33904r == null) {
            return;
        }
        long discontinuity = mediaPeriodHolderM33904r.f40679d ? mediaPeriodHolderM33904r.f40676a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C16907C.TIME_UNSET) {
            if (!mediaPeriodHolderM33904r.m33860q()) {
                this.f40632u.m33892D(mediaPeriodHolderM33904r);
                m33704G(false);
                m33732V();
            }
            m33792v0(discontinuity);
            if (discontinuity != this.f40637z.f40771r) {
                PlaybackInfo playbackInfo = this.f40637z;
                this.f40637z = m33714L(playbackInfo.f40755b, discontinuity, playbackInfo.f40756c, discontinuity, true, 5);
            }
        } else {
            long jM33491h = this.f40628q.m33491h(mediaPeriodHolderM33904r != this.f40632u.m33905s());
            this.f40608O = jM33491h;
            long jM33866y = mediaPeriodHolderM33904r.m33866y(jM33491h);
            m33736X(this.f40637z.f40771r, jM33866y);
            this.f40637z.m34009o(jM33866y);
        }
        this.f40637z.f40769p = this.f40632u.m33902l().m33852i();
        this.f40637z.f40770q = m33697C();
        PlaybackInfo playbackInfo2 = this.f40637z;
        if (playbackInfo2.f40765l && playbackInfo2.f40758e == 3 && m33755f1(playbackInfo2.f40754a, playbackInfo2.f40755b) && this.f40637z.f40767n.f39299b == 1.0f) {
            float fMo33470a = this.f40634w.mo33470a(m33793w(), m33697C());
            if (this.f40628q.getPlaybackParameters().f39299b != fMo33470a) {
                m33721O0(this.f40637z.f40767n.m32147d(fMo33470a));
                m33710J(this.f40637z.f40767n, this.f40628q.getPlaybackParameters().f39299b, false, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01a5  */
    /* JADX INFO: renamed from: p */
    private void m33777p() throws ExoPlaybackException {
        boolean z2;
        boolean z3;
        int i3;
        long jUptimeMillis = this.f40630s.uptimeMillis();
        this.f40621j.removeMessages(2);
        m33773n1();
        int i4 = this.f40637z.f40758e;
        if (i4 == 1 || i4 == 4) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        if (mediaPeriodHolderM33904r == null) {
            m33698C0(jUptimeMillis, 10L);
            return;
        }
        TraceUtil.m32914a("doSomeWork");
        m33776o1();
        if (mediaPeriodHolderM33904r.f40679d) {
            long jM32936G0 = Util.m32936G0(this.f40630s.elapsedRealtime());
            mediaPeriodHolderM33904r.f40676a.discardBuffer(this.f40637z.f40771r - this.f40626o, this.f40627p);
            int i5 = 0;
            z2 = true;
            z3 = true;
            while (true) {
                Renderer[] rendererArr = this.f40614b;
                if (i5 >= rendererArr.length) {
                    break;
                }
                Renderer renderer = rendererArr[i5];
                if (m33724Q(renderer)) {
                    renderer.render(this.f40608O, jM32936G0);
                    z2 = z2 && renderer.isEnded();
                    boolean z4 = mediaPeriodHolderM33904r.f40678c[i5] != renderer.getStream();
                    boolean z5 = z4 || (!z4 && renderer.hasReadStreamToEnd()) || renderer.isReady() || renderer.isEnded();
                    z3 = z3 && z5;
                    if (!z5) {
                        renderer.maybeThrowStreamError();
                    }
                }
                i5++;
            }
        } else {
            mediaPeriodHolderM33904r.f40676a.maybeThrowPrepareError();
            z2 = true;
            z3 = true;
        }
        long j3 = mediaPeriodHolderM33904r.f40681f.f40695e;
        boolean z6 = z2 && mediaPeriodHolderM33904r.f40679d && (j3 == C16907C.TIME_UNSET || j3 <= this.f40637z.f40771r);
        if (z6 && this.f40597D) {
            this.f40597D = false;
            m33731U0(false, this.f40637z.f40766m, false, 5);
        }
        if (z6 && mediaPeriodHolderM33904r.f40681f.f40699i) {
            m33743a1(4);
            m33762j1();
        } else if (this.f40637z.f40758e == 2 && m33752e1(z3)) {
            m33743a1(3);
            this.f40611R = null;
            if (m33749d1()) {
                m33757g1();
            }
        } else if (this.f40637z.f40758e == 3 && (this.f40606M != 0 ? !z3 : !m33725R())) {
            m33781q1(m33749d1(), false);
            m33743a1(2);
            if (this.f40598E) {
                m33758h0();
                this.f40634w.mo33472c();
            }
            m33762j1();
        }
        if (this.f40637z.f40758e == 2) {
            int i6 = 0;
            while (true) {
                Renderer[] rendererArr2 = this.f40614b;
                if (i6 >= rendererArr2.length) {
                    break;
                }
                if (m33724Q(rendererArr2[i6]) && this.f40614b[i6].getStream() == mediaPeriodHolderM33904r.f40678c[i6]) {
                    this.f40614b[i6].maybeThrowStreamError();
                }
                i6++;
            }
            PlaybackInfo playbackInfo = this.f40637z;
            if (playbackInfo.f40760g || playbackInfo.f40770q >= 500000 || !m33722P()) {
                this.f40613T = C16907C.TIME_UNSET;
            } else if (this.f40613T == C16907C.TIME_UNSET) {
                this.f40613T = this.f40630s.elapsedRealtime();
            } else if (this.f40630s.elapsedRealtime() - this.f40613T >= 4000) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        } else {
            this.f40613T = C16907C.TIME_UNSET;
        }
        boolean z7 = m33749d1() && this.f40637z.f40758e == 3;
        boolean z8 = this.f40605L && this.f40604K && z7;
        PlaybackInfo playbackInfo2 = this.f40637z;
        if (playbackInfo2.f40768o != z8) {
            this.f40637z = playbackInfo2.m34005i(z8);
        }
        this.f40604K = false;
        if (!z8 && (i3 = this.f40637z.f40758e) != 4) {
            if (z7 || i3 == 2) {
                m33698C0(jUptimeMillis, 10L);
            } else if (i3 == 3 && this.f40606M != 0) {
                m33698C0(jUptimeMillis, 1000L);
            }
        }
        TraceUtil.m32916c();
    }

    /* JADX INFO: renamed from: p1 */
    private void m33778p1(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline2, MediaSource.MediaPeriodId mediaPeriodId2, long j3, boolean z2) {
        if (!m33755f1(timeline, mediaPeriodId)) {
            PlaybackParameters playbackParameters = mediaPeriodId.m36008c() ? PlaybackParameters.f39295f : this.f40637z.f40767n;
            if (this.f40628q.getPlaybackParameters().equals(playbackParameters)) {
                return;
            }
            m33721O0(playbackParameters);
            m33710J(this.f40637z.f40767n, playbackParameters.f39299b, false, false);
            return;
        }
        timeline.m32361r(timeline.mo32285l(mediaPeriodId.f42654a, this.f40625n).f39477d, this.f40624m);
        this.f40634w.mo33474e((MediaItem.LiveConfiguration) Util.m32999i(this.f40624m.f39513m));
        if (j3 != C16907C.TIME_UNSET) {
            this.f40634w.mo33473d(m33797y(timeline, mediaPeriodId.f42654a, j3));
            return;
        }
        if (!Util.m32981c(!timeline2.m32362u() ? timeline2.m32361r(timeline2.mo32285l(mediaPeriodId2.f42654a, this.f40625n).f39477d, this.f40624m).f39503b : null, this.f40624m.f39503b) || z2) {
            this.f40634w.mo33473d(C16907C.TIME_UNSET);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m33779q(int i3, boolean z2, long j3) throws ExoPlaybackException {
        Renderer renderer = this.f40614b[i3];
        if (m33724Q(renderer)) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        boolean z3 = mediaPeriodHolderM33905s == this.f40632u.m33904r();
        TrackSelectorResult trackSelectorResultM33858o = mediaPeriodHolderM33905s.m33858o();
        RendererConfiguration rendererConfiguration = trackSelectorResultM33858o.f43345b[i3];
        Format[] formatArrM33795x = m33795x(trackSelectorResultM33858o.f43346c[i3]);
        boolean z4 = m33749d1() && this.f40637z.f40758e == 3;
        boolean z5 = !z2 && z4;
        this.f40606M++;
        this.f40615c.add(renderer);
        renderer.mo33446f(rendererConfiguration, formatArrM33795x, mediaPeriodHolderM33905s.f40678c[i3], this.f40608O, z5, z3, j3, mediaPeriodHolderM33905s.m33855l(), mediaPeriodHolderM33905s.f40681f.f40691a);
        renderer.handleMessage(11, new Renderer.WakeupListener() { // from class: androidx.media3.exoplayer.ExoPlayerImplInternal.1
            @Override // androidx.media3.exoplayer.Renderer.WakeupListener
            /* JADX INFO: renamed from: a */
            public void mo33816a() {
                ExoPlayerImplInternal.this.f40604K = true;
            }

            @Override // androidx.media3.exoplayer.Renderer.WakeupListener
            /* JADX INFO: renamed from: b */
            public void mo33817b() {
                ExoPlayerImplInternal.this.f40621j.sendEmptyMessage(2);
            }
        });
        this.f40628q.m33487c(renderer);
        if (z4) {
            renderer.start();
        }
    }

    /* JADX INFO: renamed from: q0 */
    private boolean m33780q0() {
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        TrackSelectorResult trackSelectorResultM33858o = mediaPeriodHolderM33905s.m33858o();
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            Renderer[] rendererArr = this.f40614b;
            if (i3 >= rendererArr.length) {
                return !z2;
            }
            Renderer renderer = rendererArr[i3];
            if (m33724Q(renderer)) {
                boolean z3 = renderer.getStream() != mediaPeriodHolderM33905s.f40678c[i3];
                if (!trackSelectorResultM33858o.m36649c(i3) || z3) {
                    if (!renderer.isCurrentStreamFinal()) {
                        renderer.mo33447g(m33795x(trackSelectorResultM33858o.f43346c[i3]), mediaPeriodHolderM33905s.f40678c[i3], mediaPeriodHolderM33905s.m33856m(), mediaPeriodHolderM33905s.m33855l(), mediaPeriodHolderM33905s.f40681f.f40691a);
                        if (this.f40605L) {
                            m33726R0(false);
                        }
                    } else if (renderer.isEnded()) {
                        m33774o(renderer);
                    } else {
                        z2 = true;
                    }
                }
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: q1 */
    private void m33781q1(boolean z2, boolean z3) {
        this.f40598E = z2;
        this.f40599F = z3 ? C16907C.TIME_UNSET : this.f40630s.elapsedRealtime();
    }

    /* JADX INFO: renamed from: r */
    private void m33782r() throws ExoPlaybackException {
        m33785s(new boolean[this.f40614b.length], this.f40632u.m33905s().m33856m());
    }

    /* JADX INFO: renamed from: r0 */
    private void m33783r0() throws ExoPlaybackException {
        float f3 = this.f40628q.getPlaybackParameters().f39299b;
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        boolean z2 = true;
        for (MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r(); mediaPeriodHolderM33904r != null && mediaPeriodHolderM33904r.f40679d; mediaPeriodHolderM33904r = mediaPeriodHolderM33904r.m33853j()) {
            TrackSelectorResult trackSelectorResultM33863v = mediaPeriodHolderM33904r.m33863v(f3, this.f40637z.f40754a);
            if (!trackSelectorResultM33863v.m36647a(mediaPeriodHolderM33904r.m33858o())) {
                if (z2) {
                    MediaPeriodHolder mediaPeriodHolderM33904r2 = this.f40632u.m33904r();
                    boolean zM33892D = this.f40632u.m33892D(mediaPeriodHolderM33904r2);
                    boolean[] zArr = new boolean[this.f40614b.length];
                    long jM33850b = mediaPeriodHolderM33904r2.m33850b(trackSelectorResultM33863v, this.f40637z.f40771r, zM33892D, zArr);
                    PlaybackInfo playbackInfo = this.f40637z;
                    boolean z3 = (playbackInfo.f40758e == 4 || jM33850b == playbackInfo.f40771r) ? false : true;
                    PlaybackInfo playbackInfo2 = this.f40637z;
                    this.f40637z = m33714L(playbackInfo2.f40755b, jM33850b, playbackInfo2.f40756c, playbackInfo2.f40757d, z3, 5);
                    if (z3) {
                        m33792v0(jM33850b);
                    }
                    boolean[] zArr2 = new boolean[this.f40614b.length];
                    int i3 = 0;
                    while (true) {
                        Renderer[] rendererArr = this.f40614b;
                        if (i3 >= rendererArr.length) {
                            break;
                        }
                        Renderer renderer = rendererArr[i3];
                        boolean zM33724Q = m33724Q(renderer);
                        zArr2[i3] = zM33724Q;
                        SampleStream sampleStream = mediaPeriodHolderM33904r2.f40678c[i3];
                        if (zM33724Q) {
                            if (sampleStream != renderer.getStream()) {
                                m33774o(renderer);
                            } else if (zArr[i3]) {
                                renderer.resetPosition(this.f40608O);
                            }
                        }
                        i3++;
                    }
                    m33785s(zArr2, this.f40608O);
                } else {
                    this.f40632u.m33892D(mediaPeriodHolderM33904r);
                    if (mediaPeriodHolderM33904r.f40679d) {
                        mediaPeriodHolderM33904r.m33849a(trackSelectorResultM33863v, Math.max(mediaPeriodHolderM33904r.f40681f.f40692b, mediaPeriodHolderM33904r.m33866y(this.f40608O)), false);
                    }
                }
                m33704G(true);
                if (this.f40637z.f40758e != 4) {
                    m33732V();
                    m33776o1();
                    this.f40621j.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (mediaPeriodHolderM33904r == mediaPeriodHolderM33905s) {
                z2 = false;
            }
        }
    }

    /* JADX INFO: renamed from: r1 */
    private void m33784r1(float f3) {
        for (MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r(); mediaPeriodHolderM33904r != null; mediaPeriodHolderM33904r = mediaPeriodHolderM33904r.m33853j()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM33904r.m33858o().f43346c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.onPlaybackSpeed(f3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private void m33785s(boolean[] zArr, long j3) throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        TrackSelectorResult trackSelectorResultM33858o = mediaPeriodHolderM33905s.m33858o();
        for (int i3 = 0; i3 < this.f40614b.length; i3++) {
            if (!trackSelectorResultM33858o.m36649c(i3) && this.f40615c.remove(this.f40614b[i3])) {
                this.f40614b[i3].reset();
            }
        }
        for (int i4 = 0; i4 < this.f40614b.length; i4++) {
            if (trackSelectorResultM33858o.m36649c(i4)) {
                m33779q(i4, zArr[i4], j3);
            }
        }
        mediaPeriodHolderM33905s.f40682g = true;
    }

    /* JADX INFO: renamed from: s0 */
    private void m33786s0() throws ExoPlaybackException {
        m33783r0();
        m33701E0(true);
    }

    /* JADX INFO: renamed from: s1 */
    private synchronized void m33787s1(Supplier supplier, long j3) {
        long jElapsedRealtime = this.f40630s.elapsedRealtime() + j3;
        boolean z2 = false;
        while (!((Boolean) supplier.get()).booleanValue() && j3 > 0) {
            try {
                this.f40630s.mo32670a();
                wait(j3);
            } catch (InterruptedException unused) {
                z2 = true;
            }
            j3 = jElapsedRealtime - this.f40630s.elapsedRealtime();
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m33788t(Renderer renderer) {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[PHI: r5 r6 r8
      0x00a6: PHI (r5v3 androidx.media3.exoplayer.source.MediaSource$MediaPeriodId) = 
      (r5v2 androidx.media3.exoplayer.source.MediaSource$MediaPeriodId)
      (r5v6 androidx.media3.exoplayer.source.MediaSource$MediaPeriodId)
     binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r6v2 long) = (r6v1 long), (r6v8 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r8v3 long) = (r8v2 long), (r8v5 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0 A[PHI: r0
      0x00f0: PHI (r0v10 androidx.media3.common.Timeline) = 
      (r0v9 androidx.media3.common.Timeline)
      (r0v9 androidx.media3.common.Timeline)
      (r0v14 androidx.media3.common.Timeline)
      (r0v14 androidx.media3.common.Timeline)
     binds: [B:36:0x00b5, B:38:0x00b9, B:40:0x00ca, B:42:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: t0 */
    private void m33789t0(boolean z2, boolean z3, boolean z4, boolean z5) {
        long j3;
        long j4;
        Timeline timeline;
        MediaSource.MediaPeriodId mediaPeriodId;
        this.f40621j.removeMessages(2);
        this.f40611R = null;
        boolean z6 = true;
        m33781q1(false, true);
        this.f40628q.m33490g();
        this.f40608O = 1000000000000L;
        for (Renderer renderer : this.f40614b) {
            try {
                m33774o(renderer);
            } catch (ExoPlaybackException | RuntimeException e3) {
                Log.m32762d("ExoPlayerImplInternal", "Disable failed.", e3);
            }
        }
        if (z2) {
            for (Renderer renderer2 : this.f40614b) {
                if (this.f40615c.remove(renderer2)) {
                    try {
                        renderer2.reset();
                    } catch (RuntimeException e4) {
                        Log.m32762d("ExoPlayerImplInternal", "Reset failed.", e4);
                    }
                }
            }
        }
        this.f40606M = 0;
        PlaybackInfo playbackInfo = this.f40637z;
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f40755b;
        long jLongValue = playbackInfo.f40771r;
        long j5 = (this.f40637z.f40755b.m36008c() || m33727S(this.f40637z, this.f40625n)) ? this.f40637z.f40756c : this.f40637z.f40771r;
        if (z3) {
            this.f40607N = null;
            Pair pairM33694A = m33694A(this.f40637z.f40754a);
            mediaPeriodId2 = (MediaSource.MediaPeriodId) pairM33694A.first;
            jLongValue = ((Long) pairM33694A.second).longValue();
            boolean zEquals = mediaPeriodId2.equals(this.f40637z.f40755b);
            j5 = C16907C.TIME_UNSET;
            if (zEquals) {
                j3 = jLongValue;
                j4 = j5;
                z6 = false;
            } else {
                j3 = jLongValue;
                j4 = -9223372036854775807L;
            }
        } else {
            j3 = jLongValue;
            j4 = j5;
            z6 = false;
        }
        this.f40632u.m33900f();
        this.f40600G = false;
        Timeline timelineM34026I = this.f40637z.f40754a;
        if (z4 && (timelineM34026I instanceof PlaylistTimeline)) {
            timelineM34026I = ((PlaylistTimeline) timelineM34026I).m34026I(this.f40633v.m33934q());
            if (mediaPeriodId2.f42655b != -1) {
                timelineM34026I.mo32285l(mediaPeriodId2.f42654a, this.f40625n);
                if (timelineM34026I.m32361r(this.f40625n.f39477d, this.f40624m).m32395h()) {
                    timeline = timelineM34026I;
                    mediaPeriodId = new MediaSource.MediaPeriodId(mediaPeriodId2.f42654a, mediaPeriodId2.f42657d);
                } else {
                    timeline = timelineM34026I;
                    mediaPeriodId = mediaPeriodId2;
                }
            } else {
                timeline = timelineM34026I;
                mediaPeriodId = mediaPeriodId2;
            }
        } else {
            timeline = timelineM34026I;
            mediaPeriodId = mediaPeriodId2;
        }
        PlaybackInfo playbackInfo2 = this.f40637z;
        int i3 = playbackInfo2.f40758e;
        ExoPlaybackException exoPlaybackException = z5 ? null : playbackInfo2.f40759f;
        TrackGroupArray trackGroupArray = z6 ? TrackGroupArray.f42894f : playbackInfo2.f40761h;
        TrackSelectorResult trackSelectorResult = z6 ? this.f40618g : playbackInfo2.f40762i;
        List listM80208z = z6 ? ImmutableList.m80208z() : playbackInfo2.f40763j;
        PlaybackInfo playbackInfo3 = this.f40637z;
        this.f40637z = new PlaybackInfo(timeline, mediaPeriodId, j4, j3, i3, exoPlaybackException, false, trackGroupArray, trackSelectorResult, listM80208z, mediaPeriodId, playbackInfo3.f40765l, playbackInfo3.f40766m, playbackInfo3.f40767n, j3, 0L, j3, 0L, false);
        if (z4) {
            this.f40633v.m33939z();
        }
    }

    /* JADX INFO: renamed from: u0 */
    private void m33790u0() {
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        this.f40597D = mediaPeriodHolderM33904r != null && mediaPeriodHolderM33904r.f40681f.f40698h && this.f40596C;
    }

    /* JADX INFO: renamed from: v */
    private ImmutableList m33791v(ExoTrackSelection[] exoTrackSelectionArr) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        boolean z2 = false;
        for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
            if (exoTrackSelection != null) {
                Metadata metadata = exoTrackSelection.getFormat(0).f38945l;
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

    /* JADX INFO: renamed from: v0 */
    private void m33792v0(long j3) {
        MediaPeriodHolder mediaPeriodHolderM33904r = this.f40632u.m33904r();
        long jM33867z = mediaPeriodHolderM33904r == null ? j3 + 1000000000000L : mediaPeriodHolderM33904r.m33867z(j3);
        this.f40608O = jM33867z;
        this.f40628q.m33488d(jM33867z);
        for (Renderer renderer : this.f40614b) {
            if (m33724Q(renderer)) {
                renderer.resetPosition(this.f40608O);
            }
        }
        m33754f0();
    }

    /* JADX INFO: renamed from: w */
    private long m33793w() {
        PlaybackInfo playbackInfo = this.f40637z;
        return m33797y(playbackInfo.f40754a, playbackInfo.f40755b.f42654a, playbackInfo.f40771r);
    }

    /* JADX INFO: renamed from: w0 */
    private static void m33794w0(Timeline timeline, PendingMessageInfo pendingMessageInfo, Timeline.Window window, Timeline.Period period) {
        int i3 = timeline.m32361r(timeline.mo32285l(pendingMessageInfo.f40650f, period).f39477d, window).f39518r;
        Object obj = timeline.mo32284k(i3, period, true).f39476c;
        long j3 = period.f39478f;
        pendingMessageInfo.m33823b(i3, j3 != C16907C.TIME_UNSET ? j3 - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX INFO: renamed from: x */
    private static Format[] m33795x(ExoTrackSelection exoTrackSelection) {
        int length = exoTrackSelection != null ? exoTrackSelection.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i3 = 0; i3 < length; i3++) {
            formatArr[i3] = exoTrackSelection.getFormat(i3);
        }
        return formatArr;
    }

    /* JADX INFO: renamed from: x0 */
    private static boolean m33796x0(PendingMessageInfo pendingMessageInfo, Timeline timeline, Timeline timeline2, int i3, boolean z2, Timeline.Window window, Timeline.Period period) {
        Object obj = pendingMessageInfo.f40650f;
        if (obj == null) {
            Pair pairM33695A0 = m33695A0(timeline, new SeekPosition(pendingMessageInfo.f40647b.m34017h(), pendingMessageInfo.f40647b.m34013d(), pendingMessageInfo.f40647b.m34015f() == Long.MIN_VALUE ? C16907C.TIME_UNSET : Util.m32936G0(pendingMessageInfo.f40647b.m34015f())), false, i3, z2, window, period);
            if (pairM33695A0 == null) {
                return false;
            }
            pendingMessageInfo.m33823b(timeline.mo32281f(pairM33695A0.first), ((Long) pairM33695A0.second).longValue(), pairM33695A0.first);
            if (pendingMessageInfo.f40647b.m34015f() == Long.MIN_VALUE) {
                m33794w0(timeline, pendingMessageInfo, window, period);
            }
            return true;
        }
        int iMo32281f = timeline.mo32281f(obj);
        if (iMo32281f == -1) {
            return false;
        }
        if (pendingMessageInfo.f40647b.m34015f() == Long.MIN_VALUE) {
            m33794w0(timeline, pendingMessageInfo, window, period);
            return true;
        }
        pendingMessageInfo.f40648c = iMo32281f;
        timeline2.mo32285l(pendingMessageInfo.f40650f, period);
        if (period.f39480h && timeline2.m32361r(period.f39477d, window).f39517q == timeline2.mo32281f(pendingMessageInfo.f40650f)) {
            Pair pairM32359n = timeline.m32359n(window, period, timeline.mo32285l(pendingMessageInfo.f40650f, period).f39477d, pendingMessageInfo.f40649d + period.m32381r());
            pendingMessageInfo.m33823b(timeline.mo32281f(pairM32359n.first), ((Long) pairM32359n.second).longValue(), pairM32359n.first);
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    private long m33797y(Timeline timeline, Object obj, long j3) {
        timeline.m32361r(timeline.mo32285l(obj, this.f40625n).f39477d, this.f40624m);
        Timeline.Window window = this.f40624m;
        if (window.f39508h != C16907C.TIME_UNSET && window.m32395h()) {
            Timeline.Window window2 = this.f40624m;
            if (window2.f39511k) {
                return Util.m32936G0(window2.m32390c() - this.f40624m.f39508h) - (j3 + this.f40625n.m32381r());
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: y0 */
    private void m33798y0(Timeline timeline, Timeline timeline2) {
        if (timeline.m32362u() && timeline2.m32362u()) {
            return;
        }
        for (int size = this.f40629r.size() - 1; size >= 0; size--) {
            if (!m33796x0((PendingMessageInfo) this.f40629r.get(size), timeline, timeline2, this.f40601H, this.f40602I, this.f40624m, this.f40625n)) {
                ((PendingMessageInfo) this.f40629r.get(size)).f40647b.m34020k(false);
                this.f40629r.remove(size);
            }
        }
        Collections.sort(this.f40629r);
    }

    /* JADX INFO: renamed from: z */
    private long m33799z() {
        MediaPeriodHolder mediaPeriodHolderM33905s = this.f40632u.m33905s();
        if (mediaPeriodHolderM33905s == null) {
            return 0L;
        }
        long jM33855l = mediaPeriodHolderM33905s.m33855l();
        if (!mediaPeriodHolderM33905s.f40679d) {
            return jM33855l;
        }
        int i3 = 0;
        while (true) {
            Renderer[] rendererArr = this.f40614b;
            if (i3 >= rendererArr.length) {
                return jM33855l;
            }
            if (m33724Q(rendererArr[i3]) && this.f40614b[i3].getStream() == mediaPeriodHolderM33905s.f40678c[i3]) {
                long jMo33443c = this.f40614b[i3].mo33443c();
                if (jMo33443c == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM33855l = Math.max(jMo33443c, jM33855l);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: z0 */
    private static PositionUpdateForPlaylistChange m33800z0(Timeline timeline, PlaybackInfo playbackInfo, SeekPosition seekPosition, MediaPeriodQueue mediaPeriodQueue, int i3, boolean z2, Timeline.Window window, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        int iMo32280e;
        int iMo32280e2;
        boolean z6;
        long j3;
        int i6;
        boolean z7;
        int iMo32280e3;
        boolean z8;
        boolean z9;
        if (timeline.m32362u()) {
            return new PositionUpdateForPlaylistChange(PlaybackInfo.m33996l(), 0L, C16907C.TIME_UNSET, false, true, false);
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f40755b;
        Object obj = mediaPeriodId2.f42654a;
        boolean zM33727S = m33727S(playbackInfo, period);
        long jLongValue = (playbackInfo.f40755b.m36008c() || zM33727S) ? playbackInfo.f40756c : playbackInfo.f40771r;
        if (seekPosition != null) {
            i4 = -1;
            Pair pairM33695A0 = m33695A0(timeline, seekPosition, true, i3, z2, window, period);
            if (pairM33695A0 == null) {
                iMo32280e3 = timeline.mo32280e(z2);
                jLongValue = jLongValue;
                z7 = false;
                z8 = false;
                z9 = true;
            } else {
                if (seekPosition.f40666c == C16907C.TIME_UNSET) {
                    iMo32280e3 = timeline.mo32285l(pairM33695A0.first, period).f39477d;
                    jLongValue = jLongValue;
                    z7 = false;
                } else {
                    obj = pairM33695A0.first;
                    jLongValue = ((Long) pairM33695A0.second).longValue();
                    z7 = true;
                    iMo32280e3 = -1;
                }
                z8 = playbackInfo.f40758e == 4;
                z9 = false;
            }
            z5 = z7;
            z3 = z8;
            z4 = z9;
            i5 = iMo32280e3;
            mediaPeriodId = mediaPeriodId2;
        } else {
            mediaPeriodId = mediaPeriodId2;
            i4 = -1;
            if (playbackInfo.f40754a.m32362u()) {
                iMo32280e = timeline.mo32280e(z2);
            } else if (timeline.mo32281f(obj) == -1) {
                Object objM33696B0 = m33696B0(window, period, i3, z2, obj, playbackInfo.f40754a, timeline);
                if (objM33696B0 == null) {
                    iMo32280e2 = timeline.mo32280e(z2);
                    z6 = true;
                } else {
                    iMo32280e2 = timeline.mo32285l(objM33696B0, period).f39477d;
                    z6 = false;
                }
                i5 = iMo32280e2;
                z4 = z6;
                jLongValue = jLongValue;
                mediaPeriodId = mediaPeriodId;
                z3 = false;
                z5 = false;
            } else if (jLongValue == C16907C.TIME_UNSET) {
                iMo32280e = timeline.mo32285l(obj, period).f39477d;
            } else if (zM33727S) {
                mediaPeriodId = mediaPeriodId;
                playbackInfo.f40754a.mo32285l(mediaPeriodId.f42654a, period);
                if (playbackInfo.f40754a.m32361r(period.f39477d, window).f39517q == playbackInfo.f40754a.mo32281f(mediaPeriodId.f42654a)) {
                    Pair pairM32359n = timeline.m32359n(window, period, timeline.mo32285l(obj, period).f39477d, jLongValue + period.m32381r());
                    obj = pairM32359n.first;
                    jLongValue = ((Long) pairM32359n.second).longValue();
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
            i5 = iMo32280e;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if (i5 != i4) {
            Pair pairM32359n2 = timeline.m32359n(window, period, i5, C16907C.TIME_UNSET);
            obj = pairM32359n2.first;
            jLongValue = ((Long) pairM32359n2.second).longValue();
            j3 = -9223372036854775807L;
        } else {
            j3 = jLongValue;
        }
        MediaSource.MediaPeriodId mediaPeriodIdM33893F = mediaPeriodQueue.m33893F(timeline, obj, jLongValue);
        int i7 = mediaPeriodIdM33893F.f42658e;
        boolean z10 = mediaPeriodId.f42654a.equals(obj) && !mediaPeriodId.m36008c() && !mediaPeriodIdM33893F.m36008c() && (i7 == i4 || ((i6 = mediaPeriodId.f42658e) != i4 && i7 >= i6));
        MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodId;
        boolean zM33720O = m33720O(zM33727S, mediaPeriodId, jLongValue, mediaPeriodIdM33893F, timeline.mo32285l(obj, period), j3);
        if (z10 || zM33720O) {
            mediaPeriodIdM33893F = mediaPeriodId3;
        }
        if (mediaPeriodIdM33893F.m36008c()) {
            if (mediaPeriodIdM33893F.equals(mediaPeriodId3)) {
                jLongValue = playbackInfo.f40771r;
            } else {
                timeline.mo32285l(mediaPeriodIdM33893F.f42654a, period);
                jLongValue = mediaPeriodIdM33893F.f42656c == period.m32378o(mediaPeriodIdM33893F.f42655b) ? period.m32373j() : 0L;
            }
        }
        return new PositionUpdateForPlaylistChange(mediaPeriodIdM33893F, jLongValue, j3, z3, z4, z5);
    }

    /* JADX INFO: renamed from: B */
    public Looper m33801B() {
        return this.f40623l;
    }

    /* JADX INFO: renamed from: D0 */
    public void m33802D0(Timeline timeline, int i3, long j3) {
        this.f40621j.obtainMessage(3, new SeekPosition(timeline, i3, j3)).mo32741a();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m33803Q0(List list, int i3, long j3, ShuffleOrder shuffleOrder) {
        this.f40621j.obtainMessage(17, new MediaSourceListUpdateMessage(list, shuffleOrder, i3, j3)).mo32741a();
    }

    /* JADX INFO: renamed from: T0 */
    public void m33804T0(boolean z2, int i3) {
        this.f40621j.obtainMessage(1, z2 ? 1 : 0, i3).mo32741a();
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    /* JADX INFO: renamed from: a */
    public void mo33805a(Renderer renderer) {
        this.f40621j.sendEmptyMessage(26);
    }

    @Override // androidx.media3.exoplayer.MediaSourceList.MediaSourceListInfoRefreshListener
    /* JADX INFO: renamed from: b */
    public void mo33806b() {
        this.f40621j.sendEmptyMessage(22);
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Sender
    /* JADX INFO: renamed from: d */
    public synchronized void mo33807d(PlayerMessage playerMessage) {
        if (!this.f40595B && this.f40623l.getThread().isAlive()) {
            this.f40621j.obtainMessage(14, playerMessage).mo32741a();
            return;
        }
        Log.m32767i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        playerMessage.m34020k(false);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo33808g(MediaPeriod mediaPeriod) {
        this.f40621j.obtainMessage(8, mediaPeriod).mo32741a();
    }

    /* JADX INFO: renamed from: h1 */
    public void m33810h1() {
        this.f40621j.obtainMessage(6).mo32741a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        MediaPeriodHolder mediaPeriodHolderM33905s;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 0:
                    m33764k0();
                    break;
                case 1:
                    m33731U0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m33777p();
                    break;
                case 3:
                    m33703F0((SeekPosition) message.obj);
                    break;
                case 4:
                    m33733V0((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m33737X0((SeekParameters) message.obj);
                    break;
                case 6:
                    m33760i1(false, true);
                    break;
                case 7:
                    m33769m0();
                    return true;
                case 8:
                    m33708I((MediaPeriod) message.obj);
                    break;
                case 9:
                    m33700E((MediaPeriod) message.obj);
                    break;
                case 10:
                    m33783r0();
                    break;
                case 11:
                    m33735W0(message.arg1);
                    break;
                case 12:
                    m33739Y0(message.arg1 != 0);
                    break;
                case 13:
                    m33719N0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m33709I0((PlayerMessage) message.obj);
                    break;
                case 15:
                    m33713K0((PlayerMessage) message.obj);
                    break;
                case 16:
                    m33712K((PlaybackParameters) message.obj, false);
                    break;
                case 17:
                    m33723P0((MediaSourceListUpdateMessage) message.obj);
                    break;
                case 18:
                    m33763k((MediaSourceListUpdateMessage) message.obj, message.arg1);
                    break;
                case 19:
                    m33751e0((MoveMediaItemsMessage) message.obj);
                    break;
                case 20:
                    m33775o0(message.arg1, message.arg2, (ShuffleOrder) message.obj);
                    break;
                case 21:
                    m33741Z0((ShuffleOrder) message.obj);
                    break;
                case 22:
                    m33748d0();
                    break;
                case 23:
                    m33728S0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    m33768m();
                    break;
                case 26:
                    m33786s0();
                    break;
                case 27:
                    m33770m1(message.arg1, message.arg2, (List) message.obj);
                    break;
            }
        } catch (ParserException e3) {
            int i4 = e3.f39283c;
            if (i4 == 1) {
                i3 = e3.f39282b ? 3001 : 3003;
            } else if (i4 == 4) {
                i3 = e3.f39282b ? 3002 : 3004;
            }
            m33702F(e3, i3);
        } catch (DataSourceException e4) {
            m33702F(e4, e4.f40067b);
        } catch (ExoPlaybackException e5) {
            e = e5;
            if (e.f40472k == 1 && (mediaPeriodHolderM33905s = this.f40632u.m33905s()) != null) {
                e = e.m33507g(mediaPeriodHolderM33905s.f40681f.f40691a);
            }
            if (e.f40478q && (this.f40611R == null || e.f39293b == 5003)) {
                Log.m32768j("ExoPlayerImplInternal", "Recoverable renderer error", e);
                ExoPlaybackException exoPlaybackException = this.f40611R;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f40611R;
                } else {
                    this.f40611R = e;
                }
                HandlerWrapper handlerWrapper = this.f40621j;
                handlerWrapper.mo32740c(handlerWrapper.obtainMessage(25, e));
            } else {
                ExoPlaybackException exoPlaybackException2 = this.f40611R;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(e);
                    e = this.f40611R;
                }
                Log.m32762d("ExoPlayerImplInternal", "Playback error", e);
                if (e.f40472k == 1 && this.f40632u.m33904r() != this.f40632u.m33905s()) {
                    while (this.f40632u.m33904r() != this.f40632u.m33905s()) {
                        this.f40632u.m33898b();
                    }
                    MediaPeriodInfo mediaPeriodInfo = ((MediaPeriodHolder) Assertions.m32644e(this.f40632u.m33904r())).f40681f;
                    MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f40691a;
                    long j3 = mediaPeriodInfo.f40692b;
                    this.f40637z = m33714L(mediaPeriodId, j3, mediaPeriodInfo.f40693c, j3, true, 0);
                }
                m33760i1(true, false);
                this.f40637z = this.f40637z.m34002f(e);
            }
        } catch (DrmSession.DrmSessionException e6) {
            m33702F(e6, e6.f41607b);
        } catch (BehindLiveWindowException e7) {
            m33702F(e7, 1002);
        } catch (IOException e8) {
            m33702F(e8, 2000);
        } catch (RuntimeException e9) {
            ExoPlaybackException exoPlaybackExceptionM33505m = ExoPlaybackException.m33505m(e9, ((e9 instanceof IllegalStateException) || (e9 instanceof IllegalArgumentException)) ? 1004 : 1000);
            Log.m32762d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM33505m);
            m33760i1(true, false);
            this.f40637z = this.f40637z.m34002f(exoPlaybackExceptionM33505m);
        }
        m33734W();
        return true;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void mo33809h(MediaPeriod mediaPeriod) {
        this.f40621j.obtainMessage(9, mediaPeriod).mo32741a();
    }

    /* JADX INFO: renamed from: j0 */
    public void m33812j0() {
        this.f40621j.obtainMessage(0).mo32741a();
    }

    /* JADX INFO: renamed from: l0 */
    public synchronized boolean m33813l0() {
        if (!this.f40595B && this.f40623l.getThread().isAlive()) {
            this.f40621j.sendEmptyMessage(7);
            m33787s1(new Supplier() { // from class: androidx.media3.exoplayer.b1
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return this.f41520b.m33729T();
                }
            }, this.f40635x);
            return this.f40595B;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.DefaultMediaClock.PlaybackParametersListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.f40621j.obtainMessage(16, playbackParameters).mo32741a();
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        this.f40621j.sendEmptyMessage(10);
    }

    /* JADX INFO: renamed from: p0 */
    public void m33814p0(int i3, int i4, ShuffleOrder shuffleOrder) {
        this.f40621j.obtainMessage(20, i3, i4, shuffleOrder).mo32741a();
    }

    /* JADX INFO: renamed from: u */
    public void m33815u(long j3) {
        this.f40612S = j3;
    }
}
