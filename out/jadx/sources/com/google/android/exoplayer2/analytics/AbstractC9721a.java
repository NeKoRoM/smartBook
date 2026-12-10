package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.exoplayer2.analytics.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC9721a {
    /* JADX INFO: renamed from: A */
    public static void m68575A(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: B */
    public static void m68576B(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: C */
    public static void m68577C(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: D */
    public static void m68578D(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: E */
    public static void m68579E(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: F */
    public static void m68580F(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: G */
    public static void m68581G(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i3) {
    }

    /* JADX INFO: renamed from: H */
    public static void m68582H(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    /* JADX INFO: renamed from: I */
    public static void m68583I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Metadata metadata) {
    }

    /* JADX INFO: renamed from: J */
    public static void m68584J(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
    }

    /* JADX INFO: renamed from: K */
    public static void m68585K(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
    }

    /* JADX INFO: renamed from: L */
    public static void m68586L(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: M */
    public static void m68587M(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: N */
    public static void m68588N(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
    }

    /* JADX INFO: renamed from: O */
    public static void m68589O(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
    }

    /* JADX INFO: renamed from: P */
    public static void m68590P(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
    }

    /* JADX INFO: renamed from: Q */
    public static void m68591Q(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    /* JADX INFO: renamed from: R */
    public static void m68592R(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: S */
    public static void m68593S(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Object obj, long j3) {
    }

    /* JADX INFO: renamed from: T */
    public static void m68594T(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: U */
    public static void m68595U(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: V */
    public static void m68596V(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: W */
    public static void m68597W(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: X */
    public static void m68598X(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: Y */
    public static void m68599Y(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }

    /* JADX INFO: renamed from: Z */
    public static void m68600Z(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, int i4) {
    }

    /* JADX INFO: renamed from: a */
    public static void m68601a(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
    }

    /* JADX INFO: renamed from: a0 */
    public static void m68602a0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: b */
    public static void m68603b(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: b0 */
    public static void m68604b0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
    }

    /* JADX INFO: renamed from: c */
    public static void m68605c(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3) {
    }

    /* JADX INFO: renamed from: c0 */
    public static void m68606c0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Tracks tracks) {
    }

    /* JADX INFO: renamed from: d */
    public static void m68607d(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
    }

    /* JADX INFO: renamed from: d0 */
    public static void m68608d0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: e */
    public static void m68609e(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    /* JADX INFO: renamed from: e0 */
    public static void m68610e0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: f */
    public static void m68611f(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: f0 */
    public static void m68612f0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3) {
    }

    /* JADX INFO: renamed from: g */
    public static void m68613g(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: g0 */
    public static void m68614g0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
    }

    /* JADX INFO: renamed from: h */
    public static void m68615h(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format) {
    }

    /* JADX INFO: renamed from: h0 */
    public static void m68616h0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    /* JADX INFO: renamed from: i */
    public static void m68617i(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    /* JADX INFO: renamed from: i0 */
    public static void m68618i0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: j */
    public static void m68619j(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3) {
    }

    /* JADX INFO: renamed from: j0 */
    public static void m68620j0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: k */
    public static void m68621k(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: k0 */
    public static void m68622k0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j3, int i3) {
    }

    /* JADX INFO: renamed from: l */
    public static void m68623l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
    }

    /* JADX INFO: renamed from: l0 */
    public static void m68624l0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format) {
    }

    /* JADX INFO: renamed from: m */
    public static void m68625m(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Player.Commands commands) {
    }

    /* JADX INFO: renamed from: m0 */
    public static void m68626m0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    /* JADX INFO: renamed from: n */
    public static void m68627n(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
    }

    /* JADX INFO: renamed from: n0 */
    public static void m68628n0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, int i4, int i5, float f3) {
    }

    /* JADX INFO: renamed from: o */
    public static void m68629o(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, List list) {
    }

    /* JADX INFO: renamed from: o0 */
    public static void m68630o0(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, float f3) {
    }

    /* JADX INFO: renamed from: p */
    public static void m68631p(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
    }

    /* JADX INFO: renamed from: q */
    public static void m68632q(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, boolean z2) {
    }

    /* JADX INFO: renamed from: r */
    public static void m68633r(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: s */
    public static void m68634s(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: t */
    public static void m68635t(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: u */
    public static void m68636u(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: v */
    public static void m68637v(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3) {
    }

    /* JADX INFO: renamed from: w */
    public static void m68638w(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: x */
    public static void m68639x(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: y */
    public static void m68640y(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i3, long j3) {
    }

    /* JADX INFO: renamed from: z */
    public static void m68641z(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z2) {
    }
}
