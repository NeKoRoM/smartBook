package androidx.media3.exoplayer.source.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.AbstractC2785j;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.EmptySampleStream;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ServerSideAdInsertionMediaSource extends BaseMediaSource implements MediaSource.MediaSourceCaller, MediaSourceEventListener, DrmSessionEventListener {

    /* JADX INFO: renamed from: j */
    private final MediaSource f42931j;

    /* JADX INFO: renamed from: k */
    private final ListMultimap f42932k;

    /* JADX INFO: renamed from: l */
    private final MediaSourceEventListener.EventDispatcher f42933l;

    /* JADX INFO: renamed from: m */
    private final DrmSessionEventListener.EventDispatcher f42934m;

    /* JADX INFO: renamed from: n */
    private final AdPlaybackStateUpdater f42935n;

    /* JADX INFO: renamed from: o */
    private Handler f42936o;

    /* JADX INFO: renamed from: p */
    private SharedMediaPeriod f42937p;

    /* JADX INFO: renamed from: q */
    private ImmutableMap f42938q;

    /* JADX INFO: loaded from: classes12.dex */
    public interface AdPlaybackStateUpdater {
        /* JADX INFO: renamed from: a */
        boolean m36270a(Timeline timeline);
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class MediaPeriodImpl implements MediaPeriod {

        /* JADX INFO: renamed from: b */
        public final SharedMediaPeriod f42939b;

        /* JADX INFO: renamed from: c */
        public final MediaSource.MediaPeriodId f42940c;

        /* JADX INFO: renamed from: d */
        public final MediaSourceEventListener.EventDispatcher f42941d;

        /* JADX INFO: renamed from: f */
        public final DrmSessionEventListener.EventDispatcher f42942f;

        /* JADX INFO: renamed from: g */
        public MediaPeriod.Callback f42943g;

        /* JADX INFO: renamed from: h */
        public long f42944h;

        /* JADX INFO: renamed from: i */
        public boolean[] f42945i = new boolean[0];

        /* JADX INFO: renamed from: j */
        public boolean f42946j;

        public MediaPeriodImpl(SharedMediaPeriod sharedMediaPeriod, MediaSource.MediaPeriodId mediaPeriodId, MediaSourceEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener.EventDispatcher eventDispatcher2) {
            this.f42939b = sharedMediaPeriod;
            this.f42940c = mediaPeriodId;
            this.f42941d = eventDispatcher;
            this.f42942f = eventDispatcher2;
        }

        /* JADX INFO: renamed from: a */
        public void m36271a() {
            MediaPeriod.Callback callback = this.f42943g;
            if (callback != null) {
                callback.mo33808g(this);
            }
            this.f42946j = true;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: b */
        public boolean mo35129b(LoadingInfo loadingInfo) {
            return this.f42939b.m36292i(this, loadingInfo);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: d */
        public long mo35131d(long j3, SeekParameters seekParameters) {
            return this.f42939b.m36294l(this, j3, seekParameters);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public void discardBuffer(long j3, boolean z2) {
            this.f42939b.m36293j(this, j3, z2);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: e */
        public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            if (this.f42945i.length == 0) {
                this.f42945i = new boolean[sampleStreamArr.length];
            }
            return this.f42939b.m36288J(this, exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j3);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: f */
        public void mo35133f(MediaPeriod.Callback callback, long j3) {
            this.f42943g = callback;
            this.f42939b.m36281C(this, j3);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return this.f42939b.m36295m(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return this.f42939b.m36297p(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return this.f42939b.m36298r();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public boolean isLoading() {
            return this.f42939b.m36299s(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public void maybeThrowPrepareError() {
            this.f42939b.m36303x();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public long readDiscontinuity() {
            return this.f42939b.m36283E(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public void reevaluateBuffer(long j3) {
            this.f42939b.m36284F(this, j3);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public long seekToUs(long j3) {
            return this.f42939b.m36287I(this, j3);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final MediaPeriodImpl f42947b;

        /* JADX INFO: renamed from: c */
        private final int f42948c;

        public SampleStreamImpl(MediaPeriodImpl mediaPeriodImpl, int i3) {
            this.f42947b = mediaPeriodImpl;
            this.f42948c = i3;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            MediaPeriodImpl mediaPeriodImpl = this.f42947b;
            return mediaPeriodImpl.f42939b.m36282D(mediaPeriodImpl, this.f42948c, formatHolder, decoderInputBuffer, i3);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return this.f42947b.f42939b.m36300t(this.f42948c);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public void maybeThrowError() {
            this.f42947b.f42939b.m36302w(this.f42948c);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public int skipData(long j3) {
            MediaPeriodImpl mediaPeriodImpl = this.f42947b;
            return mediaPeriodImpl.f42939b.m36289K(mediaPeriodImpl, this.f42948c, j3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ServerSideAdInsertionTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: i */
        private final ImmutableMap f42949i;

        public ServerSideAdInsertionTimeline(Timeline timeline, ImmutableMap immutableMap) {
            super(timeline);
            Assertions.m32646g(timeline.mo32290t() == 1);
            Timeline.Period period = new Timeline.Period();
            for (int i3 = 0; i3 < timeline.mo32286m(); i3++) {
                timeline.mo32284k(i3, period, true);
                Assertions.m32646g(immutableMap.containsKey(Assertions.m32644e(period.f39476c)));
            }
            this.f42949i = immutableMap;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
            super.mo32284k(i3, period, true);
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42949i.get(period.f39476c));
            long j3 = period.f39478f;
            long jM36309d = j3 == C16907C.TIME_UNSET ? adPlaybackState.f38793f : ServerSideAdInsertionUtil.m36309d(j3, -1, adPlaybackState);
            Timeline.Period period2 = new Timeline.Period();
            long jM36309d2 = 0;
            for (int i4 = 0; i4 < i3 + 1; i4++) {
                this.f42599h.mo32284k(i4, period2, true);
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42949i.get(period2.f39476c));
                if (i4 == 0) {
                    jM36309d2 = -ServerSideAdInsertionUtil.m36309d(-period2.m32381r(), -1, adPlaybackState2);
                }
                if (i4 != i3) {
                    jM36309d2 += ServerSideAdInsertionUtil.m36309d(period2.f39478f, -1, adPlaybackState2);
                }
            }
            period.m32387x(period.f39475b, period.f39476c, period.f39477d, jM36309d, jM36309d2, adPlaybackState, period.f39480h);
            return period;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
            super.mo32289s(i3, window, j3);
            Timeline.Period period = new Timeline.Period();
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42949i.get(Assertions.m32644e(mo32284k(window.f39517q, period, true).f39476c)));
            long jM36309d = ServerSideAdInsertionUtil.m36309d(window.f39519s, -1, adPlaybackState);
            if (window.f39516p == C16907C.TIME_UNSET) {
                long j4 = adPlaybackState.f38793f;
                if (j4 != C16907C.TIME_UNSET) {
                    window.f39516p = j4 - jM36309d;
                }
            } else {
                Timeline.Period periodMo32284k = super.mo32284k(window.f39518r, period, true);
                long j5 = periodMo32284k.f39479g;
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42949i.get(periodMo32284k.f39476c));
                Timeline.Period periodM32358j = m32358j(window.f39518r, period);
                window.f39516p = periodM32358j.f39479g + ServerSideAdInsertionUtil.m36309d(window.f39516p - j5, -1, adPlaybackState2);
            }
            window.f39519s = jM36309d;
            return window;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SharedMediaPeriod implements MediaPeriod.Callback {

        /* JADX INFO: renamed from: b */
        private final MediaPeriod f42950b;

        /* JADX INFO: renamed from: f */
        private final Object f42953f;

        /* JADX INFO: renamed from: g */
        private AdPlaybackState f42954g;

        /* JADX INFO: renamed from: h */
        private MediaPeriodImpl f42955h;

        /* JADX INFO: renamed from: i */
        private boolean f42956i;

        /* JADX INFO: renamed from: j */
        private boolean f42957j;

        /* JADX INFO: renamed from: c */
        private final List f42951c = new ArrayList();

        /* JADX INFO: renamed from: d */
        private final Map f42952d = new HashMap();

        /* JADX INFO: renamed from: k */
        public ExoTrackSelection[] f42958k = new ExoTrackSelection[0];

        /* JADX INFO: renamed from: l */
        public SampleStream[] f42959l = new SampleStream[0];

        /* JADX INFO: renamed from: m */
        public MediaLoadData[] f42960m = new MediaLoadData[0];

        public SharedMediaPeriod(MediaPeriod mediaPeriod, Object obj, AdPlaybackState adPlaybackState) {
            this.f42950b = mediaPeriod;
            this.f42953f = obj;
            this.f42954g = adPlaybackState;
        }

        /* JADX INFO: renamed from: k */
        private int m36275k(MediaLoadData mediaLoadData) {
            String str;
            if (mediaLoadData.f42643c == null) {
                return -1;
            }
            int i3 = 0;
            while (true) {
                ExoTrackSelection[] exoTrackSelectionArr = this.f42958k;
                if (i3 >= exoTrackSelectionArr.length) {
                    return -1;
                }
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
                if (exoTrackSelection != null) {
                    TrackGroup trackGroup = exoTrackSelection.getTrackGroup();
                    boolean z2 = mediaLoadData.f42642b == 0 && trackGroup.equals(m36298r().m36219b(0));
                    for (int i4 = 0; i4 < trackGroup.f39523b; i4++) {
                        Format formatM32404c = trackGroup.m32404c(i4);
                        if (formatM32404c.equals(mediaLoadData.f42643c) || (z2 && (str = formatM32404c.f38936b) != null && str.equals(mediaLoadData.f42643c.f38936b))) {
                            return i3;
                        }
                    }
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: o */
        private long m36276o(MediaPeriodImpl mediaPeriodImpl, long j3) {
            if (j3 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            long jM36307b = ServerSideAdInsertionUtil.m36307b(j3, mediaPeriodImpl.f42940c, this.f42954g);
            if (jM36307b >= ServerSideAdInsertionMediaSource.m36267n0(mediaPeriodImpl, this.f42954g)) {
                return Long.MIN_VALUE;
            }
            return jM36307b;
        }

        /* JADX INFO: renamed from: q */
        private long m36277q(MediaPeriodImpl mediaPeriodImpl, long j3) {
            long j4 = mediaPeriodImpl.f42944h;
            return j3 < j4 ? ServerSideAdInsertionUtil.m36310e(j4, mediaPeriodImpl.f42940c, this.f42954g) - (mediaPeriodImpl.f42944h - j3) : ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodImpl.f42940c, this.f42954g);
        }

        /* JADX INFO: renamed from: v */
        private void m36278v(MediaPeriodImpl mediaPeriodImpl, int i3) {
            MediaLoadData mediaLoadData;
            boolean[] zArr = mediaPeriodImpl.f42945i;
            if (zArr[i3] || (mediaLoadData = this.f42960m[i3]) == null) {
                return;
            }
            zArr[i3] = true;
            mediaPeriodImpl.f42941d.m36028i(ServerSideAdInsertionMediaSource.m36265l0(mediaPeriodImpl, mediaLoadData, this.f42954g));
        }

        /* JADX INFO: renamed from: A */
        public void m36279A(LoadEventInfo loadEventInfo) {
            this.f42952d.remove(Long.valueOf(loadEventInfo.f42606a));
        }

        /* JADX INFO: renamed from: B */
        public void m36280B(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            this.f42952d.put(Long.valueOf(loadEventInfo.f42606a), Pair.create(loadEventInfo, mediaLoadData));
        }

        /* JADX INFO: renamed from: C */
        public void m36281C(MediaPeriodImpl mediaPeriodImpl, long j3) {
            mediaPeriodImpl.f42944h = j3;
            if (this.f42956i) {
                if (this.f42957j) {
                    mediaPeriodImpl.m36271a();
                }
            } else {
                this.f42956i = true;
                this.f42950b.mo35133f(this, ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodImpl.f42940c, this.f42954g));
            }
        }

        /* JADX INFO: renamed from: D */
        public int m36282D(MediaPeriodImpl mediaPeriodImpl, int i3, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i4) {
            long jM36295m = m36295m(mediaPeriodImpl);
            int iMo35160a = ((SampleStream) Util.m32999i(this.f42959l[i3])).mo35160a(formatHolder, decoderInputBuffer, i4 | 5);
            long jM36276o = m36276o(mediaPeriodImpl, decoderInputBuffer.f40327h);
            if ((iMo35160a == -4 && jM36276o == Long.MIN_VALUE) || (iMo35160a == -3 && jM36295m == Long.MIN_VALUE && !decoderInputBuffer.f40326g)) {
                m36278v(mediaPeriodImpl, i3);
                decoderInputBuffer.mo33350b();
                decoderInputBuffer.m33349a(4);
                return -4;
            }
            if (iMo35160a == -4) {
                m36278v(mediaPeriodImpl, i3);
                ((SampleStream) Util.m32999i(this.f42959l[i3])).mo35160a(formatHolder, decoderInputBuffer, i4);
                decoderInputBuffer.f40327h = jM36276o;
            }
            return iMo35160a;
        }

        /* JADX INFO: renamed from: E */
        public long m36283E(MediaPeriodImpl mediaPeriodImpl) {
            if (!mediaPeriodImpl.equals(this.f42951c.get(0))) {
                return C16907C.TIME_UNSET;
            }
            long discontinuity = this.f42950b.readDiscontinuity();
            return discontinuity == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : ServerSideAdInsertionUtil.m36307b(discontinuity, mediaPeriodImpl.f42940c, this.f42954g);
        }

        /* JADX INFO: renamed from: F */
        public void m36284F(MediaPeriodImpl mediaPeriodImpl, long j3) {
            this.f42950b.reevaluateBuffer(m36277q(mediaPeriodImpl, j3));
        }

        /* JADX INFO: renamed from: G */
        public void m36285G(MediaSource mediaSource) {
            mediaSource.mo35145A(this.f42950b);
        }

        /* JADX INFO: renamed from: H */
        public void m36286H(MediaPeriodImpl mediaPeriodImpl) {
            if (mediaPeriodImpl.equals(this.f42955h)) {
                this.f42955h = null;
                this.f42952d.clear();
            }
            this.f42951c.remove(mediaPeriodImpl);
        }

        /* JADX INFO: renamed from: I */
        public long m36287I(MediaPeriodImpl mediaPeriodImpl, long j3) {
            return ServerSideAdInsertionUtil.m36307b(this.f42950b.seekToUs(ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodImpl.f42940c, this.f42954g)), mediaPeriodImpl.f42940c, this.f42954g);
        }

        /* JADX INFO: renamed from: J */
        public long m36288J(MediaPeriodImpl mediaPeriodImpl, ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            mediaPeriodImpl.f42944h = j3;
            if (!mediaPeriodImpl.equals(this.f42951c.get(0))) {
                for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
                    ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
                    boolean z2 = true;
                    if (exoTrackSelection != null) {
                        if (zArr[i3] && sampleStreamArr[i3] != null) {
                            z2 = false;
                        }
                        zArr2[i3] = z2;
                        if (z2) {
                            sampleStreamArr[i3] = Util.m32981c(this.f42958k[i3], exoTrackSelection) ? new SampleStreamImpl(mediaPeriodImpl, i3) : new EmptySampleStream();
                        }
                    } else {
                        sampleStreamArr[i3] = null;
                        zArr2[i3] = true;
                    }
                }
                return j3;
            }
            this.f42958k = (ExoTrackSelection[]) Arrays.copyOf(exoTrackSelectionArr, exoTrackSelectionArr.length);
            long jM36310e = ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodImpl.f42940c, this.f42954g);
            SampleStream[] sampleStreamArr2 = this.f42959l;
            SampleStream[] sampleStreamArr3 = sampleStreamArr2.length == 0 ? new SampleStream[exoTrackSelectionArr.length] : (SampleStream[]) Arrays.copyOf(sampleStreamArr2, sampleStreamArr2.length);
            long jMo35132e = this.f42950b.mo35132e(exoTrackSelectionArr, zArr, sampleStreamArr3, zArr2, jM36310e);
            this.f42959l = (SampleStream[]) Arrays.copyOf(sampleStreamArr3, sampleStreamArr3.length);
            this.f42960m = (MediaLoadData[]) Arrays.copyOf(this.f42960m, sampleStreamArr3.length);
            for (int i4 = 0; i4 < sampleStreamArr3.length; i4++) {
                if (sampleStreamArr3[i4] == null) {
                    sampleStreamArr[i4] = null;
                    this.f42960m[i4] = null;
                } else if (sampleStreamArr[i4] == null || zArr2[i4]) {
                    sampleStreamArr[i4] = new SampleStreamImpl(mediaPeriodImpl, i4);
                    this.f42960m[i4] = null;
                }
            }
            return ServerSideAdInsertionUtil.m36307b(jMo35132e, mediaPeriodImpl.f42940c, this.f42954g);
        }

        /* JADX INFO: renamed from: K */
        public int m36289K(MediaPeriodImpl mediaPeriodImpl, int i3, long j3) {
            return ((SampleStream) Util.m32999i(this.f42959l[i3])).skipData(ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodImpl.f42940c, this.f42954g));
        }

        /* JADX INFO: renamed from: e */
        public void m36290e(MediaPeriodImpl mediaPeriodImpl) {
            this.f42951c.add(mediaPeriodImpl);
        }

        /* JADX INFO: renamed from: f */
        public boolean m36291f(MediaSource.MediaPeriodId mediaPeriodId, long j3) {
            MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) Iterables.m80393i(this.f42951c);
            return ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodId, this.f42954g) == ServerSideAdInsertionUtil.m36310e(ServerSideAdInsertionMediaSource.m36267n0(mediaPeriodImpl, this.f42954g), mediaPeriodImpl.f42940c, this.f42954g);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: g */
        public void mo33808g(MediaPeriod mediaPeriod) {
            this.f42957j = true;
            for (int i3 = 0; i3 < this.f42951c.size(); i3++) {
                ((MediaPeriodImpl) this.f42951c.get(i3)).m36271a();
            }
        }

        /* JADX INFO: renamed from: i */
        public boolean m36292i(MediaPeriodImpl mediaPeriodImpl, LoadingInfo loadingInfo) {
            MediaPeriodImpl mediaPeriodImpl2 = this.f42955h;
            if (mediaPeriodImpl2 != null && !mediaPeriodImpl.equals(mediaPeriodImpl2)) {
                for (Pair pair : this.f42952d.values()) {
                    mediaPeriodImpl2.f42941d.m36034u((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.m36265l0(mediaPeriodImpl2, (MediaLoadData) pair.second, this.f42954g));
                    mediaPeriodImpl.f42941d.m36021A((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.m36265l0(mediaPeriodImpl, (MediaLoadData) pair.second, this.f42954g));
                }
            }
            this.f42955h = mediaPeriodImpl;
            return this.f42950b.mo35129b(loadingInfo.m33832a().m33839f(m36277q(mediaPeriodImpl, loadingInfo.f40670a)).m33837d());
        }

        /* JADX INFO: renamed from: j */
        public void m36293j(MediaPeriodImpl mediaPeriodImpl, long j3, boolean z2) {
            this.f42950b.discardBuffer(ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodImpl.f42940c, this.f42954g), z2);
        }

        /* JADX INFO: renamed from: l */
        public long m36294l(MediaPeriodImpl mediaPeriodImpl, long j3, SeekParameters seekParameters) {
            return ServerSideAdInsertionUtil.m36307b(this.f42950b.mo35131d(ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodImpl.f42940c, this.f42954g), seekParameters), mediaPeriodImpl.f42940c, this.f42954g);
        }

        /* JADX INFO: renamed from: m */
        public long m36295m(MediaPeriodImpl mediaPeriodImpl) {
            return m36276o(mediaPeriodImpl, this.f42950b.getBufferedPositionUs());
        }

        /* JADX INFO: renamed from: n */
        public MediaPeriodImpl m36296n(MediaLoadData mediaLoadData) {
            if (mediaLoadData == null || mediaLoadData.f42646f == C16907C.TIME_UNSET) {
                return null;
            }
            for (int i3 = 0; i3 < this.f42951c.size(); i3++) {
                MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) this.f42951c.get(i3);
                if (mediaPeriodImpl.f42946j) {
                    long jM36307b = ServerSideAdInsertionUtil.m36307b(Util.m32936G0(mediaLoadData.f42646f), mediaPeriodImpl.f42940c, this.f42954g);
                    long jM36267n0 = ServerSideAdInsertionMediaSource.m36267n0(mediaPeriodImpl, this.f42954g);
                    if (jM36307b >= 0 && jM36307b < jM36267n0) {
                        return mediaPeriodImpl;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: p */
        public long m36297p(MediaPeriodImpl mediaPeriodImpl) {
            return m36276o(mediaPeriodImpl, this.f42950b.getNextLoadPositionUs());
        }

        /* JADX INFO: renamed from: r */
        public TrackGroupArray m36298r() {
            return this.f42950b.getTrackGroups();
        }

        /* JADX INFO: renamed from: s */
        public boolean m36299s(MediaPeriodImpl mediaPeriodImpl) {
            return mediaPeriodImpl.equals(this.f42955h) && this.f42950b.isLoading();
        }

        /* JADX INFO: renamed from: t */
        public boolean m36300t(int i3) {
            return ((SampleStream) Util.m32999i(this.f42959l[i3])).isReady();
        }

        /* JADX INFO: renamed from: u */
        public boolean m36301u() {
            return this.f42951c.isEmpty();
        }

        /* JADX INFO: renamed from: w */
        public void m36302w(int i3) {
            ((SampleStream) Util.m32999i(this.f42959l[i3])).maybeThrowError();
        }

        /* JADX INFO: renamed from: x */
        public void m36303x() {
            this.f42950b.maybeThrowPrepareError();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void mo33809h(MediaPeriod mediaPeriod) {
            MediaPeriodImpl mediaPeriodImpl = this.f42955h;
            if (mediaPeriodImpl == null) {
                return;
            }
            ((MediaPeriod.Callback) Assertions.m32644e(mediaPeriodImpl.f42943g)).mo33809h(this.f42955h);
        }

        /* JADX INFO: renamed from: z */
        public void m36305z(MediaPeriodImpl mediaPeriodImpl, MediaLoadData mediaLoadData) {
            int iM36275k = m36275k(mediaLoadData);
            if (iM36275k != -1) {
                this.f42960m[iM36275k] = mediaLoadData;
                mediaPeriodImpl.f42945i[iM36275k] = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static MediaLoadData m36265l0(MediaPeriodImpl mediaPeriodImpl, MediaLoadData mediaLoadData, AdPlaybackState adPlaybackState) {
        return new MediaLoadData(mediaLoadData.f42641a, mediaLoadData.f42642b, mediaLoadData.f42643c, mediaLoadData.f42644d, mediaLoadData.f42645e, m36266m0(mediaLoadData.f42646f, mediaPeriodImpl, adPlaybackState), m36266m0(mediaLoadData.f42647g, mediaPeriodImpl, adPlaybackState));
    }

    /* JADX INFO: renamed from: m0 */
    private static long m36266m0(long j3, MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long jM32936G0 = Util.m32936G0(j3);
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.f42940c;
        return Util.m33016n1(mediaPeriodId.m36008c() ? ServerSideAdInsertionUtil.m36308c(jM32936G0, mediaPeriodId.f42655b, mediaPeriodId.f42656c, adPlaybackState) : ServerSideAdInsertionUtil.m36309d(jM32936G0, -1, adPlaybackState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static long m36267n0(MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.f42940c;
        if (mediaPeriodId.m36008c()) {
            AdPlaybackState.AdGroup adGroupM31735d = adPlaybackState.m31735d(mediaPeriodId.f42655b);
            if (adGroupM31735d.f38806c == -1) {
                return 0L;
            }
            return adGroupM31735d.f38810h[mediaPeriodId.f42656c];
        }
        int i3 = mediaPeriodId.f42658e;
        if (i3 == -1) {
            return Long.MAX_VALUE;
        }
        long j3 = adPlaybackState.m31735d(i3).f38805b;
        if (j3 == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    /* JADX INFO: renamed from: o0 */
    private MediaPeriodImpl m36268o0(MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData, boolean z2) {
        if (mediaPeriodId == null) {
            return null;
        }
        List listMo80227s = this.f42932k.mo80227s((Object) new Pair(Long.valueOf(mediaPeriodId.f42657d), mediaPeriodId.f42654a));
        if (listMo80227s.isEmpty()) {
            return null;
        }
        if (z2) {
            SharedMediaPeriod sharedMediaPeriod = (SharedMediaPeriod) Iterables.m80393i(listMo80227s);
            return sharedMediaPeriod.f42955h != null ? sharedMediaPeriod.f42955h : (MediaPeriodImpl) Iterables.m80393i(sharedMediaPeriod.f42951c);
        }
        for (int i3 = 0; i3 < listMo80227s.size(); i3++) {
            MediaPeriodImpl mediaPeriodImplM36296n = ((SharedMediaPeriod) listMo80227s.get(i3)).m36296n(mediaLoadData);
            if (mediaPeriodImplM36296n != null) {
                return mediaPeriodImplM36296n;
            }
        }
        return (MediaPeriodImpl) ((SharedMediaPeriod) listMo80227s.get(0)).f42951c.get(0);
    }

    /* JADX INFO: renamed from: p0 */
    private void m36269p0() {
        SharedMediaPeriod sharedMediaPeriod = this.f42937p;
        if (sharedMediaPeriod != null) {
            sharedMediaPeriod.m36285G(this.f42931j);
            this.f42937p = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) mediaPeriod;
        mediaPeriodImpl.f42939b.m36286H(mediaPeriodImpl);
        if (mediaPeriodImpl.f42939b.m36301u()) {
            this.f42932k.remove(new Pair(Long.valueOf(mediaPeriodImpl.f42940c.f42657d), mediaPeriodImpl.f42940c.f42654a), mediaPeriodImpl.f42939b);
            if (this.f42932k.isEmpty()) {
                this.f42937p = mediaPeriodImpl.f42939b;
            } else {
                mediaPeriodImpl.f42939b.m36285G(this.f42931j);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: B */
    public void mo33965B(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42933l.m36031r(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM36268o0.f42939b.m36279A(loadEventInfo);
            mediaPeriodImplM36268o0.f42941d.m36031r(loadEventInfo, m36265l0(mediaPeriodImplM36268o0, mediaLoadData, (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42938q.get(mediaPeriodImplM36268o0.f42940c.f42654a))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: D */
    public void mo33966D(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42933l.m36028i(mediaLoadData);
        } else {
            mediaPeriodImplM36268o0.f42939b.m36305z(mediaPeriodImplM36268o0, mediaLoadData);
            mediaPeriodImplM36268o0.f42941d.m36028i(m36265l0(mediaPeriodImplM36268o0, mediaLoadData, (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42938q.get(mediaPeriodImplM36268o0.f42940c.f42654a))));
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: F */
    public void mo33967F(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, null, false);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42934m.m34985m();
        } else {
            mediaPeriodImplM36268o0.f42942f.m34985m();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: H */
    public void mo33968H(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42933l.m36024D(mediaLoadData);
        } else {
            mediaPeriodImplM36268o0.f42941d.m36024D(m36265l0(mediaPeriodImplM36268o0, mediaLoadData, (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42938q.get(mediaPeriodImplM36268o0.f42940c.f42654a))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: K */
    public void mo33969K(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42933l.m36021A(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM36268o0.f42939b.m36280B(loadEventInfo, mediaLoadData);
            mediaPeriodImplM36268o0.f42941d.m36021A(loadEventInfo, m36265l0(mediaPeriodImplM36268o0, mediaLoadData, (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42938q.get(mediaPeriodImplM36268o0.f42940c.f42654a))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        SharedMediaPeriod sharedMediaPeriod;
        Pair pair = new Pair(Long.valueOf(mediaPeriodId.f42657d), mediaPeriodId.f42654a);
        SharedMediaPeriod sharedMediaPeriod2 = this.f42937p;
        boolean z2 = false;
        if (sharedMediaPeriod2 != null) {
            if (sharedMediaPeriod2.f42953f.equals(mediaPeriodId.f42654a)) {
                sharedMediaPeriod = this.f42937p;
                this.f42932k.put(pair, sharedMediaPeriod);
                z2 = true;
            } else {
                this.f42937p.m36285G(this.f42931j);
                sharedMediaPeriod = null;
            }
            this.f42937p = null;
        } else {
            sharedMediaPeriod = null;
        }
        if (sharedMediaPeriod == null && ((sharedMediaPeriod = (SharedMediaPeriod) Iterables.m80394j(this.f42932k.mo80227s((Object) pair), null)) == null || !sharedMediaPeriod.m36291f(mediaPeriodId, j3))) {
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42938q.get(mediaPeriodId.f42654a));
            SharedMediaPeriod sharedMediaPeriod3 = new SharedMediaPeriod(this.f42931j.mo35147L(new MediaSource.MediaPeriodId(mediaPeriodId.f42654a, mediaPeriodId.f42657d), allocator, ServerSideAdInsertionUtil.m36310e(j3, mediaPeriodId, adPlaybackState)), mediaPeriodId.f42654a, adPlaybackState);
            this.f42932k.put(pair, sharedMediaPeriod3);
            sharedMediaPeriod = sharedMediaPeriod3;
        }
        MediaPeriodImpl mediaPeriodImpl = new MediaPeriodImpl(sharedMediaPeriod, mediaPeriodId, m35863b0(mediaPeriodId), m35861Z(mediaPeriodId));
        sharedMediaPeriod.m36290e(mediaPeriodImpl);
        if (z2 && sharedMediaPeriod.f42958k.length > 0) {
            mediaPeriodImpl.seekToUs(j3);
        }
        return mediaPeriodImpl;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: M */
    public void mo33970M(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, null, true);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42934m.m34983k(i4);
        } else {
            mediaPeriodImplM36268o0.f42942f.m34983k(i4);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: N */
    public /* synthetic */ void mo33971N(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        AbstractC2785j.m35035a(this, i3, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
    /* JADX INFO: renamed from: P */
    public void mo33985P(MediaSource mediaSource, Timeline timeline) {
        AdPlaybackStateUpdater adPlaybackStateUpdater = this.f42935n;
        if ((adPlaybackStateUpdater == null || !adPlaybackStateUpdater.m36270a(timeline)) && !this.f42938q.isEmpty()) {
            m35868h0(new ServerSideAdInsertionTimeline(timeline, this.f42938q));
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: Q */
    public void mo33972Q(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, null, false);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42934m.m34981i();
        } else {
            mediaPeriodImplM36268o0.f42942f.m34981i();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: R */
    public void mo33973R(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, null, false);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42934m.m34984l(exc);
        } else {
            mediaPeriodImplM36268o0.f42942f.m34984l(exc);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public void mo35148U(MediaItem mediaItem) {
        this.f42931j.mo35148U(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: V */
    public void mo33974V(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42933l.m36034u(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM36268o0.f42939b.m36279A(loadEventInfo);
            mediaPeriodImplM36268o0.f42941d.m36034u(loadEventInfo, m36265l0(mediaPeriodImplM36268o0, mediaLoadData, (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42938q.get(mediaPeriodImplM36268o0.f42940c.f42654a))));
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: W */
    public void mo33975W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, null, false);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42934m.m34982j();
        } else {
            mediaPeriodImplM36268o0.f42942f.m34982j();
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: c0 */
    protected void mo35864c0() {
        m36269p0();
        this.f42931j.mo35859X(this);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: d0 */
    protected void mo35865d0() {
        this.f42931j.mo35858T(this);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        Handler handlerM33032v = Util.m33032v();
        synchronized (this) {
            this.f42936o = handlerM33032v;
        }
        this.f42931j.mo35871t(handlerM33032v, this);
        this.f42931j.mo35872y(handlerM33032v, this);
        this.f42931j.mo35857S(this, transferListener, m35866e0());
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f42931j.getMediaItem();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        m36269p0();
        synchronized (this) {
            this.f42936o = null;
        }
        this.f42931j.mo35854E(this);
        this.f42931j.mo35855I(this);
        this.f42931j.mo35856O(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        this.f42931j.maybeThrowSourceInfoRefreshError();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: u */
    public void mo33976u(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, null, false);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42934m.m34980h();
        } else {
            mediaPeriodImplM36268o0.f42942f.m34980h();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: z */
    public void mo33977z(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
        MediaPeriodImpl mediaPeriodImplM36268o0 = m36268o0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM36268o0 == null) {
            this.f42933l.m36037x(loadEventInfo, mediaLoadData, iOException, z2);
            return;
        }
        if (z2) {
            mediaPeriodImplM36268o0.f42939b.m36279A(loadEventInfo);
        }
        mediaPeriodImplM36268o0.f42941d.m36037x(loadEventInfo, m36265l0(mediaPeriodImplM36268o0, mediaLoadData, (AdPlaybackState) Assertions.m32644e((AdPlaybackState) this.f42938q.get(mediaPeriodImplM36268o0.f42940c.f42654a))), iOException, z2);
    }
}
