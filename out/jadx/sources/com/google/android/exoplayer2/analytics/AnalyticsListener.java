package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.DeviceInfo;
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
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface AnalyticsListener {

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface EventFlags {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class EventTime {

        /* JADX INFO: renamed from: a */
        public final long f74305a;

        /* JADX INFO: renamed from: b */
        public final Timeline f74306b;

        /* JADX INFO: renamed from: c */
        public final int f74307c;

        /* JADX INFO: renamed from: d */
        public final MediaSource.MediaPeriodId f74308d;

        /* JADX INFO: renamed from: e */
        public final long f74309e;

        /* JADX INFO: renamed from: f */
        public final Timeline f74310f;

        /* JADX INFO: renamed from: g */
        public final int f74311g;

        /* JADX INFO: renamed from: h */
        public final MediaSource.MediaPeriodId f74312h;

        /* JADX INFO: renamed from: i */
        public final long f74313i;

        /* JADX INFO: renamed from: j */
        public final long f74314j;

        public EventTime(long j3, Timeline timeline, int i3, MediaSource.MediaPeriodId mediaPeriodId, long j4, Timeline timeline2, int i4, MediaSource.MediaPeriodId mediaPeriodId2, long j5, long j6) {
            this.f74305a = j3;
            this.f74306b = timeline;
            this.f74307c = i3;
            this.f74308d = mediaPeriodId;
            this.f74309e = j4;
            this.f74310f = timeline2;
            this.f74311g = i4;
            this.f74312h = mediaPeriodId2;
            this.f74313i = j5;
            this.f74314j = j6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTime.class != obj.getClass()) {
                return false;
            }
            EventTime eventTime = (EventTime) obj;
            return this.f74305a == eventTime.f74305a && this.f74307c == eventTime.f74307c && this.f74309e == eventTime.f74309e && this.f74311g == eventTime.f74311g && this.f74313i == eventTime.f74313i && this.f74314j == eventTime.f74314j && Objects.m79272a(this.f74306b, eventTime.f74306b) && Objects.m79272a(this.f74308d, eventTime.f74308d) && Objects.m79272a(this.f74310f, eventTime.f74310f) && Objects.m79272a(this.f74312h, eventTime.f74312h);
        }

        public int hashCode() {
            return Objects.m79273b(Long.valueOf(this.f74305a), this.f74306b, Integer.valueOf(this.f74307c), this.f74308d, Long.valueOf(this.f74309e), this.f74310f, Integer.valueOf(this.f74311g), this.f74312h, Long.valueOf(this.f74313i), Long.valueOf(this.f74314j));
        }
    }

    public static final class Events {
    }

    /* JADX INFO: renamed from: A */
    void mo68337A(EventTime eventTime, String str, long j3, long j4);

    /* JADX INFO: renamed from: B */
    void mo68338B(EventTime eventTime, AudioAttributes audioAttributes);

    /* JADX INFO: renamed from: C */
    void mo68339C(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: D */
    void mo68340D(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: E */
    void mo68341E(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: F */
    void mo68342F(EventTime eventTime, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: G */
    void mo68343G(EventTime eventTime, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: H */
    void mo68344H(EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3);

    /* JADX INFO: renamed from: I */
    void mo68345I(EventTime eventTime, Player.Commands commands);

    /* JADX INFO: renamed from: J */
    void mo68346J(EventTime eventTime, Object obj, long j3);

    /* JADX INFO: renamed from: K */
    void mo68347K(EventTime eventTime, DeviceInfo deviceInfo);

    /* JADX INFO: renamed from: L */
    void mo68348L(EventTime eventTime, String str);

    /* JADX INFO: renamed from: M */
    void mo68349M(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: N */
    void mo68350N(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: O */
    void mo68351O(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: P */
    void mo68352P(EventTime eventTime, MediaMetadata mediaMetadata);

    /* JADX INFO: renamed from: Q */
    void mo68353Q(EventTime eventTime, PlaybackException playbackException);

    /* JADX INFO: renamed from: R */
    void mo68354R(EventTime eventTime, String str, long j3);

    /* JADX INFO: renamed from: S */
    void mo68355S(EventTime eventTime, int i3, int i4);

    /* JADX INFO: renamed from: T */
    void mo68356T(EventTime eventTime, boolean z2, int i3);

    /* JADX INFO: renamed from: U */
    void mo68357U(EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: V */
    void mo68358V(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: W */
    void mo68359W(EventTime eventTime);

    /* JADX INFO: renamed from: X */
    void mo68360X(EventTime eventTime, Tracks tracks);

    /* JADX INFO: renamed from: Y */
    void mo68361Y(EventTime eventTime);

    /* JADX INFO: renamed from: Z */
    void mo68362Z(EventTime eventTime);

    /* JADX INFO: renamed from: a */
    void mo68363a(EventTime eventTime, long j3, int i3);

    /* JADX INFO: renamed from: a0 */
    void mo68364a0(EventTime eventTime, int i3, long j3, long j4);

    /* JADX INFO: renamed from: b */
    void mo68365b(EventTime eventTime);

    /* JADX INFO: renamed from: b0 */
    void mo68366b0(EventTime eventTime, int i3, boolean z2);

    /* JADX INFO: renamed from: c */
    void mo68367c(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: c0 */
    void mo68368c0(EventTime eventTime, int i3, int i4, int i5, float f3);

    /* JADX INFO: renamed from: d */
    void mo68369d(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: d0 */
    void mo68370d0(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: e */
    void mo68371e(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2);

    /* JADX INFO: renamed from: e0 */
    void mo68372e0(EventTime eventTime, CueGroup cueGroup);

    /* JADX INFO: renamed from: f */
    void mo68373f(EventTime eventTime, Metadata metadata);

    /* JADX INFO: renamed from: f0 */
    void mo68374f0(EventTime eventTime, PlaybackParameters playbackParameters);

    /* JADX INFO: renamed from: g */
    void mo68375g(EventTime eventTime, boolean z2, int i3);

    /* JADX INFO: renamed from: g0 */
    void mo68376g0(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: h */
    void mo68377h(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: h0 */
    void mo68378h0(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: i */
    void mo68379i(EventTime eventTime, Format format);

    /* JADX INFO: renamed from: i0 */
    void mo68380i0(EventTime eventTime, int i3);

    /* JADX INFO: renamed from: j */
    void mo68381j(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: j0 */
    void mo68382j0(EventTime eventTime, VideoSize videoSize);

    /* JADX INFO: renamed from: k */
    void mo68383k(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: k0 */
    void mo68384k0(EventTime eventTime, Format format);

    /* JADX INFO: renamed from: l */
    void mo68385l(EventTime eventTime, int i3, long j3);

    /* JADX INFO: renamed from: l0 */
    void mo68386l0(EventTime eventTime);

    /* JADX INFO: renamed from: m */
    void mo68387m(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: m0 */
    void mo68388m0(EventTime eventTime, float f3);

    /* JADX INFO: renamed from: n */
    void mo68389n(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: n0 */
    void mo68390n0(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: o */
    void mo68391o(EventTime eventTime, List list);

    /* JADX INFO: renamed from: o0 */
    void mo68392o0(EventTime eventTime, String str);

    /* JADX INFO: renamed from: p */
    void mo68393p(EventTime eventTime, String str, long j3, long j4);

    /* JADX INFO: renamed from: p0 */
    void mo68394p0(EventTime eventTime, String str, long j3);

    /* JADX INFO: renamed from: q */
    void mo68395q(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: q0 */
    void mo68396q0(EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: r */
    void mo68397r(EventTime eventTime, Exception exc);

    /* JADX INFO: renamed from: r0 */
    void mo68398r0(EventTime eventTime, MediaMetadata mediaMetadata);

    /* JADX INFO: renamed from: s */
    void mo68399s(EventTime eventTime, MediaItem mediaItem, int i3);

    /* JADX INFO: renamed from: s0 */
    void mo68400s0(EventTime eventTime, boolean z2);

    /* JADX INFO: renamed from: t */
    void mo68401t(EventTime eventTime, TrackSelectionParameters trackSelectionParameters);

    /* JADX INFO: renamed from: t0 */
    void mo68402t0(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: u */
    void mo68403u(EventTime eventTime, long j3);

    /* JADX INFO: renamed from: v */
    void mo68404v(EventTime eventTime, DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: w */
    void mo68405w(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: x */
    void mo68406x(EventTime eventTime, PlaybackException playbackException);

    /* JADX INFO: renamed from: y */
    void mo68407y(EventTime eventTime);

    /* JADX INFO: renamed from: z */
    void mo68408z(EventTime eventTime, int i3, long j3, long j4);
}
