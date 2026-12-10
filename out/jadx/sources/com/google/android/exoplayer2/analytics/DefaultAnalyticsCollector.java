package com.google.android.exoplayer2.analytics;

import android.util.SparseArray;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.drm.AbstractC9845j;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.json.C14244x8;
import com.json.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class DefaultAnalyticsCollector implements AnalyticsCollector {

    /* JADX INFO: renamed from: b */
    private final Clock f74315b;

    /* JADX INFO: renamed from: c */
    private final Timeline.Period f74316c;

    /* JADX INFO: renamed from: d */
    private final Timeline.Window f74317d;

    /* JADX INFO: renamed from: f */
    private final MediaPeriodQueueTracker f74318f;

    /* JADX INFO: renamed from: g */
    private final SparseArray f74319g;

    /* JADX INFO: renamed from: h */
    private ListenerSet f74320h;

    /* JADX INFO: renamed from: i */
    private Player f74321i;

    /* JADX INFO: renamed from: j */
    private boolean f74322j;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class MediaPeriodQueueTracker {

        /* JADX INFO: renamed from: a */
        private final Timeline.Period f74323a;

        /* JADX INFO: renamed from: b */
        private ImmutableList f74324b;

        /* JADX INFO: renamed from: c */
        private ImmutableMap f74325c;

        /* JADX INFO: renamed from: d */
        private MediaSource.MediaPeriodId f74326d;

        /* JADX INFO: renamed from: e */
        private MediaSource.MediaPeriodId f74327e;

        /* JADX INFO: renamed from: f */
        private MediaSource.MediaPeriodId f74328f;

        /* JADX INFO: renamed from: a */
        private void m68546a(ImmutableMap.Builder builder, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            if (mediaPeriodId == null) {
                return;
            }
            if (timeline.mo67156f(mediaPeriodId.f77055a) != -1) {
                builder.mo80170g(mediaPeriodId, timeline);
                return;
            }
            Timeline timeline2 = (Timeline) this.f74325c.get(mediaPeriodId);
            if (timeline2 != null) {
                builder.mo80170g(mediaPeriodId, timeline2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        private static MediaSource.MediaPeriodId m68547b(Player player, ImmutableList immutableList, MediaSource.MediaPeriodId mediaPeriodId, Timeline.Period period) {
            Timeline currentTimeline = player.getCurrentTimeline();
            int currentPeriodIndex = player.getCurrentPeriodIndex();
            Object objMo67162q = currentTimeline.m68261u() ? null : currentTimeline.mo67162q(currentPeriodIndex);
            int iM68269g = (player.isPlayingAd() || currentTimeline.m68261u()) ? -1 : currentTimeline.m68257j(currentPeriodIndex, period).m68269g(Util.m73960B0(player.getCurrentPosition()) - period.m68280r());
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                MediaSource.MediaPeriodId mediaPeriodId2 = (MediaSource.MediaPeriodId) immutableList.get(i3);
                if (m68548h(mediaPeriodId2, objMo67162q, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), iM68269g)) {
                    return mediaPeriodId2;
                }
            }
            if (immutableList.isEmpty() && mediaPeriodId != null) {
                if (m68548h(mediaPeriodId, objMo67162q, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), iM68269g)) {
                    return mediaPeriodId;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        private static boolean m68548h(MediaSource.MediaPeriodId mediaPeriodId, Object obj, boolean z2, int i3, int i4, int i5) {
            if (mediaPeriodId.f77055a.equals(obj)) {
                return (z2 && mediaPeriodId.f77056b == i3 && mediaPeriodId.f77057c == i4) || (!z2 && mediaPeriodId.f77056b == -1 && mediaPeriodId.f77059e == i5);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: l */
        private void m68549l(Timeline timeline) {
            ImmutableMap.Builder builderM80231a = ImmutableMap.m80231a();
            if (this.f74324b.isEmpty()) {
                m68546a(builderM80231a, this.f74327e, timeline);
                if (!Objects.m79272a(this.f74328f, this.f74327e)) {
                    m68546a(builderM80231a, this.f74328f, timeline);
                }
                if (!Objects.m79272a(this.f74326d, this.f74327e) && !Objects.m79272a(this.f74326d, this.f74328f)) {
                    m68546a(builderM80231a, this.f74326d, timeline);
                }
            } else {
                for (int i3 = 0; i3 < this.f74324b.size(); i3++) {
                    m68546a(builderM80231a, (MediaSource.MediaPeriodId) this.f74324b.get(i3), timeline);
                }
                if (!this.f74324b.contains(this.f74326d)) {
                    m68546a(builderM80231a, this.f74326d, timeline);
                }
            }
            this.f74325c = builderM80231a.mo80169d();
        }

        /* JADX INFO: renamed from: c */
        public MediaSource.MediaPeriodId m68550c() {
            return this.f74326d;
        }

        /* JADX INFO: renamed from: d */
        public MediaSource.MediaPeriodId m68551d() {
            if (this.f74324b.isEmpty()) {
                return null;
            }
            return (MediaSource.MediaPeriodId) Iterables.m80393i(this.f74324b);
        }

        /* JADX INFO: renamed from: e */
        public Timeline m68552e(MediaSource.MediaPeriodId mediaPeriodId) {
            return (Timeline) this.f74325c.get(mediaPeriodId);
        }

        /* JADX INFO: renamed from: f */
        public MediaSource.MediaPeriodId m68553f() {
            return this.f74327e;
        }

        /* JADX INFO: renamed from: g */
        public MediaSource.MediaPeriodId m68554g() {
            return this.f74328f;
        }

        /* JADX INFO: renamed from: i */
        public void m68555i(Player player) {
            this.f74326d = m68547b(player, this.f74324b, this.f74327e, this.f74323a);
        }

        /* JADX INFO: renamed from: j */
        public void m68556j(List list, MediaSource.MediaPeriodId mediaPeriodId, Player player) {
            this.f74324b = ImmutableList.m80205u(list);
            if (!list.isEmpty()) {
                this.f74327e = (MediaSource.MediaPeriodId) list.get(0);
                this.f74328f = (MediaSource.MediaPeriodId) Assertions.m73586e(mediaPeriodId);
            }
            if (this.f74326d == null) {
                this.f74326d = m68547b(player, this.f74324b, this.f74327e, this.f74323a);
            }
            m68549l(player.getCurrentTimeline());
        }

        /* JADX INFO: renamed from: k */
        public void m68557k(Player player) {
            this.f74326d = m68547b(player, this.f74324b, this.f74327e, this.f74323a);
            m68549l(player.getCurrentTimeline());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1 */
    public static /* synthetic */ void m68451Q1(AnalyticsListener.EventTime eventTime, int i3, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, AnalyticsListener analyticsListener) {
        analyticsListener.mo68370d0(eventTime, i3);
        analyticsListener.mo68344H(eventTime, positionInfo, positionInfo2, i3);
    }

    /* JADX INFO: renamed from: T0 */
    private AnalyticsListener.EventTime m68456T0(MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m73586e(this.f74321i);
        Timeline timelineM68552e = mediaPeriodId == null ? null : this.f74318f.m68552e(mediaPeriodId);
        if (mediaPeriodId != null && timelineM68552e != null) {
            return m68544S0(timelineM68552e, timelineM68552e.mo67160l(mediaPeriodId.f77055a, this.f74316c).f74234d, mediaPeriodId);
        }
        int currentMediaItemIndex = this.f74321i.getCurrentMediaItemIndex();
        Timeline currentTimeline = this.f74321i.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.mo68033t()) {
            currentTimeline = Timeline.f74221b;
        }
        return m68544S0(currentTimeline, currentMediaItemIndex, null);
    }

    /* JADX INFO: renamed from: U0 */
    private AnalyticsListener.EventTime m68459U0() {
        return m68456T0(this.f74318f.m68551d());
    }

    /* JADX INFO: renamed from: V0 */
    private AnalyticsListener.EventTime m68461V0(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m73586e(this.f74321i);
        if (mediaPeriodId != null) {
            return this.f74318f.m68552e(mediaPeriodId) != null ? m68456T0(mediaPeriodId) : m68544S0(Timeline.f74221b, i3, mediaPeriodId);
        }
        Timeline currentTimeline = this.f74321i.getCurrentTimeline();
        if (i3 >= currentTimeline.mo68033t()) {
            currentTimeline = Timeline.f74221b;
        }
        return m68544S0(currentTimeline, i3, null);
    }

    /* JADX INFO: renamed from: W0 */
    private AnalyticsListener.EventTime m68463W0() {
        return m68456T0(this.f74318f.m68553f());
    }

    /* JADX INFO: renamed from: X0 */
    private AnalyticsListener.EventTime m68466X0() {
        return m68456T0(this.f74318f.m68554g());
    }

    /* JADX INFO: renamed from: Y0 */
    private AnalyticsListener.EventTime m68469Y0(PlaybackException playbackException) {
        MediaPeriodId mediaPeriodId;
        return (!(playbackException instanceof ExoPlaybackException) || (mediaPeriodId = ((ExoPlaybackException) playbackException).f73407p) == null) ? m68543R0() : m68456T0(new MediaSource.MediaPeriodId(mediaPeriodId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static /* synthetic */ void m68481c1(AnalyticsListener.EventTime eventTime, String str, long j3, long j4, AnalyticsListener analyticsListener) {
        analyticsListener.mo68354R(eventTime, str, j3);
        analyticsListener.mo68337A(eventTime, str, j4, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d2 */
    public static /* synthetic */ void m68485d2(AnalyticsListener.EventTime eventTime, String str, long j3, long j4, AnalyticsListener analyticsListener) {
        analyticsListener.mo68394p0(eventTime, str, j3);
        analyticsListener.mo68393p(eventTime, str, j4, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static /* synthetic */ void m68493g1(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, AnalyticsListener analyticsListener) {
        analyticsListener.mo68384k0(eventTime, format);
        analyticsListener.mo68396q0(eventTime, format, decoderReuseEvaluation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i2 */
    public static /* synthetic */ void m68500i2(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, AnalyticsListener analyticsListener) {
        analyticsListener.mo68379i(eventTime, format);
        analyticsListener.mo68357U(eventTime, format, decoderReuseEvaluation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j2 */
    public static /* synthetic */ void m68503j2(AnalyticsListener.EventTime eventTime, VideoSize videoSize, AnalyticsListener analyticsListener) {
        analyticsListener.mo68382j0(eventTime, videoSize);
        analyticsListener.mo68368c0(eventTime, videoSize.f80862b, videoSize.f80863c, videoSize.f80864d, videoSize.f80865f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u1 */
    public static /* synthetic */ void m68530u1(AnalyticsListener.EventTime eventTime, int i3, AnalyticsListener analyticsListener) {
        analyticsListener.mo68361Y(eventTime);
        analyticsListener.mo68349M(eventTime, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public static /* synthetic */ void m68540y1(AnalyticsListener.EventTime eventTime, boolean z2, AnalyticsListener analyticsListener) {
        analyticsListener.mo68351O(eventTime, z2);
        analyticsListener.mo68400s0(eventTime, z2);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: A */
    public final void mo67944A(int i3, MediaSource.MediaPeriodId mediaPeriodId, final int i4) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1022, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.s
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68530u1(eventTimeM68461V0, i4, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: B */
    public final void mo67945B(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1003, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.d
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68371e(eventTimeM68461V0, loadEventInfo, mediaLoadData, iOException, z2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: C */
    public final void mo67946C(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.y0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68365b(eventTimeM68461V0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: D */
    public final void mo67947D(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1004, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.c
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68342F(eventTimeM68461V0, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: G */
    public final void mo67948G(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1000, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.t0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68405w(eventTimeM68461V0, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: L */
    public final void mo67949L(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.v
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68362Z(eventTimeM68461V0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: M */
    public /* synthetic */ void mo67950M(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        AbstractC9845j.m69255a(this, i3, mediaPeriodId);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: Q */
    public final void mo67951Q(int i3, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1024, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.q
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68350N(eventTimeM68461V0, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: R */
    public final void mo68319R(List list, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f74318f.m68556j(list, mediaPeriodId, (Player) Assertions.m73586e(this.f74321i));
    }

    /* JADX INFO: renamed from: R0 */
    protected final AnalyticsListener.EventTime m68543R0() {
        return m68456T0(this.f74318f.m68550c());
    }

    /* JADX INFO: renamed from: S0 */
    protected final AnalyticsListener.EventTime m68544S0(Timeline timeline, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaSource.MediaPeriodId mediaPeriodId2 = timeline.m68261u() ? null : mediaPeriodId;
        long jElapsedRealtime = this.f74315b.elapsedRealtime();
        boolean z2 = timeline.equals(this.f74321i.getCurrentTimeline()) && i3 == this.f74321i.getCurrentMediaItemIndex();
        long jM68290d = 0;
        if (mediaPeriodId2 == null || !mediaPeriodId2.m70807c()) {
            if (z2) {
                jM68290d = this.f74321i.getContentPosition();
            } else if (!timeline.m68261u()) {
                jM68290d = timeline.m68260r(i3, this.f74317d).m68290d();
            }
        } else if (z2 && this.f74321i.getCurrentAdGroupIndex() == mediaPeriodId2.f77056b && this.f74321i.getCurrentAdIndexInAdGroup() == mediaPeriodId2.f77057c) {
            jM68290d = this.f74321i.getCurrentPosition();
        }
        return new AnalyticsListener.EventTime(jElapsedRealtime, timeline, i3, mediaPeriodId2, jM68290d, this.f74321i.getCurrentTimeline(), this.f74321i.getCurrentMediaItemIndex(), this.f74318f.m68550c(), this.f74321i.getCurrentPosition(), this.f74321i.getTotalBufferedDuration());
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: V */
    public final void mo67952V(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1001, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.m1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68390n0(eventTimeM68461V0, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: W */
    public final void mo67953W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.k
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68407y(eventTimeM68461V0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: a */
    public final void mo68320a(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, C14244x8.f104565j, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.n
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68387m(eventTimeM68466X0, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: b */
    public final void mo68321b(final String str) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1019, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.t
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68348L(eventTimeM68466X0, str);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: c */
    public final void mo68322c(final String str) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1012, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.i
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68392o0(eventTimeM68466X0, str);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: d */
    public final void mo68323d(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.k1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68341E(eventTimeM68466X0, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: e */
    public final void mo68324e(final long j3, final int i3) {
        final AnalyticsListener.EventTime eventTimeM68463W0 = m68463W0();
        m68545l2(eventTimeM68463W0, 1021, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.o
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68363a(eventTimeM68463W0, j3, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: f */
    public final void mo68325f(final long j3) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1010, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.j
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68381j(eventTimeM68466X0, j3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: g */
    public final void mo68326g(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.j1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68397r(eventTimeM68466X0, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: h */
    public final void mo68327h(final Object obj, final long j3) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 26, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.z
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj2) {
                ((AnalyticsListener) obj2).mo68346J(eventTimeM68466X0, obj, j3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: i */
    public final void mo68328i(final int i3, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1011, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.c0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68408z(eventTimeM68466X0, i3, j3, j4);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: j */
    public final void mo68329j(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1009, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.l1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68493g1(eventTimeM68466X0, format, decoderReuseEvaluation, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: k */
    public final void mo68330k(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1007, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.r
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68369d(eventTimeM68466X0, decoderCounters);
            }
        });
    }

    /* JADX INFO: renamed from: l2 */
    protected final void m68545l2(AnalyticsListener.EventTime eventTime, int i3, ListenerSet.Event event) {
        this.f74319g.put(i3, eventTime);
        this.f74320h.m73730g(i3, event);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: m */
    public final void mo68331m(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1017, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.e
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68500i2(eventTimeM68466X0, format, decoderReuseEvaluation, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: n */
    public final void mo68332n(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM68463W0 = m68463W0();
        m68545l2(eventTimeM68463W0, 1020, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.i0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68404v(eventTimeM68463W0, decoderCounters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: o */
    public final void mo68333o(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM68463W0 = m68463W0();
        m68545l2(eventTimeM68463W0, C14244x8.f104564i, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.h
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68376g0(eventTimeM68463W0, decoderCounters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onAudioAttributesChanged(final AudioAttributes audioAttributes) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 20, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.f1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68338B(eventTimeM68466X0, audioAttributes);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    public final void onAudioDecoderInitialized(final String str, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1008, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.m
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68481c1(eventTimeM68466X0, str, j4, j3, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onAvailableCommandsChanged(final Player.Commands commands) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 13, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.l0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68345I(eventTimeM68543R0, commands);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener
    public final void onBandwidthSample(final int i3, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM68459U0 = m68459U0();
        m68545l2(eventTimeM68459U0, 1006, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.x
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68364a0(eventTimeM68459U0, i3, j3, j4);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onCues(final CueGroup cueGroup) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 27, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.k0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68372e0(eventTimeM68543R0, cueGroup);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onCues(final List list) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 27, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.q0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68391o(eventTimeM68543R0, list);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onDeviceInfoChanged(final DeviceInfo deviceInfo) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 29, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.h1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68347K(eventTimeM68543R0, deviceInfo);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onDeviceVolumeChanged(final int i3, final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 30, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.z0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68366b0(eventTimeM68543R0, i3, z2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    public final void onDroppedFrames(final int i3, final long j3) {
        final AnalyticsListener.EventTime eventTimeM68463W0 = m68463W0();
        m68545l2(eventTimeM68463W0, 1018, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.l
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68385l(eventTimeM68463W0, i3, j3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onIsLoadingChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 3, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.w
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68540y1(eventTimeM68543R0, z2, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onIsPlayingChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 7, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.a0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68340D(eventTimeM68543R0, z2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onLoadingChanged(boolean z2) {
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onMaxSeekToPreviousPositionChanged(final long j3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 18, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.i1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68402t0(eventTimeM68543R0, j3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onMediaItemTransition(final MediaItem mediaItem, final int i3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.j0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68399s(eventTimeM68543R0, mediaItem, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onMediaMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 14, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.d0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68352P(eventTimeM68543R0, mediaMetadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onMetadata(final Metadata metadata) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 28, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.a1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68373f(eventTimeM68543R0, metadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlayWhenReadyChanged(final boolean z2, final int i3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 5, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.u
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68356T(eventTimeM68543R0, z2, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlaybackParametersChanged(final PlaybackParameters playbackParameters) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 12, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.e0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68374f0(eventTimeM68543R0, playbackParameters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlaybackStateChanged(final int i3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 4, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.m0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68377h(eventTimeM68543R0, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlaybackSuppressionReasonChanged(final int i3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 6, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.u0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68367c(eventTimeM68543R0, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlayerError(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeM68469Y0 = m68469Y0(playbackException);
        m68545l2(eventTimeM68469Y0, 10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.h0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68406x(eventTimeM68469Y0, playbackException);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPlayerErrorChanged(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeM68469Y0 = m68469Y0(playbackException);
        m68545l2(eventTimeM68469Y0, 10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.s0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68353Q(eventTimeM68469Y0, playbackException);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlayerStateChanged(final boolean z2, final int i3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, -1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.f0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68375g(eventTimeM68543R0, z2, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPlaylistMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 15, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.g1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68398r0(eventTimeM68543R0, mediaMetadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPositionDiscontinuity(int i3) {
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPositionDiscontinuity(final Player.PositionInfo positionInfo, final Player.PositionInfo positionInfo2, final int i3) {
        if (i3 == 1) {
            this.f74322j = false;
        }
        this.f74318f.m68555i((Player) Assertions.m73586e(this.f74321i));
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 11, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.v0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68451Q1(eventTimeM68543R0, i3, positionInfo, positionInfo2, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onRenderedFirstFrame() {
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onRepeatModeChanged(final int i3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 8, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.p0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68380i0(eventTimeM68543R0, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onSeekBackIncrementChanged(final long j3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 16, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.c1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68403u(eventTimeM68543R0, j3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onSeekForwardIncrementChanged(final long j3) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 17, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.b1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68395q(eventTimeM68543R0, j3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onShuffleModeEnabledChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 9, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.b0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68383k(eventTimeM68543R0, z2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onSkipSilenceEnabledChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 23, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.d1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68389n(eventTimeM68466X0, z2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onSurfaceSizeChanged(final int i3, final int i4) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 24, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.g0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68355S(eventTimeM68466X0, i3, i4);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onTimelineChanged(Timeline timeline, final int i3) {
        this.f74318f.m68557k((Player) Assertions.m73586e(this.f74321i));
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 0, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.w0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68358V(eventTimeM68543R0, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onTrackSelectionParametersChanged(final TrackSelectionParameters trackSelectionParameters) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 19, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.o0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68401t(eventTimeM68543R0, trackSelectionParameters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onTracksChanged(final Tracks tracks) {
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        m68545l2(eventTimeM68543R0, 2, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.r0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68360X(eventTimeM68543R0, tracks);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    public final void onVideoDecoderInitialized(final String str, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, C14244x8.f104567l, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.g
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68485d2(eventTimeM68466X0, str, j4, j3, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onVideoSizeChanged(final VideoSize videoSize) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 25, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.y
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m68503j2(eventTimeM68466X0, videoSize, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onVolumeChanged(final float f3) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 22, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.x0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68388m0(eventTimeM68466X0, f3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: p */
    public final void mo68334p(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM68466X0 = m68466X0();
        m68545l2(eventTimeM68466X0, 1015, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.f
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68378h0(eventTimeM68466X0, decoderCounters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: q */
    public final void mo68335q() {
        if (this.f74322j) {
            return;
        }
        final AnalyticsListener.EventTime eventTimeM68543R0 = m68543R0();
        this.f74322j = true;
        m68545l2(eventTimeM68543R0, -1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.b
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68359W(eventTimeM68543R0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: t */
    public final void mo67954t(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1002, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.e1
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68339C(eventTimeM68461V0, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: w */
    public void mo68336w(AnalyticsListener analyticsListener) {
        Assertions.m73586e(analyticsListener);
        this.f74320h.m73726b(analyticsListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* JADX INFO: renamed from: x */
    public final void mo67955x(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1005, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.p
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68343G(eventTimeM68461V0, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: z */
    public final void mo67956z(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM68461V0 = m68461V0(i3, mediaPeriodId);
        m68545l2(eventTimeM68461V0, 1023, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.analytics.n0
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo68386l0(eventTimeM68461V0);
            }
        });
    }
}
