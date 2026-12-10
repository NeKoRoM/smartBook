package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.analytics.AbstractC9721a;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.collect.ImmutableList;
import com.json.C14170v8;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class EventLogger implements AnalyticsListener {

    /* JADX INFO: renamed from: e */
    private static final NumberFormat f80453e;

    /* JADX INFO: renamed from: a */
    private final String f80454a;

    /* JADX INFO: renamed from: b */
    private final Timeline.Window f80455b;

    /* JADX INFO: renamed from: c */
    private final Timeline.Period f80456c;

    /* JADX INFO: renamed from: d */
    private final long f80457d;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f80453e = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    /* JADX INFO: renamed from: A0 */
    private static String m73655A0(int i3) {
        if (i3 == 0) {
            return "OFF";
        }
        if (i3 != 1) {
            return i3 != 2 ? "?" : "ALL";
        }
        return "ONE";
    }

    /* JADX INFO: renamed from: B0 */
    private static String m73656B0(int i3) {
        if (i3 == 1) {
            return "IDLE";
        }
        if (i3 == 2) {
            return "BUFFERING";
        }
        if (i3 != 3) {
            return i3 != 4 ? "?" : "ENDED";
        }
        return "READY";
    }

    /* JADX INFO: renamed from: C0 */
    private static String m73657C0(long j3) {
        return j3 == C16907C.TIME_UNSET ? "?" : f80453e.format(j3 / 1000.0f);
    }

    /* JADX INFO: renamed from: D0 */
    private static String m73658D0(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? "?" : "SOURCE_UPDATE";
        }
        return "PLAYLIST_CHANGED";
    }

    /* JADX INFO: renamed from: E0 */
    private static String m73659E0(boolean z2) {
        return z2 ? "[X]" : "[ ]";
    }

    /* JADX INFO: renamed from: F0 */
    private void m73660F0(AnalyticsListener.EventTime eventTime, String str) {
        m73672H0(m73667v0(eventTime, str, null, null));
    }

    /* JADX INFO: renamed from: G0 */
    private void m73661G0(AnalyticsListener.EventTime eventTime, String str, String str2) {
        m73672H0(m73667v0(eventTime, str, str2, null));
    }

    /* JADX INFO: renamed from: I0 */
    private void m73662I0(AnalyticsListener.EventTime eventTime, String str, String str2, Throwable th) {
        m73673K0(m73667v0(eventTime, str, str2, th));
    }

    /* JADX INFO: renamed from: J0 */
    private void m73663J0(AnalyticsListener.EventTime eventTime, String str, Throwable th) {
        m73673K0(m73667v0(eventTime, str, null, th));
    }

    /* JADX INFO: renamed from: L0 */
    private void m73664L0(AnalyticsListener.EventTime eventTime, String str, Exception exc) {
        m73662I0(eventTime, "internalError", str, exc);
    }

    /* JADX INFO: renamed from: M0 */
    private void m73665M0(Metadata metadata, String str) {
        for (int i3 = 0; i3 < metadata.m70272e(); i3++) {
            m73672H0(str + metadata.m70271d(i3));
        }
    }

    /* JADX INFO: renamed from: u0 */
    private static String m73666u0(int i3) {
        if (i3 == 0) {
            return "AUTO_TRANSITION";
        }
        if (i3 == 1) {
            return "SEEK";
        }
        if (i3 == 2) {
            return "SEEK_ADJUSTMENT";
        }
        if (i3 == 3) {
            return "SKIP";
        }
        if (i3 != 4) {
            return i3 != 5 ? "?" : "INTERNAL";
        }
        return "REMOVE";
    }

    /* JADX INFO: renamed from: v0 */
    private String m73667v0(AnalyticsListener.EventTime eventTime, String str, String str2, Throwable th) {
        String str3 = str + " [" + m73668w0(eventTime);
        if (th instanceof PlaybackException) {
            str3 = str3 + ", errorCode=" + ((PlaybackException) th).m67985d();
        }
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        String strM73738e = Log.m73738e(th);
        if (!TextUtils.isEmpty(strM73738e)) {
            str3 = str3 + "\n  " + strM73738e.replace("\n", "\n  ") + '\n';
        }
        return str3 + C14170v8.i.f104248e;
    }

    /* JADX INFO: renamed from: w0 */
    private String m73668w0(AnalyticsListener.EventTime eventTime) {
        String str = "window=" + eventTime.f74307c;
        if (eventTime.f74308d != null) {
            str = str + ", period=" + eventTime.f74306b.mo67156f(eventTime.f74308d.f77055a);
            if (eventTime.f74308d.m70807c()) {
                str = (str + ", adGroup=" + eventTime.f74308d.f77056b) + ", ad=" + eventTime.f74308d.f77057c;
            }
        }
        return "eventTime=" + m73657C0(eventTime.f74305a - this.f80457d) + ", mediaPos=" + m73657C0(eventTime.f74309e) + ", " + str;
    }

    /* JADX INFO: renamed from: x0 */
    private static String m73669x0(int i3) {
        if (i3 == 0) {
            return "REPEAT";
        }
        if (i3 == 1) {
            return "AUTO";
        }
        if (i3 != 2) {
            return i3 != 3 ? "?" : "PLAYLIST_CHANGED";
        }
        return "SEEK";
    }

    /* JADX INFO: renamed from: y0 */
    private static String m73670y0(int i3) {
        if (i3 == 1) {
            return "USER_REQUEST";
        }
        if (i3 == 2) {
            return "AUDIO_FOCUS_LOSS";
        }
        if (i3 == 3) {
            return "AUDIO_BECOMING_NOISY";
        }
        if (i3 != 4) {
            return i3 != 5 ? "?" : "END_OF_MEDIA_ITEM";
        }
        return "REMOTE";
    }

    /* JADX INFO: renamed from: z0 */
    private static String m73671z0(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        return "NONE";
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void mo68337A(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC9721a.m68607d(this, eventTime, str, j3, j4);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B */
    public void mo68338B(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        m73661G0(eventTime, "audioAttributes", audioAttributes.f74608b + StringUtils.COMMA + audioAttributes.f74609c + StringUtils.COMMA + audioAttributes.f74610d + StringUtils.COMMA + audioAttributes.f74611f);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: C */
    public void mo68339C(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: D */
    public void mo68340D(AnalyticsListener.EventTime eventTime, boolean z2) {
        m73661G0(eventTime, "isPlaying", Boolean.toString(z2));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: E */
    public /* synthetic */ void mo68341E(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC9721a.m68603b(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: F */
    public void mo68342F(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m73661G0(eventTime, "downstreamFormat", Format.m67569j(mediaLoadData.f77045c));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: G */
    public void mo68343G(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m73661G0(eventTime, "upstreamDiscarded", Format.m67569j(mediaLoadData.f77045c));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: H */
    public void mo68344H(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append("reason=");
        sb.append(m73666u0(i3));
        sb.append(", PositionInfo:old [");
        sb.append("mediaItem=");
        sb.append(positionInfo.f74035d);
        sb.append(", period=");
        sb.append(positionInfo.f74038h);
        sb.append(", pos=");
        sb.append(positionInfo.f74039i);
        if (positionInfo.f74041k != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo.f74040j);
            sb.append(", adGroup=");
            sb.append(positionInfo.f74041k);
            sb.append(", ad=");
            sb.append(positionInfo.f74042l);
        }
        sb.append("], PositionInfo:new [");
        sb.append("mediaItem=");
        sb.append(positionInfo2.f74035d);
        sb.append(", period=");
        sb.append(positionInfo2.f74038h);
        sb.append(", pos=");
        sb.append(positionInfo2.f74039i);
        if (positionInfo2.f74041k != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo2.f74040j);
            sb.append(", adGroup=");
            sb.append(positionInfo2.f74041k);
            sb.append(", ad=");
            sb.append(positionInfo2.f74042l);
        }
        sb.append(C14170v8.i.f104248e);
        m73661G0(eventTime, "positionDiscontinuity", sb.toString());
    }

    /* JADX INFO: renamed from: H0 */
    protected void m73672H0(String str) {
        Log.m73735b(this.f80454a, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void mo68345I(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        AbstractC9721a.m68625m(this, eventTime, commands);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: J */
    public void mo68346J(AnalyticsListener.EventTime eventTime, Object obj, long j3) {
        m73661G0(eventTime, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo68347K(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC9721a.m68631p(this, eventTime, deviceInfo);
    }

    /* JADX INFO: renamed from: K0 */
    protected void m73673K0(String str) {
        Log.m73736c(this.f80454a, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: L */
    public void mo68348L(AnalyticsListener.EventTime eventTime, String str) {
        m73661G0(eventTime, "videoDecoderReleased", str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: M */
    public void mo68349M(AnalyticsListener.EventTime eventTime, int i3) {
        m73661G0(eventTime, "drmSessionAcquired", "state=" + i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: N */
    public void mo68350N(AnalyticsListener.EventTime eventTime, Exception exc) {
        m73664L0(eventTime, "drmSessionManagerError", exc);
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
    public void mo68354R(AnalyticsListener.EventTime eventTime, String str, long j3) {
        m73661G0(eventTime, "audioDecoderInitialized", str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: S */
    public void mo68355S(AnalyticsListener.EventTime eventTime, int i3, int i4) {
        m73661G0(eventTime, "surfaceSize", i3 + ", " + i4);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: T */
    public void mo68356T(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        m73661G0(eventTime, "playWhenReady", z2 + ", " + m73670y0(i3));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: U */
    public void mo68357U(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        m73661G0(eventTime, "videoInputFormat", Format.m67569j(format));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: V */
    public void mo68358V(AnalyticsListener.EventTime eventTime, int i3) {
        int iMo68032m = eventTime.f74306b.mo68032m();
        int iMo68033t = eventTime.f74306b.mo68033t();
        m73672H0("timeline [" + m73668w0(eventTime) + ", periodCount=" + iMo68032m + ", windowCount=" + iMo68033t + ", reason=" + m73658D0(i3));
        for (int i4 = 0; i4 < Math.min(iMo68032m, 3); i4++) {
            eventTime.f74306b.m68257j(i4, this.f80456c);
            m73672H0("  period [" + m73657C0(this.f80456c.m68275m()) + C14170v8.i.f104248e);
        }
        if (iMo68032m > 3) {
            m73672H0("  ...");
        }
        for (int i5 = 0; i5 < Math.min(iMo68033t, 3); i5++) {
            eventTime.f74306b.m68260r(i5, this.f80455b);
            m73672H0("  window [" + m73657C0(this.f80455b.m68292f()) + ", seekable=" + this.f80455b.f74267j + ", dynamic=" + this.f80455b.f74268k + C14170v8.i.f104248e);
        }
        if (iMo68033t > 3) {
            m73672H0("  ...");
        }
        m73672H0(C14170v8.i.f104248e);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: W */
    public /* synthetic */ void mo68359W(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68597W(this, eventTime);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: X */
    public void mo68360X(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        Metadata metadata;
        m73672H0("tracks [" + m73668w0(eventTime));
        ImmutableList immutableListM68298b = tracks.m68298b();
        for (int i3 = 0; i3 < immutableListM68298b.size(); i3++) {
            Tracks.Group group = (Tracks.Group) immutableListM68298b.get(i3);
            m73672H0("  group [");
            for (int i4 = 0; i4 < group.f74286b; i4++) {
                m73672H0("    " + m73659E0(group.m68312i(i4)) + " Track:" + i4 + ", " + Format.m67569j(group.m68306c(i4)) + ", supported=" + Util.m73993S(group.m68307d(i4)));
            }
            m73672H0("  ]");
        }
        boolean z2 = false;
        for (int i5 = 0; !z2 && i5 < immutableListM68298b.size(); i5++) {
            Tracks.Group group2 = (Tracks.Group) immutableListM68298b.get(i5);
            for (int i6 = 0; !z2 && i6 < group2.f74286b; i6++) {
                if (group2.m68312i(i6) && (metadata = group2.m68306c(i6).f73595l) != null && metadata.m70272e() > 0) {
                    m73672H0("  Metadata [");
                    m73665M0(metadata, "    ");
                    m73672H0("  ]");
                    z2 = true;
                }
            }
        }
        m73672H0(C14170v8.i.f104248e);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Y */
    public /* synthetic */ void mo68361Y(AnalyticsListener.EventTime eventTime) {
        AbstractC9721a.m68636u(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Z */
    public void mo68362Z(AnalyticsListener.EventTime eventTime) {
        m73660F0(eventTime, "drmKeysRemoved");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo68363a(AnalyticsListener.EventTime eventTime, long j3, int i3) {
        AbstractC9721a.m68622k0(this, eventTime, j3, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: a0 */
    public void mo68364a0(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b */
    public void mo68365b(AnalyticsListener.EventTime eventTime) {
        m73660F0(eventTime, "drmKeysRestored");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b0 */
    public /* synthetic */ void mo68366b0(AnalyticsListener.EventTime eventTime, int i3, boolean z2) {
        AbstractC9721a.m68632q(this, eventTime, i3, z2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c */
    public void mo68367c(AnalyticsListener.EventTime eventTime, int i3) {
        m73661G0(eventTime, "playbackSuppressionReason", m73671z0(i3));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ void mo68368c0(AnalyticsListener.EventTime eventTime, int i3, int i4, int i5, float f3) {
        AbstractC9721a.m68628n0(this, eventTime, i3, i4, i5, f3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d */
    public void mo68369d(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m73660F0(eventTime, "audioEnabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d0 */
    public /* synthetic */ void mo68370d0(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC9721a.m68592R(this, eventTime, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e */
    public void mo68371e(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
        m73664L0(eventTime, "loadError", iOException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e0 */
    public /* synthetic */ void mo68372e0(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        AbstractC9721a.m68627n(this, eventTime, cueGroup);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f */
    public void mo68373f(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        m73672H0("metadata [" + m73668w0(eventTime));
        m73665M0(metadata, "  ");
        m73672H0(C14170v8.i.f104248e);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f0 */
    public void mo68374f0(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        m73661G0(eventTime, "playbackParameters", playbackParameters.toString());
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo68375g(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        AbstractC9721a.m68590P(this, eventTime, z2, i3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g0 */
    public void mo68376g0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m73660F0(eventTime, "audioDisabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h */
    public void mo68377h(AnalyticsListener.EventTime eventTime, int i3) {
        m73661G0(eventTime, "state", m73656B0(i3));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h0 */
    public void mo68378h0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m73660F0(eventTime, "videoEnabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo68379i(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC9721a.m68624l0(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i0 */
    public void mo68380i0(AnalyticsListener.EventTime eventTime, int i3) {
        m73661G0(eventTime, "repeatMode", m73655A0(i3));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo68381j(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC9721a.m68619j(this, eventTime, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j0 */
    public void mo68382j0(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        m73661G0(eventTime, "videoSize", videoSize.f80862b + ", " + videoSize.f80863c);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k */
    public void mo68383k(AnalyticsListener.EventTime eventTime, boolean z2) {
        m73661G0(eventTime, "shuffleModeEnabled", Boolean.toString(z2));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k0 */
    public /* synthetic */ void mo68384k0(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC9721a.m68615h(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l */
    public void mo68385l(AnalyticsListener.EventTime eventTime, int i3, long j3) {
        m73661G0(eventTime, "droppedFrames", Integer.toString(i3));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l0 */
    public void mo68386l0(AnalyticsListener.EventTime eventTime) {
        m73660F0(eventTime, "drmKeysLoaded");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void mo68387m(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC9721a.m68621k(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m0 */
    public void mo68388m0(AnalyticsListener.EventTime eventTime, float f3) {
        m73661G0(eventTime, "volume", Float.toString(f3));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n */
    public void mo68389n(AnalyticsListener.EventTime eventTime, boolean z2) {
        m73661G0(eventTime, "skipSilenceEnabled", Boolean.toString(z2));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n0 */
    public void mo68390n0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void mo68391o(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC9721a.m68629o(this, eventTime, list);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o0 */
    public void mo68392o0(AnalyticsListener.EventTime eventTime, String str) {
        m73661G0(eventTime, "audioDecoderReleased", str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo68393p(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC9721a.m68614g0(this, eventTime, str, j3, j4);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p0 */
    public void mo68394p0(AnalyticsListener.EventTime eventTime, String str, long j3) {
        m73661G0(eventTime, "videoDecoderInitialized", str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void mo68395q(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC9721a.m68596V(this, eventTime, j3);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q0 */
    public void mo68396q0(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        m73661G0(eventTime, "audioInputFormat", Format.m67569j(format));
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
    public void mo68399s(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i3) {
        m73672H0("mediaItem [" + m73668w0(eventTime) + ", reason=" + m73669x0(i3) + C14170v8.i.f104248e);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s0 */
    public void mo68400s0(AnalyticsListener.EventTime eventTime, boolean z2) {
        m73661G0(eventTime, MRAIDCommunicatorUtil.STATES_LOADING, Boolean.toString(z2));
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
    public void mo68404v(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m73660F0(eventTime, "videoDisabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w */
    public void mo68405w(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x */
    public void mo68406x(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        m73663J0(eventTime, "playerFailed", playbackException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: y */
    public void mo68407y(AnalyticsListener.EventTime eventTime) {
        m73660F0(eventTime, "drmSessionReleased");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z */
    public void mo68408z(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        m73662I0(eventTime, "audioTrackUnderrun", i3 + ", " + j3 + ", " + j4, null);
    }
}
