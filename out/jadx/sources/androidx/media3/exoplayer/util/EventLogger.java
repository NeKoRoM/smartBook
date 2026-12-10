package androidx.media3.exoplayer.util;

import android.text.TextUtils;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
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
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.analytics.AbstractC2581a;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import com.google.common.collect.ImmutableList;
import com.json.C14170v8;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class EventLogger implements AnalyticsListener {

    /* JADX INFO: renamed from: e */
    private static final NumberFormat f43592e;

    /* JADX INFO: renamed from: a */
    private final String f43593a;

    /* JADX INFO: renamed from: b */
    private final Timeline.Window f43594b;

    /* JADX INFO: renamed from: c */
    private final Timeline.Period f43595c;

    /* JADX INFO: renamed from: d */
    private final long f43596d;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f43592e = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    /* JADX INFO: renamed from: A0 */
    private String m36846A0(AnalyticsListener.EventTime eventTime) {
        String str = "window=" + eventTime.f40841c;
        if (eventTime.f40842d != null) {
            str = str + ", period=" + eventTime.f40840b.mo32281f(eventTime.f40842d.f42654a);
            if (eventTime.f40842d.m36008c()) {
                str = (str + ", adGroup=" + eventTime.f40842d.f42655b) + ", ad=" + eventTime.f40842d.f42656c;
            }
        }
        return "eventTime=" + m36853H0(eventTime.f40839a - this.f43596d) + ", mediaPos=" + m36853H0(eventTime.f40843e) + ", " + str;
    }

    /* JADX INFO: renamed from: C0 */
    private static String m36847C0(int i3) {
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

    /* JADX INFO: renamed from: D0 */
    private static String m36848D0(int i3) {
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

    /* JADX INFO: renamed from: E */
    private static String m36849E(int i3) {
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

    /* JADX INFO: renamed from: E0 */
    private static String m36850E0(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        return "NONE";
    }

    /* JADX INFO: renamed from: F0 */
    private static String m36851F0(int i3) {
        if (i3 == 0) {
            return "OFF";
        }
        if (i3 != 1) {
            return i3 != 2 ? "?" : "ALL";
        }
        return "ONE";
    }

    /* JADX INFO: renamed from: G0 */
    private static String m36852G0(int i3) {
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

    /* JADX INFO: renamed from: H0 */
    private static String m36853H0(long j3) {
        return j3 == C16907C.TIME_UNSET ? "?" : f43592e.format(j3 / 1000.0f);
    }

    /* JADX INFO: renamed from: I0 */
    private static String m36854I0(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? "?" : "SOURCE_UPDATE";
        }
        return "PLAYLIST_CHANGED";
    }

    /* JADX INFO: renamed from: J0 */
    private static String m36855J0(boolean z2) {
        return z2 ? "[X]" : "[ ]";
    }

    /* JADX INFO: renamed from: K0 */
    private void m36856K0(AnalyticsListener.EventTime eventTime, String str) {
        m36864M0(m36863y0(eventTime, str, null, null));
    }

    /* JADX INFO: renamed from: L0 */
    private void m36857L0(AnalyticsListener.EventTime eventTime, String str, String str2) {
        m36864M0(m36863y0(eventTime, str, str2, null));
    }

    /* JADX INFO: renamed from: N0 */
    private void m36858N0(AnalyticsListener.EventTime eventTime, String str, String str2, Throwable th) {
        m36865P0(m36863y0(eventTime, str, str2, th));
    }

    /* JADX INFO: renamed from: O0 */
    private void m36859O0(AnalyticsListener.EventTime eventTime, String str, Throwable th) {
        m36865P0(m36863y0(eventTime, str, null, th));
    }

    /* JADX INFO: renamed from: Q0 */
    private void m36860Q0(AnalyticsListener.EventTime eventTime, String str, Exception exc) {
        m36858N0(eventTime, "internalError", str, exc);
    }

    /* JADX INFO: renamed from: R0 */
    private void m36861R0(Metadata metadata, String str) {
        for (int i3 = 0; i3 < metadata.m32107e(); i3++) {
            m36864M0(str + metadata.m32106d(i3));
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m36862a(AudioSink.AudioTrackConfig audioTrackConfig) {
        return audioTrackConfig.f41214a + StringUtils.COMMA + audioTrackConfig.f41216c + StringUtils.COMMA + audioTrackConfig.f41215b + StringUtils.COMMA + audioTrackConfig.f41217d + StringUtils.COMMA + audioTrackConfig.f41218e + StringUtils.COMMA + audioTrackConfig.f41219f;
    }

    /* JADX INFO: renamed from: y0 */
    private String m36863y0(AnalyticsListener.EventTime eventTime, String str, String str2, Throwable th) {
        String str3 = str + " [" + m36846A0(eventTime);
        if (th instanceof PlaybackException) {
            str3 = str3 + ", errorCode=" + ((PlaybackException) th).m32143d();
        }
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        String strM32763e = Log.m32763e(th);
        if (!TextUtils.isEmpty(strM32763e)) {
            str3 = str3 + "\n  " + strM32763e.replace("\n", "\n  ") + '\n';
        }
        return str3 + C14170v8.i.f104248e;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: A */
    public void mo34074A(AnalyticsListener.EventTime eventTime, int i3, long j3) {
        m36857L0(eventTime, "droppedFrames", Integer.toString(i3));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B */
    public void mo34075B(AnalyticsListener.EventTime eventTime, String str, long j3) {
        m36857L0(eventTime, "videoDecoderInitialized", str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B0 */
    public void mo34076B0(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        m36857L0(eventTime, "videoInputFormat", Format.m31842j(format));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: C */
    public void mo34077C(AnalyticsListener.EventTime eventTime) {
        m36856K0(eventTime, "drmKeysRestored");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: D */
    public void mo34078D(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        Metadata metadata;
        m36864M0("tracks [" + m36846A0(eventTime));
        ImmutableList immutableListM32487b = tracks.m32487b();
        for (int i3 = 0; i3 < immutableListM32487b.size(); i3++) {
            Tracks.Group group = (Tracks.Group) immutableListM32487b.get(i3);
            m36864M0("  group [");
            for (int i4 = 0; i4 < group.f39639b; i4++) {
                m36864M0("    " + m36855J0(group.m32495f(i4)) + " Track:" + i4 + ", " + Format.m31842j(group.m32491b(i4)) + ", supported=" + Util.m32969X(group.m32492c(i4)));
            }
            m36864M0("  ]");
        }
        boolean z2 = false;
        for (int i5 = 0; !z2 && i5 < immutableListM32487b.size(); i5++) {
            Tracks.Group group2 = (Tracks.Group) immutableListM32487b.get(i5);
            for (int i6 = 0; !z2 && i6 < group2.f39639b; i6++) {
                if (group2.m32495f(i6) && (metadata = group2.m32491b(i6).f38945l) != null && metadata.m32107e() > 0) {
                    m36864M0("  Metadata [");
                    m36861R0(metadata, "    ");
                    m36864M0("  ]");
                    z2 = true;
                }
            }
        }
        m36864M0(C14170v8.i.f104248e);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: F */
    public void mo34079F(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        m36857L0(eventTime, "videoSize", videoSize.f39651b + ", " + videoSize.f39652c);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void mo34080G(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34423Z(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void mo34081H(AnalyticsListener.EventTime eventTime, long j3, int i3) {
        AbstractC2581a.m34453o0(this, eventTime, j3, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: I */
    public void mo34082I(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m36857L0(eventTime, "downstreamFormat", Format.m31842j(mediaLoadData.f42643c));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: J */
    public /* synthetic */ void mo34083J(Player player, AnalyticsListener.Events events) {
        AbstractC2581a.m34399B(this, player, events);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo34084K(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC2581a.m34458r(this, eventTime, deviceInfo);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: L */
    public void mo34085L(AnalyticsListener.EventTime eventTime) {
        m36856K0(eventTime, "drmKeysLoaded");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: M */
    public void mo34086M(AnalyticsListener.EventTime eventTime, Object obj, long j3) {
        m36857L0(eventTime, "renderedFirstFrame", String.valueOf(obj));
    }

    /* JADX INFO: renamed from: M0 */
    protected void m36864M0(String str) {
        Log.m32760b(this.f43593a, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: N */
    public void mo34087N(AnalyticsListener.EventTime eventTime, boolean z2) {
        m36857L0(eventTime, MRAIDCommunicatorUtil.STATES_LOADING, Boolean.toString(z2));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: O */
    public /* synthetic */ void mo34088O(AnalyticsListener.EventTime eventTime, int i3, boolean z2) {
        AbstractC2581a.m34460s(this, eventTime, i3, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: P */
    public void mo34089P(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        m36864M0("metadata [" + m36846A0(eventTime));
        m36861R0(metadata, "  ");
        m36864M0(C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: P0 */
    protected void m36865P0(String str) {
        Log.m32761c(this.f43593a, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ void mo34090Q(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC2581a.m34456q(this, eventTime, list);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: R */
    public void mo34091R(AnalyticsListener.EventTime eventTime, boolean z2) {
        m36857L0(eventTime, "skipSilenceEnabled", Boolean.toString(z2));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: S */
    public void mo34092S(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        m36859O0(eventTime, "playerFailed", playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: T */
    public /* synthetic */ void mo34093T(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34422Y(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: U */
    public void mo34094U(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m36856K0(eventTime, "videoDisabled");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: V */
    public /* synthetic */ void mo34095V(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC2581a.m34455p0(this, eventTime, format);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: W */
    public /* synthetic */ void mo34096W(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC2581a.m34408K(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: X */
    public void mo34097X(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        m36857L0(eventTime, "audioAttributes", audioAttributes.f38820b + StringUtils.COMMA + audioAttributes.f38821c + StringUtils.COMMA + audioAttributes.f38822d + StringUtils.COMMA + audioAttributes.f38823f);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Y */
    public void mo34098Y(AnalyticsListener.EventTime eventTime, int i3) {
        int iMo32286m = eventTime.f40840b.mo32286m();
        int iMo32290t = eventTime.f40840b.mo32290t();
        m36864M0("timeline [" + m36846A0(eventTime) + ", periodCount=" + iMo32286m + ", windowCount=" + iMo32290t + ", reason=" + m36854I0(i3));
        for (int i4 = 0; i4 < Math.min(iMo32286m, 3); i4++) {
            eventTime.f40840b.m32358j(i4, this.f43595c);
            m36864M0("  period [" + m36853H0(this.f43595c.m32376m()) + C14170v8.i.f104248e);
        }
        if (iMo32286m > 3) {
            m36864M0("  ...");
        }
        for (int i5 = 0; i5 < Math.min(iMo32290t, 3); i5++) {
            eventTime.f40840b.m32361r(i5, this.f43594b);
            m36864M0("  window [" + m36853H0(this.f43594b.m32393f()) + ", seekable=" + this.f43594b.f39510j + ", dynamic=" + this.f43594b.f39511k + C14170v8.i.f104248e);
        }
        if (iMo32290t > 3) {
            m36864M0("  ...");
        }
        m36864M0(C14170v8.i.f104248e);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Z */
    public void mo34099Z(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m36856K0(eventTime, "audioDisabled");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: a0 */
    public /* synthetic */ void mo34100a0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34416S(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b */
    public void mo34101b(AnalyticsListener.EventTime eventTime, boolean z2) {
        m36857L0(eventTime, "isPlaying", Boolean.toString(z2));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b0 */
    public void mo34102b0(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append("reason=");
        sb.append(m36849E(i3));
        sb.append(", PositionInfo:old [");
        sb.append("mediaItem=");
        sb.append(positionInfo.f39319d);
        sb.append(", period=");
        sb.append(positionInfo.f39322h);
        sb.append(", pos=");
        sb.append(positionInfo.f39323i);
        if (positionInfo.f39325k != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo.f39324j);
            sb.append(", adGroup=");
            sb.append(positionInfo.f39325k);
            sb.append(", ad=");
            sb.append(positionInfo.f39326l);
        }
        sb.append("], PositionInfo:new [");
        sb.append("mediaItem=");
        sb.append(positionInfo2.f39319d);
        sb.append(", period=");
        sb.append(positionInfo2.f39322h);
        sb.append(", pos=");
        sb.append(positionInfo2.f39323i);
        if (positionInfo2.f39325k != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo2.f39324j);
            sb.append(", adGroup=");
            sb.append(positionInfo2.f39325k);
            sb.append(", ad=");
            sb.append(positionInfo2.f39326l);
        }
        sb.append(C14170v8.i.f104248e);
        m36857L0(eventTime, "positionDiscontinuity", sb.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo34103c(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34419V(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c0 */
    public void mo34104c0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m36856K0(eventTime, "videoEnabled");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d */
    public void mo34105d(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        m36857L0(eventTime, "playWhenReady", z2 + ", " + m36848D0(i3));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d0 */
    public /* synthetic */ void mo34106d0(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC2581a.m34444k(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo34107e(AnalyticsListener.EventTime eventTime, Format format) {
        AbstractC2581a.m34438h(this, eventTime, format);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: e0 */
    public void mo34108e0(AnalyticsListener.EventTime eventTime, float f3) {
        m36857L0(eventTime, "volume", Float.toString(f3));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f */
    public void mo34109f(AnalyticsListener.EventTime eventTime) {
        m36856K0(eventTime, "drmSessionReleased");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f0 */
    public void mo34110f0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
        m36860Q0(eventTime, "loadError", iOException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g */
    public void mo34111g(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g0 */
    public /* synthetic */ void mo34112g0(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34442j(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void mo34113h(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC2581a.m34426b(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: h0 */
    public void mo34114h0(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        m36858N0(eventTime, "audioTrackUnderrun", i3 + ", " + j3 + ", " + j4, null);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i */
    public void mo34115i(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i0 */
    public void mo34116i0(AnalyticsListener.EventTime eventTime, String str, long j3) {
        m36857L0(eventTime, "audioDecoderInitialized", str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo34117j(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC2581a.m34430d(this, eventTime, str, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j0 */
    public void mo34118j0(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        m36857L0(eventTime, "audioTrackInit", m36862a(audioTrackConfig));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo34119k(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        AbstractC2581a.m34435f0(this, eventTime, trackSelectionParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k0 */
    public void mo34120k0(AnalyticsListener.EventTime eventTime, String str) {
        m36857L0(eventTime, "audioDecoderReleased", str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l */
    public void mo34121l(AnalyticsListener.EventTime eventTime, Exception exc) {
        m36860Q0(eventTime, "drmSessionManagerError", exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l0 */
    public void mo34122l0(AnalyticsListener.EventTime eventTime, String str) {
        m36857L0(eventTime, "videoDecoderReleased", str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m */
    public void mo34123m(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i3) {
        m36864M0("mediaItem [" + m36846A0(eventTime) + ", reason=" + m36847C0(i3) + C14170v8.i.f104248e);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m0 */
    public void mo34124m0(AnalyticsListener.EventTime eventTime) {
        m36856K0(eventTime, "drmKeysRemoved");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n */
    public void mo34125n(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m36856K0(eventTime, "audioEnabled");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n0 */
    public /* synthetic */ void mo34126n0(AnalyticsListener.EventTime eventTime, int i3, int i4, int i5, float f3) {
        AbstractC2581a.m34459r0(this, eventTime, i3, i4, i5, f3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o */
    public void mo34127o(AnalyticsListener.EventTime eventTime, int i3, int i4) {
        m36857L0(eventTime, "surfaceSize", i3 + ", " + i4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o0 */
    public /* synthetic */ void mo34128o0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34465w(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p */
    public void mo34129p(AnalyticsListener.EventTime eventTime, int i3) {
        m36857L0(eventTime, "drmSessionAcquired", "state=" + i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p0 */
    public void mo34130p0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void mo34131q(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        AbstractC2581a.m34452o(this, eventTime, commands);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: q0 */
    public /* synthetic */ void mo34132q0(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        AbstractC2581a.m34417T(this, eventTime, z2, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void mo34133r(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC2581a.m34441i0(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: r0 */
    public /* synthetic */ void mo34134r0(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC2581a.m34415R(this, eventTime, playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s */
    public void mo34135s(AnalyticsListener.EventTime eventTime, boolean z2) {
        m36857L0(eventTime, "shuffleModeEnabled", Boolean.toString(z2));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s0 */
    public /* synthetic */ void mo34136s0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34425a0(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t */
    public void mo34137t(AnalyticsListener.EventTime eventTime, int i3) {
        m36857L0(eventTime, "state", m36852G0(i3));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t0 */
    public /* synthetic */ void mo34138t0(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34406I(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: u */
    public void mo34139u(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        m36857L0(eventTime, "audioInputFormat", Format.m31842j(format));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: u0 */
    public void mo34140u0(AnalyticsListener.EventTime eventTime, int i3) {
        m36857L0(eventTime, "repeatMode", m36851F0(i3));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: v */
    public void mo34141v(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        m36857L0(eventTime, "playbackParameters", playbackParameters.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: v0 */
    public /* synthetic */ void mo34142v0(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        AbstractC2581a.m34454p(this, eventTime, cueGroup);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w */
    public void mo34143w(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        m36857L0(eventTime, "audioTrackReleased", m36862a(audioTrackConfig));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo34144w0(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC2581a.m34445k0(this, eventTime, str, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x */
    public void mo34145x(AnalyticsListener.EventTime eventTime, int i3) {
        m36857L0(eventTime, "playbackSuppressionReason", m36850E0(i3));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x0 */
    public /* synthetic */ void mo34146x0(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC2581a.m34418U(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: y */
    public void mo34147y(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m36857L0(eventTime, "upstreamDiscarded", Format.m31842j(mediaLoadData.f42643c));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z */
    public /* synthetic */ void mo34148z(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34405H(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z0 */
    public void mo34149z0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }
}
