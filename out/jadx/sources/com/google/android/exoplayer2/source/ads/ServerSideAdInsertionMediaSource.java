package com.google.android.exoplayer2.source.ads;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.AbstractC9845j;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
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

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class ServerSideAdInsertionMediaSource extends BaseMediaSource implements MediaSource.MediaSourceCaller, MediaSourceEventListener, DrmSessionEventListener {

    /* JADX INFO: renamed from: j */
    private final MediaSource f77368j;

    /* JADX INFO: renamed from: k */
    private final ListMultimap f77369k;

    /* JADX INFO: renamed from: l */
    private final MediaSourceEventListener.EventDispatcher f77370l;

    /* JADX INFO: renamed from: m */
    private final DrmSessionEventListener.EventDispatcher f77371m;

    /* JADX INFO: renamed from: n */
    private final AdPlaybackStateUpdater f77372n;

    /* JADX INFO: renamed from: o */
    private Handler f77373o;

    /* JADX INFO: renamed from: p */
    private SharedMediaPeriod f77374p;

    /* JADX INFO: renamed from: q */
    private ImmutableMap f77375q;

    /* JADX INFO: loaded from: classes.dex */
    public interface AdPlaybackStateUpdater {
        /* JADX INFO: renamed from: a */
        boolean m71119a(Timeline timeline);
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class MediaPeriodImpl implements MediaPeriod {

        /* JADX INFO: renamed from: b */
        public final SharedMediaPeriod f77376b;

        /* JADX INFO: renamed from: c */
        public final MediaSource.MediaPeriodId f77377c;

        /* JADX INFO: renamed from: d */
        public final MediaSourceEventListener.EventDispatcher f77378d;

        /* JADX INFO: renamed from: f */
        public final DrmSessionEventListener.EventDispatcher f77379f;

        /* JADX INFO: renamed from: g */
        public MediaPeriod.Callback f77380g;

        /* JADX INFO: renamed from: h */
        public long f77381h;

        /* JADX INFO: renamed from: i */
        public boolean[] f77382i = new boolean[0];

        /* JADX INFO: renamed from: j */
        public boolean f77383j;

        public MediaPeriodImpl(SharedMediaPeriod sharedMediaPeriod, MediaSource.MediaPeriodId mediaPeriodId, MediaSourceEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener.EventDispatcher eventDispatcher2) {
            this.f77376b = sharedMediaPeriod;
            this.f77377c = mediaPeriodId;
            this.f77378d = eventDispatcher;
            this.f77379f = eventDispatcher2;
        }

        /* JADX INFO: renamed from: a */
        public void m71120a() {
            MediaPeriod.Callback callback = this.f77380g;
            if (callback != null) {
                callback.mo67545g(this);
            }
            this.f77383j = true;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: b */
        public long mo70674b(long j3, SeekParameters seekParameters) {
            return this.f77376b.m71143l(this, j3, seekParameters);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean continueLoading(long j3) {
            return this.f77376b.m71141i(this, j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: d */
        public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            if (this.f77382i.length == 0) {
                this.f77382i = new boolean[sampleStreamArr.length];
            }
            return this.f77376b.m71137J(this, exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void discardBuffer(long j3, boolean z2) {
            this.f77376b.m71142j(this, j3, z2);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: f */
        public void mo70676f(MediaPeriod.Callback callback, long j3) {
            this.f77380g = callback;
            this.f77376b.m71130C(this, j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return this.f77376b.m71144m(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return this.f77376b.m71146p(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return this.f77376b.m71147r();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
            return this.f77376b.m71148s(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void maybeThrowPrepareError() {
            this.f77376b.m71152x();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long readDiscontinuity() {
            return this.f77376b.m71132E(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public void reevaluateBuffer(long j3) {
            this.f77376b.m71133F(this, j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long seekToUs(long j3) {
            return this.f77376b.m71136I(this, j3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final MediaPeriodImpl f77384b;

        /* JADX INFO: renamed from: c */
        private final int f77385c;

        public SampleStreamImpl(MediaPeriodImpl mediaPeriodImpl, int i3) {
            this.f77384b = mediaPeriodImpl;
            this.f77385c = i3;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            MediaPeriodImpl mediaPeriodImpl = this.f77384b;
            return mediaPeriodImpl.f77376b.m71131D(mediaPeriodImpl, this.f77385c, formatHolder, decoderInputBuffer, i3);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return this.f77384b.f77376b.m71149t(this.f77385c);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() {
            this.f77384b.f77376b.m71151w(this.f77385c);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            MediaPeriodImpl mediaPeriodImpl = this.f77384b;
            return mediaPeriodImpl.f77376b.m71138K(mediaPeriodImpl, this.f77385c, j3);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ServerSideAdInsertionTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: i */
        private final ImmutableMap f77386i;

        public ServerSideAdInsertionTimeline(Timeline timeline, ImmutableMap immutableMap) {
            super(timeline);
            Assertions.m73588g(timeline.mo68033t() == 1);
            Timeline.Period period = new Timeline.Period();
            for (int i3 = 0; i3 < timeline.mo68032m(); i3++) {
                timeline.mo67159k(i3, period, true);
                Assertions.m73588g(immutableMap.containsKey(Assertions.m73586e(period.f74233c)));
            }
            this.f77386i = immutableMap;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            super.mo67159k(i3, period, true);
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77386i.get(period.f74233c));
            long j3 = period.f74235f;
            long jM71158d = j3 == C16907C.TIME_UNSET ? adPlaybackState.f77322f : ServerSideAdInsertionUtil.m71158d(j3, -1, adPlaybackState);
            Timeline.Period period2 = new Timeline.Period();
            long jM71158d2 = 0;
            for (int i4 = 0; i4 < i3 + 1; i4++) {
                this.f77001h.mo67159k(i4, period2, true);
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77386i.get(period2.f74233c));
                if (i4 == 0) {
                    jM71158d2 = -ServerSideAdInsertionUtil.m71158d(-period2.m68280r(), -1, adPlaybackState2);
                }
                if (i4 != i3) {
                    jM71158d2 += ServerSideAdInsertionUtil.m71158d(period2.f74235f, -1, adPlaybackState2);
                }
            }
            period.m68286x(period.f74232b, period.f74233c, period.f74234d, jM71158d, jM71158d2, adPlaybackState, period.f74237h);
            return period;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            super.mo67163s(i3, window, j3);
            Timeline.Period period = new Timeline.Period();
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77386i.get(Assertions.m73586e(mo67159k(window.f74274q, period, true).f74233c)));
            long jM71158d = ServerSideAdInsertionUtil.m71158d(window.f74276s, -1, adPlaybackState);
            if (window.f74273p == C16907C.TIME_UNSET) {
                long j4 = adPlaybackState.f77322f;
                if (j4 != C16907C.TIME_UNSET) {
                    window.f74273p = j4 - jM71158d;
                }
            } else {
                Timeline.Period periodMo67159k = super.mo67159k(window.f74275r, period, true);
                long j5 = periodMo67159k.f74236g;
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77386i.get(periodMo67159k.f74233c));
                Timeline.Period periodM68257j = m68257j(window.f74275r, period);
                window.f74273p = periodM68257j.f74236g + ServerSideAdInsertionUtil.m71158d(window.f74273p - j5, -1, adPlaybackState2);
            }
            window.f74276s = jM71158d;
            return window;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class SharedMediaPeriod implements MediaPeriod.Callback {

        /* JADX INFO: renamed from: b */
        private final MediaPeriod f77387b;

        /* JADX INFO: renamed from: f */
        private final Object f77390f;

        /* JADX INFO: renamed from: g */
        private AdPlaybackState f77391g;

        /* JADX INFO: renamed from: h */
        private MediaPeriodImpl f77392h;

        /* JADX INFO: renamed from: i */
        private boolean f77393i;

        /* JADX INFO: renamed from: j */
        private boolean f77394j;

        /* JADX INFO: renamed from: c */
        private final List f77388c = new ArrayList();

        /* JADX INFO: renamed from: d */
        private final Map f77389d = new HashMap();

        /* JADX INFO: renamed from: k */
        public ExoTrackSelection[] f77395k = new ExoTrackSelection[0];

        /* JADX INFO: renamed from: l */
        public SampleStream[] f77396l = new SampleStream[0];

        /* JADX INFO: renamed from: m */
        public MediaLoadData[] f77397m = new MediaLoadData[0];

        public SharedMediaPeriod(MediaPeriod mediaPeriod, Object obj, AdPlaybackState adPlaybackState) {
            this.f77387b = mediaPeriod;
            this.f77390f = obj;
            this.f77391g = adPlaybackState;
        }

        /* JADX INFO: renamed from: k */
        private int m71124k(MediaLoadData mediaLoadData) {
            String str;
            if (mediaLoadData.f77045c == null) {
                return -1;
            }
            int i3 = 0;
            while (true) {
                ExoTrackSelection[] exoTrackSelectionArr = this.f77395k;
                if (i3 >= exoTrackSelectionArr.length) {
                    return -1;
                }
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
                if (exoTrackSelection != null) {
                    TrackGroup trackGroup = exoTrackSelection.getTrackGroup();
                    boolean z2 = mediaLoadData.f77044b == 0 && trackGroup.equals(m71147r().m71037b(0));
                    for (int i4 = 0; i4 < trackGroup.f77296b; i4++) {
                        Format formatM71032c = trackGroup.m71032c(i4);
                        if (formatM71032c.equals(mediaLoadData.f77045c) || (z2 && (str = formatM71032c.f73586b) != null && str.equals(mediaLoadData.f77045c.f73586b))) {
                            return i3;
                        }
                    }
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: o */
        private long m71125o(MediaPeriodImpl mediaPeriodImpl, long j3) {
            if (j3 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            long jM71156b = ServerSideAdInsertionUtil.m71156b(j3, mediaPeriodImpl.f77377c, this.f77391g);
            if (jM71156b >= ServerSideAdInsertionMediaSource.m71116m0(mediaPeriodImpl, this.f77391g)) {
                return Long.MIN_VALUE;
            }
            return jM71156b;
        }

        /* JADX INFO: renamed from: q */
        private long m71126q(MediaPeriodImpl mediaPeriodImpl, long j3) {
            long j4 = mediaPeriodImpl.f77381h;
            return j3 < j4 ? ServerSideAdInsertionUtil.m71159e(j4, mediaPeriodImpl.f77377c, this.f77391g) - (mediaPeriodImpl.f77381h - j3) : ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodImpl.f77377c, this.f77391g);
        }

        /* JADX INFO: renamed from: v */
        private void m71127v(MediaPeriodImpl mediaPeriodImpl, int i3) {
            MediaLoadData mediaLoadData;
            boolean[] zArr = mediaPeriodImpl.f77382i;
            if (zArr[i3] || (mediaLoadData = this.f77397m[i3]) == null) {
                return;
            }
            zArr[i3] = true;
            mediaPeriodImpl.f77378d.m70829i(ServerSideAdInsertionMediaSource.m71114k0(mediaPeriodImpl, mediaLoadData, this.f77391g));
        }

        /* JADX INFO: renamed from: A */
        public void m71128A(LoadEventInfo loadEventInfo) {
            this.f77389d.remove(Long.valueOf(loadEventInfo.f77008a));
        }

        /* JADX INFO: renamed from: B */
        public void m71129B(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            this.f77389d.put(Long.valueOf(loadEventInfo.f77008a), Pair.create(loadEventInfo, mediaLoadData));
        }

        /* JADX INFO: renamed from: C */
        public void m71130C(MediaPeriodImpl mediaPeriodImpl, long j3) {
            mediaPeriodImpl.f77381h = j3;
            if (this.f77393i) {
                if (this.f77394j) {
                    mediaPeriodImpl.m71120a();
                }
            } else {
                this.f77393i = true;
                this.f77387b.mo70676f(this, ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodImpl.f77377c, this.f77391g));
            }
        }

        /* JADX INFO: renamed from: D */
        public int m71131D(MediaPeriodImpl mediaPeriodImpl, int i3, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i4) {
            long jM71144m = m71144m(mediaPeriodImpl);
            int iMo70681a = ((SampleStream) Util.m74036j(this.f77396l[i3])).mo70681a(formatHolder, decoderInputBuffer, i4 | 5);
            long jM71125o = m71125o(mediaPeriodImpl, decoderInputBuffer.f75034h);
            if ((iMo70681a == -4 && jM71125o == Long.MIN_VALUE) || (iMo70681a == -3 && jM71144m == Long.MIN_VALUE && !decoderInputBuffer.f75033g)) {
                m71127v(mediaPeriodImpl, i3);
                decoderInputBuffer.mo69043b();
                decoderInputBuffer.m69042a(4);
                return -4;
            }
            if (iMo70681a == -4) {
                m71127v(mediaPeriodImpl, i3);
                ((SampleStream) Util.m74036j(this.f77396l[i3])).mo70681a(formatHolder, decoderInputBuffer, i4);
                decoderInputBuffer.f75034h = jM71125o;
            }
            return iMo70681a;
        }

        /* JADX INFO: renamed from: E */
        public long m71132E(MediaPeriodImpl mediaPeriodImpl) {
            if (!mediaPeriodImpl.equals(this.f77388c.get(0))) {
                return C16907C.TIME_UNSET;
            }
            long discontinuity = this.f77387b.readDiscontinuity();
            return discontinuity == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : ServerSideAdInsertionUtil.m71156b(discontinuity, mediaPeriodImpl.f77377c, this.f77391g);
        }

        /* JADX INFO: renamed from: F */
        public void m71133F(MediaPeriodImpl mediaPeriodImpl, long j3) {
            this.f77387b.reevaluateBuffer(m71126q(mediaPeriodImpl, j3));
        }

        /* JADX INFO: renamed from: G */
        public void m71134G(MediaSource mediaSource) {
            mediaSource.mo70685N(this.f77387b);
        }

        /* JADX INFO: renamed from: H */
        public void m71135H(MediaPeriodImpl mediaPeriodImpl) {
            if (mediaPeriodImpl.equals(this.f77392h)) {
                this.f77392h = null;
                this.f77389d.clear();
            }
            this.f77388c.remove(mediaPeriodImpl);
        }

        /* JADX INFO: renamed from: I */
        public long m71136I(MediaPeriodImpl mediaPeriodImpl, long j3) {
            return ServerSideAdInsertionUtil.m71156b(this.f77387b.seekToUs(ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodImpl.f77377c, this.f77391g)), mediaPeriodImpl.f77377c, this.f77391g);
        }

        /* JADX INFO: renamed from: J */
        public long m71137J(MediaPeriodImpl mediaPeriodImpl, ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            mediaPeriodImpl.f77381h = j3;
            if (!mediaPeriodImpl.equals(this.f77388c.get(0))) {
                for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
                    ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
                    boolean z2 = true;
                    if (exoTrackSelection != null) {
                        if (zArr[i3] && sampleStreamArr[i3] != null) {
                            z2 = false;
                        }
                        zArr2[i3] = z2;
                        if (z2) {
                            sampleStreamArr[i3] = Util.m74015c(this.f77395k[i3], exoTrackSelection) ? new SampleStreamImpl(mediaPeriodImpl, i3) : new EmptySampleStream();
                        }
                    } else {
                        sampleStreamArr[i3] = null;
                        zArr2[i3] = true;
                    }
                }
                return j3;
            }
            this.f77395k = (ExoTrackSelection[]) Arrays.copyOf(exoTrackSelectionArr, exoTrackSelectionArr.length);
            long jM71159e = ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodImpl.f77377c, this.f77391g);
            SampleStream[] sampleStreamArr2 = this.f77396l;
            SampleStream[] sampleStreamArr3 = sampleStreamArr2.length == 0 ? new SampleStream[exoTrackSelectionArr.length] : (SampleStream[]) Arrays.copyOf(sampleStreamArr2, sampleStreamArr2.length);
            long jMo70675d = this.f77387b.mo70675d(exoTrackSelectionArr, zArr, sampleStreamArr3, zArr2, jM71159e);
            this.f77396l = (SampleStream[]) Arrays.copyOf(sampleStreamArr3, sampleStreamArr3.length);
            this.f77397m = (MediaLoadData[]) Arrays.copyOf(this.f77397m, sampleStreamArr3.length);
            for (int i4 = 0; i4 < sampleStreamArr3.length; i4++) {
                if (sampleStreamArr3[i4] == null) {
                    sampleStreamArr[i4] = null;
                    this.f77397m[i4] = null;
                } else if (sampleStreamArr[i4] == null || zArr2[i4]) {
                    sampleStreamArr[i4] = new SampleStreamImpl(mediaPeriodImpl, i4);
                    this.f77397m[i4] = null;
                }
            }
            return ServerSideAdInsertionUtil.m71156b(jMo70675d, mediaPeriodImpl.f77377c, this.f77391g);
        }

        /* JADX INFO: renamed from: K */
        public int m71138K(MediaPeriodImpl mediaPeriodImpl, int i3, long j3) {
            return ((SampleStream) Util.m74036j(this.f77396l[i3])).skipData(ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodImpl.f77377c, this.f77391g));
        }

        /* JADX INFO: renamed from: f */
        public void m71139f(MediaPeriodImpl mediaPeriodImpl) {
            this.f77388c.add(mediaPeriodImpl);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: g */
        public void mo67545g(MediaPeriod mediaPeriod) {
            this.f77394j = true;
            for (int i3 = 0; i3 < this.f77388c.size(); i3++) {
                ((MediaPeriodImpl) this.f77388c.get(i3)).m71120a();
            }
        }

        /* JADX INFO: renamed from: h */
        public boolean m71140h(MediaSource.MediaPeriodId mediaPeriodId, long j3) {
            MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) Iterables.m80393i(this.f77388c);
            return ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodId, this.f77391g) == ServerSideAdInsertionUtil.m71159e(ServerSideAdInsertionMediaSource.m71116m0(mediaPeriodImpl, this.f77391g), mediaPeriodImpl.f77377c, this.f77391g);
        }

        /* JADX INFO: renamed from: i */
        public boolean m71141i(MediaPeriodImpl mediaPeriodImpl, long j3) {
            MediaPeriodImpl mediaPeriodImpl2 = this.f77392h;
            if (mediaPeriodImpl2 != null && !mediaPeriodImpl.equals(mediaPeriodImpl2)) {
                for (Pair pair : this.f77389d.values()) {
                    mediaPeriodImpl2.f77378d.m70835u((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.m71114k0(mediaPeriodImpl2, (MediaLoadData) pair.second, this.f77391g));
                    mediaPeriodImpl.f77378d.m70822A((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.m71114k0(mediaPeriodImpl, (MediaLoadData) pair.second, this.f77391g));
                }
            }
            this.f77392h = mediaPeriodImpl;
            return this.f77387b.continueLoading(m71126q(mediaPeriodImpl, j3));
        }

        /* JADX INFO: renamed from: j */
        public void m71142j(MediaPeriodImpl mediaPeriodImpl, long j3, boolean z2) {
            this.f77387b.discardBuffer(ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodImpl.f77377c, this.f77391g), z2);
        }

        /* JADX INFO: renamed from: l */
        public long m71143l(MediaPeriodImpl mediaPeriodImpl, long j3, SeekParameters seekParameters) {
            return ServerSideAdInsertionUtil.m71156b(this.f77387b.mo70674b(ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodImpl.f77377c, this.f77391g), seekParameters), mediaPeriodImpl.f77377c, this.f77391g);
        }

        /* JADX INFO: renamed from: m */
        public long m71144m(MediaPeriodImpl mediaPeriodImpl) {
            return m71125o(mediaPeriodImpl, this.f77387b.getBufferedPositionUs());
        }

        /* JADX INFO: renamed from: n */
        public MediaPeriodImpl m71145n(MediaLoadData mediaLoadData) {
            if (mediaLoadData == null || mediaLoadData.f77048f == C16907C.TIME_UNSET) {
                return null;
            }
            for (int i3 = 0; i3 < this.f77388c.size(); i3++) {
                MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) this.f77388c.get(i3);
                if (mediaPeriodImpl.f77383j) {
                    long jM71156b = ServerSideAdInsertionUtil.m71156b(Util.m73960B0(mediaLoadData.f77048f), mediaPeriodImpl.f77377c, this.f77391g);
                    long jM71116m0 = ServerSideAdInsertionMediaSource.m71116m0(mediaPeriodImpl, this.f77391g);
                    if (jM71156b >= 0 && jM71156b < jM71116m0) {
                        return mediaPeriodImpl;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: p */
        public long m71146p(MediaPeriodImpl mediaPeriodImpl) {
            return m71125o(mediaPeriodImpl, this.f77387b.getNextLoadPositionUs());
        }

        /* JADX INFO: renamed from: r */
        public TrackGroupArray m71147r() {
            return this.f77387b.getTrackGroups();
        }

        /* JADX INFO: renamed from: s */
        public boolean m71148s(MediaPeriodImpl mediaPeriodImpl) {
            return mediaPeriodImpl.equals(this.f77392h) && this.f77387b.isLoading();
        }

        /* JADX INFO: renamed from: t */
        public boolean m71149t(int i3) {
            return ((SampleStream) Util.m74036j(this.f77396l[i3])).isReady();
        }

        /* JADX INFO: renamed from: u */
        public boolean m71150u() {
            return this.f77388c.isEmpty();
        }

        /* JADX INFO: renamed from: w */
        public void m71151w(int i3) {
            ((SampleStream) Util.m74036j(this.f77396l[i3])).maybeThrowError();
        }

        /* JADX INFO: renamed from: x */
        public void m71152x() {
            this.f77387b.maybeThrowPrepareError();
        }

        @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void mo67543e(MediaPeriod mediaPeriod) {
            MediaPeriodImpl mediaPeriodImpl = this.f77392h;
            if (mediaPeriodImpl == null) {
                return;
            }
            ((MediaPeriod.Callback) Assertions.m73586e(mediaPeriodImpl.f77380g)).mo67543e(this.f77392h);
        }

        /* JADX INFO: renamed from: z */
        public void m71154z(MediaPeriodImpl mediaPeriodImpl, MediaLoadData mediaLoadData) {
            int iM71124k = m71124k(mediaLoadData);
            if (iM71124k != -1) {
                this.f77397m[iM71124k] = mediaLoadData;
                mediaPeriodImpl.f77382i[iM71124k] = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static MediaLoadData m71114k0(MediaPeriodImpl mediaPeriodImpl, MediaLoadData mediaLoadData, AdPlaybackState adPlaybackState) {
        return new MediaLoadData(mediaLoadData.f77043a, mediaLoadData.f77044b, mediaLoadData.f77045c, mediaLoadData.f77046d, mediaLoadData.f77047e, m71115l0(mediaLoadData.f77048f, mediaPeriodImpl, adPlaybackState), m71115l0(mediaLoadData.f77049g, mediaPeriodImpl, adPlaybackState));
    }

    /* JADX INFO: renamed from: l0 */
    private static long m71115l0(long j3, MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long jM73960B0 = Util.m73960B0(j3);
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.f77377c;
        return Util.m74032h1(mediaPeriodId.m70807c() ? ServerSideAdInsertionUtil.m71157c(jM73960B0, mediaPeriodId.f77056b, mediaPeriodId.f77057c, adPlaybackState) : ServerSideAdInsertionUtil.m71158d(jM73960B0, -1, adPlaybackState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static long m71116m0(MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.f77377c;
        if (mediaPeriodId.m70807c()) {
            AdPlaybackState.AdGroup adGroupM71050d = adPlaybackState.m71050d(mediaPeriodId.f77056b);
            if (adGroupM71050d.f77335c == -1) {
                return 0L;
            }
            return adGroupM71050d.f77339h[mediaPeriodId.f77057c];
        }
        int i3 = mediaPeriodId.f77059e;
        if (i3 == -1) {
            return Long.MAX_VALUE;
        }
        long j3 = adPlaybackState.m71050d(i3).f77334b;
        if (j3 == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    /* JADX INFO: renamed from: n0 */
    private MediaPeriodImpl m71117n0(MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData, boolean z2) {
        if (mediaPeriodId == null) {
            return null;
        }
        List listMo80227s = this.f77369k.mo80227s((Object) new Pair(Long.valueOf(mediaPeriodId.f77058d), mediaPeriodId.f77055a));
        if (listMo80227s.isEmpty()) {
            return null;
        }
        if (z2) {
            SharedMediaPeriod sharedMediaPeriod = (SharedMediaPeriod) Iterables.m80393i(listMo80227s);
            return sharedMediaPeriod.f77392h != null ? sharedMediaPeriod.f77392h : (MediaPeriodImpl) Iterables.m80393i(sharedMediaPeriod.f77388c);
        }
        for (int i3 = 0; i3 < listMo80227s.size(); i3++) {
            MediaPeriodImpl mediaPeriodImplM71145n = ((SharedMediaPeriod) listMo80227s.get(i3)).m71145n(mediaLoadData);
            if (mediaPeriodImplM71145n != null) {
                return mediaPeriodImplM71145n;
            }
        }
        return (MediaPeriodImpl) ((SharedMediaPeriod) listMo80227s.get(0)).f77388c.get(0);
    }

    /* JADX INFO: renamed from: o0 */
    private void m71118o0() {
        SharedMediaPeriod sharedMediaPeriod = this.f77374p;
        if (sharedMediaPeriod != null) {
            sharedMediaPeriod.m71134G(this.f77368j);
            this.f77374p = null;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: A */
    public void mo67944A(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, null, true);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77371m.m69205k(i4);
        } else {
            mediaPeriodImplM71117n0.f77379f.m69205k(i4);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: B */
    public void mo67945B(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77370l.m70838x(loadEventInfo, mediaLoadData, iOException, z2);
            return;
        }
        if (z2) {
            mediaPeriodImplM71117n0.f77376b.m71128A(loadEventInfo);
        }
        mediaPeriodImplM71117n0.f77378d.m70838x(loadEventInfo, m71114k0(mediaPeriodImplM71117n0, mediaLoadData, (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77375q.get(mediaPeriodImplM71117n0.f77377c.f77055a))), iOException, z2);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: C */
    public void mo67946C(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, null, false);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77371m.m69204j();
        } else {
            mediaPeriodImplM71117n0.f77379f.m69204j();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: D */
    public void mo67947D(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77370l.m70829i(mediaLoadData);
        } else {
            mediaPeriodImplM71117n0.f77376b.m71154z(mediaPeriodImplM71117n0, mediaLoadData);
            mediaPeriodImplM71117n0.f77378d.m70829i(m71114k0(mediaPeriodImplM71117n0, mediaLoadData, (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77375q.get(mediaPeriodImplM71117n0.f77377c.f77055a))));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        SharedMediaPeriod sharedMediaPeriod;
        Pair pair = new Pair(Long.valueOf(mediaPeriodId.f77058d), mediaPeriodId.f77055a);
        SharedMediaPeriod sharedMediaPeriod2 = this.f77374p;
        boolean z2 = false;
        if (sharedMediaPeriod2 != null) {
            if (sharedMediaPeriod2.f77390f.equals(mediaPeriodId.f77055a)) {
                sharedMediaPeriod = this.f77374p;
                this.f77369k.put(pair, sharedMediaPeriod);
                z2 = true;
            } else {
                this.f77374p.m71134G(this.f77368j);
                sharedMediaPeriod = null;
            }
            this.f77374p = null;
        } else {
            sharedMediaPeriod = null;
        }
        if (sharedMediaPeriod == null && ((sharedMediaPeriod = (SharedMediaPeriod) Iterables.m80394j(this.f77369k.mo80227s((Object) pair), null)) == null || !sharedMediaPeriod.m71140h(mediaPeriodId, j3))) {
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77375q.get(mediaPeriodId.f77055a));
            SharedMediaPeriod sharedMediaPeriod3 = new SharedMediaPeriod(this.f77368j.mo70684E(new MediaSource.MediaPeriodId(mediaPeriodId.f77055a, mediaPeriodId.f77058d), allocator, ServerSideAdInsertionUtil.m71159e(j3, mediaPeriodId, adPlaybackState)), mediaPeriodId.f77055a, adPlaybackState);
            this.f77369k.put(pair, sharedMediaPeriod3);
            sharedMediaPeriod = sharedMediaPeriod3;
        }
        MediaPeriodImpl mediaPeriodImpl = new MediaPeriodImpl(sharedMediaPeriod, mediaPeriodId, m70656a0(mediaPeriodId), m70654Y(mediaPeriodId));
        sharedMediaPeriod.m71139f(mediaPeriodImpl);
        if (z2 && sharedMediaPeriod.f77395k.length > 0) {
            mediaPeriodImpl.seekToUs(j3);
        }
        return mediaPeriodImpl;
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: G */
    public void mo67948G(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77370l.m70822A(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM71117n0.f77376b.m71129B(loadEventInfo, mediaLoadData);
            mediaPeriodImplM71117n0.f77378d.m70822A(loadEventInfo, m71114k0(mediaPeriodImplM71117n0, mediaLoadData, (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77375q.get(mediaPeriodImplM71117n0.f77377c.f77055a))));
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: L */
    public void mo67949L(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, null, false);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77371m.m69203i();
        } else {
            mediaPeriodImplM71117n0.f77379f.m69203i();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: M */
    public /* synthetic */ void mo67950M(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        AbstractC9845j.m69255a(this, i3, mediaPeriodId);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) mediaPeriod;
        mediaPeriodImpl.f77376b.m71135H(mediaPeriodImpl);
        if (mediaPeriodImpl.f77376b.m71150u()) {
            this.f77369k.remove(new Pair(Long.valueOf(mediaPeriodImpl.f77377c.f77058d), mediaPeriodImpl.f77377c.f77055a), mediaPeriodImpl.f77376b);
            if (this.f77369k.isEmpty()) {
                this.f77374p = mediaPeriodImpl.f77376b;
            } else {
                mediaPeriodImpl.f77376b.m71134G(this.f77368j);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: Q */
    public void mo67951Q(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, null, false);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77371m.m69206l(exc);
        } else {
            mediaPeriodImplM71117n0.f77379f.m69206l(exc);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: V */
    public void mo67952V(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77370l.m70835u(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM71117n0.f77376b.m71128A(loadEventInfo);
            mediaPeriodImplM71117n0.f77378d.m70835u(loadEventInfo, m71114k0(mediaPeriodImplM71117n0, mediaLoadData, (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77375q.get(mediaPeriodImplM71117n0.f77377c.f77055a))));
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: W */
    public void mo67953W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, null, false);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77371m.m69207m();
        } else {
            mediaPeriodImplM71117n0.f77379f.m69207m();
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: b0 */
    protected void mo70657b0() {
        m71118o0();
        this.f77368j.mo70650S(this);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: c0 */
    protected void mo70658c0() {
        this.f77368j.mo70649O(this);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        Handler handlerM74062w = Util.m74062w();
        synchronized (this) {
            this.f77373o = handlerM74062w;
        }
        this.f77368j.mo70647J(handlerM74062w, this);
        this.f77368j.mo70651T(handlerM74062w, this);
        this.f77368j.mo70648K(this, transferListener, m70659d0());
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77368j.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        m71118o0();
        synchronized (this) {
            this.f77373o = null;
        }
        this.f77368j.mo70666u(this);
        this.f77368j.mo70667v(this);
        this.f77368j.mo70652U(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        this.f77368j.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: t */
    public void mo67954t(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77370l.m70832r(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM71117n0.f77376b.m71128A(loadEventInfo);
            mediaPeriodImplM71117n0.f77378d.m70832r(loadEventInfo, m71114k0(mediaPeriodImplM71117n0, mediaLoadData, (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77375q.get(mediaPeriodImplM71117n0.f77377c.f77055a))));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: x */
    public void mo67955x(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77370l.m70825D(mediaLoadData);
        } else {
            mediaPeriodImplM71117n0.f77378d.m70825D(m71114k0(mediaPeriodImplM71117n0, mediaLoadData, (AdPlaybackState) Assertions.m73586e((AdPlaybackState) this.f77375q.get(mediaPeriodImplM71117n0.f77377c.f77055a))));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    /* JADX INFO: renamed from: y */
    public void mo67964y(MediaSource mediaSource, Timeline timeline) {
        AdPlaybackStateUpdater adPlaybackStateUpdater = this.f77372n;
        if ((adPlaybackStateUpdater == null || !adPlaybackStateUpdater.m71119a(timeline)) && !this.f77375q.isEmpty()) {
            m70662g0(new ServerSideAdInsertionTimeline(timeline, this.f77375q));
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: z */
    public void mo67956z(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM71117n0 = m71117n0(mediaPeriodId, null, false);
        if (mediaPeriodImplM71117n0 == null) {
            this.f77371m.m69202h();
        } else {
            mediaPeriodImplM71117n0.f77379f.m69202h();
        }
    }
}
