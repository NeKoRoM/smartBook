package androidx.media3.exoplayer.analytics;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.text.CueGroup;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.exoplayer.analytics.a */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC2581a {
    /* JADX INFO: renamed from: A */
    public static void m34398A(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, long j3) {
    }

    /* JADX INFO: renamed from: B */
    public static void m34399B(AnalyticsListener analyticsListener, Player player, AnalyticsListener.Events events) {
    }

    /* JADX INFO: renamed from: C */
    public static void m34400C(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: D */
    public static void m34401D(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: E */
    public static void m34402E(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: F */
    public static void m34403F(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: G */
    public static void m34404G(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: H */
    public static void m34405H(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: I */
    public static void m34406I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: J */
    public static void m34407J(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i3) {
    }

    /* JADX INFO: renamed from: K */
    public static void m34408K(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    /* JADX INFO: renamed from: L */
    public static void m34409L(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Metadata metadata) {
    }

    /* JADX INFO: renamed from: M */
    public static void m34410M(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
    }

    /* JADX INFO: renamed from: N */
    public static void m34411N(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
    }

    /* JADX INFO: renamed from: O */
    public static void m34412O(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: P */
    public static void m34413P(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: Q */
    public static void m34414Q(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
    }

    /* JADX INFO: renamed from: R */
    public static void m34415R(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
    }

    /* JADX INFO: renamed from: S */
    public static void m34416S(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: T */
    public static void m34417T(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
    }

    /* JADX INFO: renamed from: U */
    public static void m34418U(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    /* JADX INFO: renamed from: V */
    public static void m34419V(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: W */
    public static void m34420W(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Object obj, long j3) {
    }

    /* JADX INFO: renamed from: X */
    public static void m34421X(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: Y */
    public static void m34422Y(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: Z */
    public static void m34423Z(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: a */
    public static void m34424a(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
    }

    /* JADX INFO: renamed from: a0 */
    public static void m34425a0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: b */
    public static void m34426b(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: b0 */
    public static void m34427b0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: c */
    public static void m34428c(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3) {
    }

    /* JADX INFO: renamed from: c0 */
    public static void m34429c0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: d */
    public static void m34430d(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
    }

    /* JADX INFO: renamed from: d0 */
    public static void m34431d0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, int i4) {
    }

    /* JADX INFO: renamed from: e */
    public static void m34432e(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    /* JADX INFO: renamed from: e0 */
    public static void m34433e0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: f */
    public static void m34434f(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: f0 */
    public static void m34435f0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
    }

    /* JADX INFO: renamed from: g */
    public static void m34436g(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: g0 */
    public static void m34437g0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Tracks tracks) {
    }

    /* JADX INFO: renamed from: h */
    public static void m34438h(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format) {
    }

    /* JADX INFO: renamed from: h0 */
    public static void m34439h0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: i */
    public static void m34440i(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    /* JADX INFO: renamed from: i0 */
    public static void m34441i0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: j */
    public static void m34442j(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: j0 */
    public static void m34443j0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3) {
    }

    /* JADX INFO: renamed from: k */
    public static void m34444k(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: k0 */
    public static void m34445k0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
    }

    /* JADX INFO: renamed from: l */
    public static void m34446l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
    }

    /* JADX INFO: renamed from: l0 */
    public static void m34447l0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    /* JADX INFO: renamed from: m */
    public static void m34448m(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
    }

    /* JADX INFO: renamed from: m0 */
    public static void m34449m0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: n */
    public static void m34450n(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
    }

    /* JADX INFO: renamed from: n0 */
    public static void m34451n0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: o */
    public static void m34452o(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Player.Commands commands) {
    }

    /* JADX INFO: renamed from: o0 */
    public static void m34453o0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3, int i3) {
    }

    /* JADX INFO: renamed from: p */
    public static void m34454p(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
    }

    /* JADX INFO: renamed from: p0 */
    public static void m34455p0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format) {
    }

    /* JADX INFO: renamed from: q */
    public static void m34456q(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, List list) {
    }

    /* JADX INFO: renamed from: q0 */
    public static void m34457q0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    /* JADX INFO: renamed from: r */
    public static void m34458r(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
    }

    /* JADX INFO: renamed from: r0 */
    public static void m34459r0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, int i4, int i5, float f3) {
    }

    /* JADX INFO: renamed from: s */
    public static void m34460s(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, boolean z2) {
    }

    /* JADX INFO: renamed from: s0 */
    public static void m34461s0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, float f3) {
    }

    /* JADX INFO: renamed from: t */
    public static void m34462t(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: u */
    public static void m34463u(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: v */
    public static void m34464v(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: w */
    public static void m34465w(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: x */
    public static void m34466x(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: y */
    public static void m34467y(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: z */
    public static void m34468z(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }
}
