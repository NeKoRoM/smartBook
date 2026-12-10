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
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class PlaybackStatsListener implements AnalyticsListener, PlaybackSessionManager.Listener {

    /* JADX INFO: renamed from: a */
    private final PlaybackSessionManager f74413a;

    /* JADX INFO: renamed from: b */
    private String f74414b;

    /* JADX INFO: renamed from: c */
    private long f74415c;

    /* JADX INFO: renamed from: d */
    private int f74416d;

    /* JADX INFO: renamed from: e */
    private int f74417e;

    /* JADX INFO: renamed from: f */
    private Exception f74418f;

    /* JADX INFO: renamed from: g */
    private long f74419g;

    /* JADX INFO: renamed from: h */
    private long f74420h;

    /* JADX INFO: renamed from: i */
    private Format f74421i;

    /* JADX INFO: renamed from: j */
    private Format f74422j;

    /* JADX INFO: renamed from: k */
    private VideoSize f74423k;

    public interface Callback {
    }

    private static final class PlaybackStatsTracker {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void mo68337A(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC9721a.m68607d(this, eventTime, str, j3, j4);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B */
    public /* synthetic */ void mo68338B(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        AbstractC9721a.m68601a(this, eventTime, audioAttributes);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void mo68339C(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC9721a.m68576B(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: D */
    public /* synthetic */ void mo68340D(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC9721a.m68575A(this, eventTime, z2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: E */
    public /* synthetic */ void mo68341E(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC9721a.m68603b(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: F */
    public void mo68342F(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        int i3 = mediaLoadData.f77044b;
        if (i3 == 2 || i3 == 0) {
            this.f74421i = mediaLoadData.f77045c;
        } else if (i3 == 1) {
            this.f74422j = mediaLoadData.f77045c;
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void mo68343G(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        AbstractC9721a.m68608d0(this, eventTime, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: H */
    public void mo68344H(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
        if (this.f74414b == null) {
            this.f74414b = this.f74413a.mo68563a();
            this.f74415c = positionInfo.f74039i;
        }
        this.f74416d = i3;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void mo68345I(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        AbstractC9721a.m68625m(this, eventTime, commands);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: J */
    public /* synthetic */ void mo68346J(AnalyticsListener.EventTime eventTime, Object obj, long j3) {
        AbstractC9721a.m68593S(this, eventTime, obj, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo68347K(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC9721a.m68631p(this, eventTime, deviceInfo);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: L */
    public /* synthetic */ void mo68348L(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC9721a.m68616h0(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: M */
    public /* synthetic */ void mo68349M(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC9721a.m68637v(this, eventTime, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: N */
    public void mo68350N(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.f74418f = exc;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: O */
    public /* synthetic */ void mo68351O(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC9721a.m68579E(this, eventTime, z2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: P */
    public /* synthetic */ void mo68352P(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC9721a.m68582H(this, eventTime, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ void mo68353Q(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC9721a.m68589O(this, eventTime, playbackException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: R */
    public /* synthetic */ void mo68354R(AnalyticsListener.EventTime eventTime, String str, long j3) {
        AbstractC9721a.m68605c(this, eventTime, str, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: S */
    public /* synthetic */ void mo68355S(AnalyticsListener.EventTime eventTime, int i3, int i4) {
        AbstractC9721a.m68600Z(this, eventTime, i3, i4);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: T */
    public /* synthetic */ void mo68356T(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        AbstractC9721a.m68584J(this, eventTime, z2, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: U */
    public /* synthetic */ void mo68357U(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC9721a.m68626m0(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: V */
    public /* synthetic */ void mo68358V(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC9721a.m68602a0(this, eventTime, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: W */
    public /* synthetic */ void mo68359W(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68597W(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: X */
    public /* synthetic */ void mo68360X(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        AbstractC9721a.m68606c0(this, eventTime, tracks);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Y */
    public /* synthetic */ void mo68361Y(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68636u(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Z */
    public /* synthetic */ void mo68362Z(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68634s(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo68363a(AnalyticsListener.EventTime eventTime, long j3, int i3) {
        AbstractC9721a.m68622k0(this, eventTime, j3, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: a0 */
    public void mo68364a0(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        this.f74419g = i3;
        this.f74420h = j3;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo68365b(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68635t(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b0 */
    public /* synthetic */ void mo68366b0(AnalyticsListener.EventTime eventTime, int i3, boolean z2) {
        AbstractC9721a.m68632q(this, eventTime, i3, z2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo68367c(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC9721a.m68587M(this, eventTime, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ void mo68368c0(AnalyticsListener.EventTime eventTime, int i3, int i4, int i5, float f3) {
        AbstractC9721a.m68628n0(this, eventTime, i3, i4, i5, f3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo68369d(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC9721a.m68613g(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d0 */
    public /* synthetic */ void mo68370d0(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC9721a.m68592R(this, eventTime, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e */
    public void mo68371e(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
        this.f74418f = iOException;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e0 */
    public /* synthetic */ void mo68372e0(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        AbstractC9721a.m68627n(this, eventTime, cueGroup);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo68373f(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        AbstractC9721a.m68583I(this, eventTime, metadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f0 */
    public /* synthetic */ void mo68374f0(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        AbstractC9721a.m68585K(this, eventTime, playbackParameters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo68375g(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        AbstractC9721a.m68590P(this, eventTime, z2, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g0 */
    public /* synthetic */ void mo68376g0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC9721a.m68611f(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void mo68377h(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC9721a.m68586L(this, eventTime, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h0 */
    public /* synthetic */ void mo68378h0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC9721a.m68620j0(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo68379i(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC9721a.m68624l0(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i0 */
    public /* synthetic */ void mo68380i0(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC9721a.m68594T(this, eventTime, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo68381j(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC9721a.m68619j(this, eventTime, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j0 */
    public void mo68382j0(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        this.f74423k = videoSize;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo68383k(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC9721a.m68598X(this, eventTime, z2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k0 */
    public /* synthetic */ void mo68384k0(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC9721a.m68615h(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l */
    public void mo68385l(AnalyticsListener.EventTime eventTime, int i3, long j3) {
        this.f74417e = i3;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l0 */
    public /* synthetic */ void mo68386l0(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68633r(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void mo68387m(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC9721a.m68621k(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m0 */
    public /* synthetic */ void mo68388m0(AnalyticsListener.EventTime eventTime, float f3) {
        AbstractC9721a.m68630o0(this, eventTime, f3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo68389n(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC9721a.m68599Y(this, eventTime, z2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n0 */
    public /* synthetic */ void mo68390n0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC9721a.m68577C(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void mo68391o(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC9721a.m68629o(this, eventTime, list);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o0 */
    public /* synthetic */ void mo68392o0(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC9721a.m68609e(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo68393p(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC9721a.m68614g0(this, eventTime, str, j3, j4);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p0 */
    public /* synthetic */ void mo68394p0(AnalyticsListener.EventTime eventTime, String str, long j3) {
        AbstractC9721a.m68612f0(this, eventTime, str, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void mo68395q(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC9721a.m68596V(this, eventTime, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q0 */
    public /* synthetic */ void mo68396q0(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC9721a.m68617i(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void mo68397r(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC9721a.m68610e0(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: r0 */
    public /* synthetic */ void mo68398r0(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC9721a.m68591Q(this, eventTime, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void mo68399s(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i3) {
        AbstractC9721a.m68581G(this, eventTime, mediaItem, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s0 */
    public /* synthetic */ void mo68400s0(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC9721a.m68641z(this, eventTime, z2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void mo68401t(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        AbstractC9721a.m68604b0(this, eventTime, trackSelectionParameters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t0 */
    public /* synthetic */ void mo68402t0(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC9721a.m68580F(this, eventTime, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void mo68403u(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC9721a.m68595U(this, eventTime, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void mo68404v(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC9721a.m68618i0(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void mo68405w(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC9721a.m68578D(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x */
    public /* synthetic */ void mo68406x(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC9721a.m68588N(this, eventTime, playbackException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: y */
    public /* synthetic */ void mo68407y(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68639x(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z */
    public /* synthetic */ void mo68408z(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        AbstractC9721a.m68623l(this, eventTime, i3, j3, j4);
    }
}
