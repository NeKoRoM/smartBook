package androidx.media3.exoplayer.analytics;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.AbstractC2785j;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.json.C14244x8;
import com.json.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public class DefaultAnalyticsCollector implements AnalyticsCollector {

    /* JADX INFO: renamed from: b */
    private final Clock f40851b;

    /* JADX INFO: renamed from: c */
    private final Timeline.Period f40852c;

    /* JADX INFO: renamed from: d */
    private final Timeline.Window f40853d;

    /* JADX INFO: renamed from: f */
    private final MediaPeriodQueueTracker f40854f;

    /* JADX INFO: renamed from: g */
    private final SparseArray f40855g;

    /* JADX INFO: renamed from: h */
    private ListenerSet f40856h;

    /* JADX INFO: renamed from: i */
    private Player f40857i;

    /* JADX INFO: renamed from: j */
    private HandlerWrapper f40858j;

    /* JADX INFO: renamed from: k */
    private boolean f40859k;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class MediaPeriodQueueTracker {

        /* JADX INFO: renamed from: a */
        private final Timeline.Period f40860a;

        /* JADX INFO: renamed from: b */
        private ImmutableList f40861b = ImmutableList.m80208z();

        /* JADX INFO: renamed from: c */
        private ImmutableMap f40862c = ImmutableMap.m80234p();

        /* JADX INFO: renamed from: d */
        private MediaSource.MediaPeriodId f40863d;

        /* JADX INFO: renamed from: e */
        private MediaSource.MediaPeriodId f40864e;

        /* JADX INFO: renamed from: f */
        private MediaSource.MediaPeriodId f40865f;

        public MediaPeriodQueueTracker(Timeline.Period period) {
            this.f40860a = period;
        }

        /* JADX INFO: renamed from: b */
        private void m34304b(ImmutableMap.Builder builder, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            if (mediaPeriodId == null) {
                return;
            }
            if (timeline.mo32281f(mediaPeriodId.f42654a) != -1) {
                builder.mo80170g(mediaPeriodId, timeline);
                return;
            }
            Timeline timeline2 = (Timeline) this.f40862c.get(mediaPeriodId);
            if (timeline2 != null) {
                builder.mo80170g(mediaPeriodId, timeline2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        private static MediaSource.MediaPeriodId m34305c(Player player, ImmutableList immutableList, MediaSource.MediaPeriodId mediaPeriodId, Timeline.Period period) {
            Timeline currentTimeline = player.getCurrentTimeline();
            int currentPeriodIndex = player.getCurrentPeriodIndex();
            Object objMo32288q = currentTimeline.m32362u() ? null : currentTimeline.mo32288q(currentPeriodIndex);
            int iM32370g = (player.isPlayingAd() || currentTimeline.m32362u()) ? -1 : currentTimeline.m32358j(currentPeriodIndex, period).m32370g(Util.m32936G0(player.getCurrentPosition()) - period.m32381r());
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                MediaSource.MediaPeriodId mediaPeriodId2 = (MediaSource.MediaPeriodId) immutableList.get(i3);
                if (m34306i(mediaPeriodId2, objMo32288q, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), iM32370g)) {
                    return mediaPeriodId2;
                }
            }
            if (immutableList.isEmpty() && mediaPeriodId != null) {
                if (m34306i(mediaPeriodId, objMo32288q, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), iM32370g)) {
                    return mediaPeriodId;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        private static boolean m34306i(MediaSource.MediaPeriodId mediaPeriodId, Object obj, boolean z2, int i3, int i4, int i5) {
            if (mediaPeriodId.f42654a.equals(obj)) {
                return (z2 && mediaPeriodId.f42655b == i3 && mediaPeriodId.f42656c == i4) || (!z2 && mediaPeriodId.f42655b == -1 && mediaPeriodId.f42658e == i5);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: m */
        private void m34307m(Timeline timeline) {
            ImmutableMap.Builder builderM80231a = ImmutableMap.m80231a();
            if (this.f40861b.isEmpty()) {
                m34304b(builderM80231a, this.f40864e, timeline);
                if (!Objects.m79272a(this.f40865f, this.f40864e)) {
                    m34304b(builderM80231a, this.f40865f, timeline);
                }
                if (!Objects.m79272a(this.f40863d, this.f40864e) && !Objects.m79272a(this.f40863d, this.f40865f)) {
                    m34304b(builderM80231a, this.f40863d, timeline);
                }
            } else {
                for (int i3 = 0; i3 < this.f40861b.size(); i3++) {
                    m34304b(builderM80231a, (MediaSource.MediaPeriodId) this.f40861b.get(i3), timeline);
                }
                if (!this.f40861b.contains(this.f40863d)) {
                    m34304b(builderM80231a, this.f40863d, timeline);
                }
            }
            this.f40862c = builderM80231a.mo80169d();
        }

        /* JADX INFO: renamed from: d */
        public MediaSource.MediaPeriodId m34308d() {
            return this.f40863d;
        }

        /* JADX INFO: renamed from: e */
        public MediaSource.MediaPeriodId m34309e() {
            if (this.f40861b.isEmpty()) {
                return null;
            }
            return (MediaSource.MediaPeriodId) Iterables.m80393i(this.f40861b);
        }

        /* JADX INFO: renamed from: f */
        public Timeline m34310f(MediaSource.MediaPeriodId mediaPeriodId) {
            return (Timeline) this.f40862c.get(mediaPeriodId);
        }

        /* JADX INFO: renamed from: g */
        public MediaSource.MediaPeriodId m34311g() {
            return this.f40864e;
        }

        /* JADX INFO: renamed from: h */
        public MediaSource.MediaPeriodId m34312h() {
            return this.f40865f;
        }

        /* JADX INFO: renamed from: j */
        public void m34313j(Player player) {
            this.f40863d = m34305c(player, this.f40861b, this.f40864e, this.f40860a);
        }

        /* JADX INFO: renamed from: k */
        public void m34314k(List list, MediaSource.MediaPeriodId mediaPeriodId, Player player) {
            this.f40861b = ImmutableList.m80205u(list);
            if (!list.isEmpty()) {
                this.f40864e = (MediaSource.MediaPeriodId) list.get(0);
                this.f40865f = (MediaSource.MediaPeriodId) Assertions.m32644e(mediaPeriodId);
            }
            if (this.f40863d == null) {
                this.f40863d = m34305c(player, this.f40861b, this.f40864e, this.f40860a);
            }
            m34307m(player.getCurrentTimeline());
        }

        /* JADX INFO: renamed from: l */
        public void m34315l(Player player) {
            this.f40863d = m34305c(player, this.f40861b, this.f40864e, this.f40860a);
            m34307m(player.getCurrentTimeline());
        }
    }

    public DefaultAnalyticsCollector(Clock clock) {
        this.f40851b = (Clock) Assertions.m32644e(clock);
        this.f40856h = new ListenerSet(Util.m32957R(), clock, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.exoplayer.analytics.r0
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            /* JADX INFO: renamed from: a */
            public final void mo32755a(Object obj, FlagSet flagSet) {
                DefaultAnalyticsCollector.m34242i1((AnalyticsListener) obj, flagSet);
            }
        });
        Timeline.Period period = new Timeline.Period();
        this.f40852c = period;
        this.f40853d = new Timeline.Window();
        this.f40854f = new MediaPeriodQueueTracker(period);
        this.f40855g = new SparseArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1 */
    public static /* synthetic */ void m34169G1(AnalyticsListener.EventTime eventTime, int i3, AnalyticsListener analyticsListener) {
        analyticsListener.mo34128o0(eventTime);
        analyticsListener.mo34129p(eventTime, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static /* synthetic */ void m34179K1(AnalyticsListener.EventTime eventTime, boolean z2, AnalyticsListener analyticsListener) {
        analyticsListener.mo34148z(eventTime, z2);
        analyticsListener.mo34087N(eventTime, z2);
    }

    /* JADX INFO: renamed from: c1 */
    private AnalyticsListener.EventTime m34224c1(MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m32644e(this.f40857i);
        Timeline timelineM34310f = mediaPeriodId == null ? null : this.f40854f.m34310f(mediaPeriodId);
        if (mediaPeriodId != null && timelineM34310f != null) {
            return m34302b1(timelineM34310f, timelineM34310f.mo32285l(mediaPeriodId.f42654a, this.f40852c).f39477d, mediaPeriodId);
        }
        int currentMediaItemIndex = this.f40857i.getCurrentMediaItemIndex();
        Timeline currentTimeline = this.f40857i.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.mo32290t()) {
            currentTimeline = Timeline.f39464b;
        }
        return m34302b1(currentTimeline, currentMediaItemIndex, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c2 */
    public static /* synthetic */ void m34225c2(AnalyticsListener.EventTime eventTime, int i3, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, AnalyticsListener analyticsListener) {
        analyticsListener.mo34103c(eventTime, i3);
        analyticsListener.mo34102b0(eventTime, positionInfo, positionInfo2, i3);
    }

    /* JADX INFO: renamed from: d1 */
    private AnalyticsListener.EventTime m34227d1() {
        return m34224c1(this.f40854f.m34309e());
    }

    /* JADX INFO: renamed from: e1 */
    private AnalyticsListener.EventTime m34230e1(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m32644e(this.f40857i);
        if (mediaPeriodId != null) {
            return this.f40854f.m34310f(mediaPeriodId) != null ? m34224c1(mediaPeriodId) : m34302b1(Timeline.f39464b, i3, mediaPeriodId);
        }
        Timeline currentTimeline = this.f40857i.getCurrentTimeline();
        if (i3 >= currentTimeline.mo32290t()) {
            currentTimeline = Timeline.f39464b;
        }
        return m34302b1(currentTimeline, i3, null);
    }

    /* JADX INFO: renamed from: f1 */
    private AnalyticsListener.EventTime m34233f1() {
        return m34224c1(this.f40854f.m34311g());
    }

    /* JADX INFO: renamed from: g1 */
    private AnalyticsListener.EventTime m34236g1() {
        return m34224c1(this.f40854f.m34312h());
    }

    /* JADX INFO: renamed from: h1 */
    private AnalyticsListener.EventTime m34239h1(PlaybackException playbackException) {
        MediaSource.MediaPeriodId mediaPeriodId;
        return (!(playbackException instanceof ExoPlaybackException) || (mediaPeriodId = ((ExoPlaybackException) playbackException).f40477p) == null) ? m34301a1() : m34224c1(mediaPeriodId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ void m34242i1(AnalyticsListener analyticsListener, FlagSet flagSet) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public static /* synthetic */ void m34255m1(AnalyticsListener.EventTime eventTime, String str, long j3, long j4, AnalyticsListener analyticsListener) {
        analyticsListener.mo34116i0(eventTime, str, j3);
        analyticsListener.mo34117j(eventTime, str, j4, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p2 */
    public static /* synthetic */ void m34265p2(AnalyticsListener.EventTime eventTime, String str, long j3, long j4, AnalyticsListener analyticsListener) {
        analyticsListener.mo34075B(eventTime, str, j3);
        analyticsListener.mo34144w0(eventTime, str, j4, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public static /* synthetic */ void m34267q1(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, AnalyticsListener analyticsListener) {
        analyticsListener.mo34107e(eventTime, format);
        analyticsListener.mo34139u(eventTime, format, decoderReuseEvaluation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u2 */
    public static /* synthetic */ void m34283u2(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, AnalyticsListener analyticsListener) {
        analyticsListener.mo34095V(eventTime, format);
        analyticsListener.mo34076B0(eventTime, format, decoderReuseEvaluation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v2 */
    public static /* synthetic */ void m34286v2(AnalyticsListener.EventTime eventTime, VideoSize videoSize, AnalyticsListener analyticsListener) {
        analyticsListener.mo34079F(eventTime, videoSize);
        analyticsListener.mo34126n0(eventTime, videoSize.f39651b, videoSize.f39652c, videoSize.f39653d, videoSize.f39654f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y2 */
    public /* synthetic */ void m34296y2(Player player, AnalyticsListener analyticsListener, FlagSet flagSet) {
        analyticsListener.mo34083J(player, new AnalyticsListener.Events(flagSet, this.f40855g));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z2 */
    public void m34299z2() {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.b0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34100a0(eventTimeM34301a1);
            }
        });
        this.f40856h.m32752j();
    }

    /* JADX INFO: renamed from: A2 */
    protected final void m34300A2(AnalyticsListener.EventTime eventTime, int i3, ListenerSet.Event event) {
        this.f40855g.put(i3, eventTime);
        this.f40856h.m32754l(i3, event);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: B */
    public final void mo33965B(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1002, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.h
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34149z0(eventTimeM34230e1, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: C */
    public void mo34053C(AnalyticsListener analyticsListener) {
        Assertions.m32644e(analyticsListener);
        this.f40856h.m32747c(analyticsListener);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: D */
    public final void mo33966D(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1004, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.x
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34082I(eventTimeM34230e1, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: F */
    public final void mo33967F(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.u
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34109f(eventTimeM34230e1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: G */
    public void mo34054G(final Player player, Looper looper) {
        Assertions.m32646g(this.f40857i == null || this.f40854f.f40861b.isEmpty());
        this.f40857i = (Player) Assertions.m32644e(player);
        this.f40858j = this.f40851b.createHandler(looper, null);
        this.f40856h = this.f40856h.m32749e(looper, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.exoplayer.analytics.s1
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            /* JADX INFO: renamed from: a */
            public final void mo32755a(Object obj, FlagSet flagSet) {
                this.f41155a.m34296y2(player, (AnalyticsListener) obj, flagSet);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: H */
    public final void mo33968H(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1005, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.r
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34147y(eventTimeM34230e1, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: K */
    public final void mo33969K(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1000, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.p1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34130p0(eventTimeM34230e1, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: M */
    public final void mo33970M(int i3, MediaSource.MediaPeriodId mediaPeriodId, final int i4) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1022, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.j
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34169G1(eventTimeM34230e1, i4, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: N */
    public /* synthetic */ void mo33971N(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        AbstractC2785j.m35035a(this, i3, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: Q */
    public final void mo33972Q(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.w0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34124m0(eventTimeM34230e1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: R */
    public final void mo33973R(int i3, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1024, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.k
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34121l(eventTimeM34230e1, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: V */
    public final void mo33974V(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1001, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.l
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34115i(eventTimeM34230e1, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: W */
    public final void mo33975W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.x0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34077C(eventTimeM34230e1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: a */
    public final void mo34055a(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, C14244x8.f104565j, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.v
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34106d0(eventTimeM34236g1, exc);
            }
        });
    }

    /* JADX INFO: renamed from: a1 */
    protected final AnalyticsListener.EventTime m34301a1() {
        return m34224c1(this.f40854f.m34308d());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: b */
    public final void mo34056b(final String str) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1019, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.e
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34122l0(eventTimeM34236g1, str);
            }
        });
    }

    /* JADX INFO: renamed from: b1 */
    protected final AnalyticsListener.EventTime m34302b1(Timeline timeline, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaSource.MediaPeriodId mediaPeriodId2 = timeline.m32362u() ? null : mediaPeriodId;
        long jElapsedRealtime = this.f40851b.elapsedRealtime();
        boolean z2 = timeline.equals(this.f40857i.getCurrentTimeline()) && i3 == this.f40857i.getCurrentMediaItemIndex();
        long jM32391d = 0;
        if (mediaPeriodId2 == null || !mediaPeriodId2.m36008c()) {
            if (z2) {
                jM32391d = this.f40857i.getContentPosition();
            } else if (!timeline.m32362u()) {
                jM32391d = timeline.m32361r(i3, this.f40853d).m32391d();
            }
        } else if (z2 && this.f40857i.getCurrentAdGroupIndex() == mediaPeriodId2.f42655b && this.f40857i.getCurrentAdIndexInAdGroup() == mediaPeriodId2.f42656c) {
            jM32391d = this.f40857i.getCurrentPosition();
        }
        return new AnalyticsListener.EventTime(jElapsedRealtime, timeline, i3, mediaPeriodId2, jM32391d, this.f40857i.getCurrentTimeline(), this.f40857i.getCurrentMediaItemIndex(), this.f40854f.m34308d(), this.f40857i.getCurrentPosition(), this.f40857i.getTotalBufferedDuration());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: c */
    public final void mo34057c(final String str) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1012, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.e1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34120k0(eventTimeM34236g1, str);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: d */
    public final void mo34058d(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.s
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34113h(eventTimeM34236g1, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: e */
    public final void mo34059e(final long j3, final int i3) {
        final AnalyticsListener.EventTime eventTimeM34233f1 = m34233f1();
        m34300A2(eventTimeM34233f1, 1021, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.g
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34081H(eventTimeM34233f1, j3, i3);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: f */
    public final void mo34060f(final long j3) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1010, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.c
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34112g0(eventTimeM34236g1, j3);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: g */
    public final void mo34061g(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.q1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34133r(eventTimeM34236g1, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: h */
    public final void mo34062h(final Object obj, final long j3) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 26, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.a1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj2) {
                ((AnalyticsListener) obj2).mo34086M(eventTimeM34236g1, obj, j3);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: i */
    public final void mo34063i(final int i3, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1011, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.h0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34114h0(eventTimeM34236g1, i3, j3, j4);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: j */
    public void mo34064j(final AudioSink.AudioTrackConfig audioTrackConfig) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.k1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34118j0(eventTimeM34236g1, audioTrackConfig);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: k */
    public void mo34065k(final AudioSink.AudioTrackConfig audioTrackConfig) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.n1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34143w(eventTimeM34236g1, audioTrackConfig);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: m */
    public final void mo34066m(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1007, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.t0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34125n(eventTimeM34236g1, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: n */
    public final void mo34067n(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1015, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.p
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34104c0(eventTimeM34236g1, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: o */
    public final void mo34068o(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1009, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.o
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34267q1(eventTimeM34236g1, format, decoderReuseEvaluation, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onAudioAttributesChanged(final AudioAttributes audioAttributes) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 20, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.j1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34097X(eventTimeM34236g1, audioAttributes);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void onAudioDecoderInitialized(final String str, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1008, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.d
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34255m1(eventTimeM34236g1, str, j4, j3, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onAvailableCommandsChanged(final Player.Commands commands) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 13, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.d0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34131q(eventTimeM34301a1, commands);
            }
        });
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter.EventListener
    public final void onBandwidthSample(final int i3, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM34227d1 = m34227d1();
        m34300A2(eventTimeM34227d1, 1006, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.m
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34111g(eventTimeM34227d1, i3, j3, j4);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onCues(final CueGroup cueGroup) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.z
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34142v0(eventTimeM34301a1, cueGroup);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onCues(final List list) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.q0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34090Q(eventTimeM34301a1, list);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onDeviceInfoChanged(final DeviceInfo deviceInfo) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 29, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.v0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34084K(eventTimeM34301a1, deviceInfo);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onDeviceVolumeChanged(final int i3, final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 30, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.o0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34088O(eventTimeM34301a1, i3, z2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void onDroppedFrames(final int i3, final long j3) {
        final AnalyticsListener.EventTime eventTimeM34233f1 = m34233f1();
        m34300A2(eventTimeM34233f1, 1018, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.f
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34074A(eventTimeM34233f1, i3, j3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onEvents(Player player, Player.Events events) {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsLoadingChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 3, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.c0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34179K1(eventTimeM34301a1, z2, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onIsPlayingChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 7, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.l0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34101b(eventTimeM34301a1, z2);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onLoadingChanged(boolean z2) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMaxSeekToPreviousPositionChanged(final long j3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 18, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.f1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34138t0(eventTimeM34301a1, j3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMediaItemTransition(final MediaItem mediaItem, final int i3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.f0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34123m(eventTimeM34301a1, mediaItem, i3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMediaMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 14, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.a0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34096W(eventTimeM34301a1, mediaMetadata);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMetadata(final Metadata metadata) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 28, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.k0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34089P(eventTimeM34301a1, metadata);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayWhenReadyChanged(final boolean z2, final int i3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 5, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.p0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34105d(eventTimeM34301a1, z2, i3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackParametersChanged(final PlaybackParameters playbackParameters) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 12, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.w
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34141v(eventTimeM34301a1, playbackParameters);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(final int i3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 4, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.u0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34137t(eventTimeM34301a1, i3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackSuppressionReasonChanged(final int i3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 6, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.m0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34145x(eventTimeM34301a1, i3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeM34239h1 = m34239h1(playbackException);
        m34300A2(eventTimeM34239h1, 10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.s0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34092S(eventTimeM34239h1, playbackException);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerErrorChanged(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeM34239h1 = m34239h1(playbackException);
        m34300A2(eventTimeM34239h1, 10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.n0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34134r0(eventTimeM34239h1, playbackException);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerStateChanged(final boolean z2, final int i3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, -1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.j0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34132q0(eventTimeM34301a1, z2, i3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaylistMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 15, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.l1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34146x0(eventTimeM34301a1, mediaMetadata);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPositionDiscontinuity(int i3) {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(final Player.PositionInfo positionInfo, final Player.PositionInfo positionInfo2, final int i3) {
        if (i3 == 1) {
            this.f40859k = false;
        }
        this.f40854f.m34313j((Player) Assertions.m32644e(this.f40857i));
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 11, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.z0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34225c2(eventTimeM34301a1, i3, positionInfo, positionInfo2, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onRenderedFirstFrame() {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRepeatModeChanged(final int i3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 8, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.m1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34140u0(eventTimeM34301a1, i3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onSeekBackIncrementChanged(final long j3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 16, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.d1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34093T(eventTimeM34301a1, j3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onSeekForwardIncrementChanged(final long j3) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 17, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.h1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34080G(eventTimeM34301a1, j3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onShuffleModeEnabledChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 9, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.o1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34135s(eventTimeM34301a1, z2);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSkipSilenceEnabledChanged(final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 23, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.i1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34091R(eventTimeM34236g1, z2);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSurfaceSizeChanged(final int i3, final int i4) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 24, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.c1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34127o(eventTimeM34236g1, i3, i4);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTimelineChanged(Timeline timeline, final int i3) {
        this.f40854f.m34315l((Player) Assertions.m32644e(this.f40857i));
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 0, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.e0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34098Y(eventTimeM34301a1, i3);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTrackSelectionParametersChanged(final TrackSelectionParameters trackSelectionParameters) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 19, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.g1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34119k(eventTimeM34301a1, trackSelectionParameters);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(final Tracks tracks) {
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        m34300A2(eventTimeM34301a1, 2, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.y
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34078D(eventTimeM34301a1, tracks);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void onVideoDecoderInitialized(final String str, final long j3, final long j4) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, C14244x8.f104567l, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.t
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34265p2(eventTimeM34236g1, str, j4, j3, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(final VideoSize videoSize) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 25, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.y0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34286v2(eventTimeM34236g1, videoSize, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVolumeChanged(final float f3) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 22, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.g0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34108e0(eventTimeM34236g1, f3);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: p */
    public final void mo34069p(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM34233f1 = m34233f1();
        m34300A2(eventTimeM34233f1, C14244x8.f104564i, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.i
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34099Z(eventTimeM34233f1, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: q */
    public final void mo34070q() {
        if (this.f40859k) {
            return;
        }
        final AnalyticsListener.EventTime eventTimeM34301a1 = m34301a1();
        this.f40859k = true;
        m34300A2(eventTimeM34301a1, -1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.b
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34136s0(eventTimeM34301a1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public void release() {
        ((HandlerWrapper) Assertions.m32648i(this.f40858j)).post(new Runnable() { // from class: androidx.media3.exoplayer.analytics.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f41139b.m34299z2();
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: u */
    public final void mo33976u(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1023, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.b1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34085L(eventTimeM34230e1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: v */
    public final void mo34071v(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeM34236g1 = m34236g1();
        m34300A2(eventTimeM34236g1, 1017, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.n
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m34283u2(eventTimeM34236g1, format, decoderReuseEvaluation, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: w */
    public final void mo34072w(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM34233f1 = m34233f1();
        m34300A2(eventTimeM34233f1, 1020, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.i0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34094U(eventTimeM34233f1, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: x */
    public final void mo34073x(List list, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f40854f.m34314k(list, mediaPeriodId, (Player) Assertions.m32644e(this.f40857i));
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: z */
    public final void mo33977z(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z2) {
        final AnalyticsListener.EventTime eventTimeM34230e1 = m34230e1(i3, mediaPeriodId);
        m34300A2(eventTimeM34230e1, 1003, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.r1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo34110f0(eventTimeM34230e1, loadEventInfo, mediaLoadData, iOException, z2);
            }
        });
    }
}
