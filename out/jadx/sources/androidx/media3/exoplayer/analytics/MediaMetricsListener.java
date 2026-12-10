package androidx.media3.exoplayer.analytics;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C2433C;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@UnstableApi
public final class MediaMetricsListener implements AnalyticsListener, PlaybackSessionManager.Listener {

    /* JADX INFO: renamed from: A */
    private boolean f40883A;

    /* JADX INFO: renamed from: a */
    private final Context f40884a;

    /* JADX INFO: renamed from: b */
    private final PlaybackSessionManager f40885b;

    /* JADX INFO: renamed from: c */
    private final PlaybackSession f40886c;

    /* JADX INFO: renamed from: i */
    private String f40892i;

    /* JADX INFO: renamed from: j */
    private PlaybackMetrics.Builder f40893j;

    /* JADX INFO: renamed from: k */
    private int f40894k;

    /* JADX INFO: renamed from: n */
    private PlaybackException f40897n;

    /* JADX INFO: renamed from: o */
    private PendingFormatUpdate f40898o;

    /* JADX INFO: renamed from: p */
    private PendingFormatUpdate f40899p;

    /* JADX INFO: renamed from: q */
    private PendingFormatUpdate f40900q;

    /* JADX INFO: renamed from: r */
    private Format f40901r;

    /* JADX INFO: renamed from: s */
    private Format f40902s;

    /* JADX INFO: renamed from: t */
    private Format f40903t;

    /* JADX INFO: renamed from: u */
    private boolean f40904u;

    /* JADX INFO: renamed from: v */
    private int f40905v;

    /* JADX INFO: renamed from: w */
    private boolean f40906w;

    /* JADX INFO: renamed from: x */
    private int f40907x;

    /* JADX INFO: renamed from: y */
    private int f40908y;

    /* JADX INFO: renamed from: z */
    private int f40909z;

    /* JADX INFO: renamed from: e */
    private final Timeline.Window f40888e = new Timeline.Window();

    /* JADX INFO: renamed from: f */
    private final Timeline.Period f40889f = new Timeline.Period();

    /* JADX INFO: renamed from: h */
    private final HashMap f40891h = new HashMap();

    /* JADX INFO: renamed from: g */
    private final HashMap f40890g = new HashMap();

    /* JADX INFO: renamed from: d */
    private final long f40887d = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: l */
    private int f40895l = 0;

    /* JADX INFO: renamed from: m */
    private int f40896m = 0;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class ErrorInfo {

        /* JADX INFO: renamed from: a */
        public final int f40910a;

        /* JADX INFO: renamed from: b */
        public final int f40911b;

        public ErrorInfo(int i3, int i4) {
            this.f40910a = i3;
            this.f40911b = i4;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class PendingFormatUpdate {

        /* JADX INFO: renamed from: a */
        public final Format f40912a;

        /* JADX INFO: renamed from: b */
        public final int f40913b;

        /* JADX INFO: renamed from: c */
        public final String f40914c;

        public PendingFormatUpdate(Format format, int i3, String str) {
            this.f40912a = format;
            this.f40913b = i3;
            this.f40914c = str;
        }
    }

    private MediaMetricsListener(Context context, PlaybackSession playbackSession) {
        this.f40884a = context.getApplicationContext();
        this.f40886c = playbackSession;
        DefaultPlaybackSessionManager defaultPlaybackSessionManager = new DefaultPlaybackSessionManager();
        this.f40885b = defaultPlaybackSessionManager;
        defaultPlaybackSessionManager.mo34327c(this);
    }

    /* JADX INFO: renamed from: C0 */
    private boolean m34346C0(PendingFormatUpdate pendingFormatUpdate) {
        return pendingFormatUpdate != null && pendingFormatUpdate.f40914c.equals(this.f40885b.mo34325a());
    }

    /* JADX INFO: renamed from: D0 */
    public static MediaMetricsListener m34347D0(Context context) {
        MediaMetricsManager mediaMetricsManagerM34504a = AbstractC2670r3.m34504a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM34504a == null) {
            return null;
        }
        return new MediaMetricsListener(context, mediaMetricsManagerM34504a.createPlaybackSession());
    }

    /* JADX INFO: renamed from: E0 */
    private void m34348E0() {
        PlaybackMetrics.Builder builder = this.f40893j;
        if (builder != null && this.f40883A) {
            builder.setAudioUnderrunCount(this.f40909z);
            this.f40893j.setVideoFramesDropped(this.f40907x);
            this.f40893j.setVideoFramesPlayed(this.f40908y);
            Long l2 = (Long) this.f40890g.get(this.f40892i);
            this.f40893j.setNetworkTransferDurationMillis(l2 == null ? 0L : l2.longValue());
            Long l3 = (Long) this.f40891h.get(this.f40892i);
            this.f40893j.setNetworkBytesRead(l3 == null ? 0L : l3.longValue());
            this.f40893j.setStreamSource((l3 == null || l3.longValue() <= 0) ? 0 : 1);
            this.f40886c.reportPlaybackMetrics(this.f40893j.build());
        }
        this.f40893j = null;
        this.f40892i = null;
        this.f40909z = 0;
        this.f40907x = 0;
        this.f40908y = 0;
        this.f40901r = null;
        this.f40902s = null;
        this.f40903t = null;
        this.f40883A = false;
    }

    /* JADX INFO: renamed from: F0 */
    private static int m34349F0(int i3) {
        switch (Util.m32965V(i3)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION /* 6004 */:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G0 */
    private static DrmInitData m34350G0(ImmutableList immutableList) {
        DrmInitData drmInitData;
        UnmodifiableIterator it = immutableList.iterator();
        while (it.hasNext()) {
            Tracks.Group group = (Tracks.Group) it.next();
            for (int i3 = 0; i3 < group.f39639b; i3++) {
                if (group.m32495f(i3) && (drmInitData = group.m32491b(i3).f38950q) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    private static int m34351H0(DrmInitData drmInitData) {
        for (int i3 = 0; i3 < drmInitData.f38882f; i3++) {
            UUID uuid = drmInitData.m31818e(i3).f38884c;
            if (uuid.equals(C2433C.f38840d)) {
                return 3;
            }
            if (uuid.equals(C2433C.f38841e)) {
                return 2;
            }
            if (uuid.equals(C2433C.f38839c)) {
                return 6;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: I0 */
    private static ErrorInfo m34352I0(PlaybackException playbackException, Context context, boolean z2) {
        int i3;
        boolean z3;
        if (playbackException.f39293b == 1001) {
            return new ErrorInfo(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z3 = exoPlaybackException.f40472k == 1;
            i3 = exoPlaybackException.f40476o;
        } else {
            i3 = 0;
            z3 = false;
        }
        Throwable th = (Throwable) Assertions.m32644e(playbackException.getCause());
        if (!(th instanceof IOException)) {
            if (z3 && (i3 == 0 || i3 == 1)) {
                return new ErrorInfo(35, 0);
            }
            if (z3 && i3 == 3) {
                return new ErrorInfo(15, 0);
            }
            if (z3 && i3 == 2) {
                return new ErrorInfo(23, 0);
            }
            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new ErrorInfo(13, Util.m32967W(((MediaCodecRenderer.DecoderInitializationException) th).f42253f));
            }
            if (th instanceof MediaCodecDecoderException) {
                return new ErrorInfo(14, Util.m32967W(((MediaCodecDecoderException) th).f42171c));
            }
            if (th instanceof OutOfMemoryError) {
                return new ErrorInfo(14, 0);
            }
            if (th instanceof AudioSink.InitializationException) {
                return new ErrorInfo(17, ((AudioSink.InitializationException) th).f41221b);
            }
            if (th instanceof AudioSink.WriteException) {
                return new ErrorInfo(18, ((AudioSink.WriteException) th).f41226b);
            }
            if (Util.f39943a < 16 || !(th instanceof MediaCodec.CryptoException)) {
                return new ErrorInfo(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new ErrorInfo(m34349F0(errorCode), errorCode);
        }
        if (th instanceof HttpDataSource.InvalidResponseCodeException) {
            return new ErrorInfo(5, ((HttpDataSource.InvalidResponseCodeException) th).f40145f);
        }
        if ((th instanceof HttpDataSource.InvalidContentTypeException) || (th instanceof ParserException)) {
            return new ErrorInfo(z2 ? 10 : 11, 0);
        }
        boolean z4 = th instanceof HttpDataSource.HttpDataSourceException;
        if (z4 || (th instanceof UdpDataSource.UdpDataSourceException)) {
            if (NetworkTypeObserver.m32798d(context).m32804f() == 1) {
                return new ErrorInfo(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new ErrorInfo(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new ErrorInfo(7, 0);
            }
            return (z4 && ((HttpDataSource.HttpDataSourceException) th).f40143d == 1) ? new ErrorInfo(4, 0) : new ErrorInfo(8, 0);
        }
        if (playbackException.f39293b == 1002) {
            return new ErrorInfo(21, 0);
        }
        if (!(th instanceof DrmSession.DrmSessionException)) {
            if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
                return new ErrorInfo(9, 0);
            }
            Throwable cause2 = ((Throwable) Assertions.m32644e(th.getCause())).getCause();
            return (Util.f39943a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new ErrorInfo(32, 0) : new ErrorInfo(31, 0);
        }
        Throwable th2 = (Throwable) Assertions.m32644e(th.getCause());
        int i4 = Util.f39943a;
        if (i4 >= 21 && (th2 instanceof MediaDrm.MediaDrmStateException)) {
            int iM32967W = Util.m32967W(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new ErrorInfo(m34349F0(iM32967W), iM32967W);
        }
        if (i4 >= 23 && AbstractC2665q3.m34502a(th2)) {
            return new ErrorInfo(27, 0);
        }
        if (i4 >= 18 && (th2 instanceof NotProvisionedException)) {
            return new ErrorInfo(24, 0);
        }
        if (i4 >= 18 && (th2 instanceof DeniedByServerException)) {
            return new ErrorInfo(29, 0);
        }
        if (th2 instanceof UnsupportedDrmException) {
            return new ErrorInfo(23, 0);
        }
        return th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new ErrorInfo(28, 0) : new ErrorInfo(30, 0);
    }

    /* JADX INFO: renamed from: J0 */
    private static Pair m34353J0(String str) {
        String[] strArrM32977a1 = Util.m32977a1(str, "-");
        return Pair.create(strArrM32977a1[0], strArrM32977a1.length >= 2 ? strArrM32977a1[1] : null);
    }

    /* JADX INFO: renamed from: L0 */
    private static int m34354L0(Context context) {
        switch (NetworkTypeObserver.m32798d(context).m32804f()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    /* JADX INFO: renamed from: M0 */
    private static int m34355M0(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f39027c;
        if (localConfiguration == null) {
            return 0;
        }
        int iM33025r0 = Util.m33025r0(localConfiguration.f39126b, localConfiguration.f39127c);
        if (iM33025r0 == 0) {
            return 3;
        }
        if (iM33025r0 != 1) {
            return iM33025r0 != 2 ? 1 : 4;
        }
        return 5;
    }

    /* JADX INFO: renamed from: N0 */
    private static int m34356N0(int i3) {
        if (i3 == 1) {
            return 2;
        }
        if (i3 != 2) {
            return i3 != 3 ? 1 : 4;
        }
        return 3;
    }

    /* JADX INFO: renamed from: O0 */
    private void m34357O0(AnalyticsListener.Events events) {
        for (int i3 = 0; i3 < events.m34153d(); i3++) {
            int iM34151b = events.m34151b(i3);
            AnalyticsListener.EventTime eventTimeM34152c = events.m34152c(iM34151b);
            if (iM34151b == 0) {
                this.f40885b.mo34331g(eventTimeM34152c);
            } else if (iM34151b == 11) {
                this.f40885b.mo34328d(eventTimeM34152c, this.f40894k);
            } else {
                this.f40885b.mo34326b(eventTimeM34152c);
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    private void m34358P0(long j3) {
        int iM34354L0 = m34354L0(this.f40884a);
        if (iM34354L0 != this.f40896m) {
            this.f40896m = iM34354L0;
            this.f40886c.reportNetworkEvent(AbstractC2609f2.m34479a().setNetworkType(iM34354L0).setTimeSinceCreatedMillis(j3 - this.f40887d).build());
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m34359Q0(long j3) {
        PlaybackException playbackException = this.f40897n;
        if (playbackException == null) {
            return;
        }
        ErrorInfo errorInfoM34352I0 = m34352I0(playbackException, this.f40884a, this.f40905v == 4);
        this.f40886c.reportPlaybackErrorEvent(AbstractC2590b3.m34472a().setTimeSinceCreatedMillis(j3 - this.f40887d).setErrorCode(errorInfoM34352I0.f40910a).setSubErrorCode(errorInfoM34352I0.f40911b).setException(playbackException).build());
        this.f40883A = true;
        this.f40897n = null;
    }

    /* JADX INFO: renamed from: R0 */
    private void m34360R0(Player player, AnalyticsListener.Events events, long j3) {
        if (player.getPlaybackState() != 2) {
            this.f40904u = false;
        }
        if (player.mo31917c() == null) {
            this.f40906w = false;
        } else if (events.m34150a(10)) {
            this.f40906w = true;
        }
        int iM34368Z0 = m34368Z0(player);
        if (this.f40895l != iM34368Z0) {
            this.f40895l = iM34368Z0;
            this.f40883A = true;
            this.f40886c.reportPlaybackStateEvent(AbstractC2645m3.m34494a().setState(this.f40895l).setTimeSinceCreatedMillis(j3 - this.f40887d).build());
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m34361S0(Player player, AnalyticsListener.Events events, long j3) {
        if (events.m34150a(2)) {
            Tracks currentTracks = player.getCurrentTracks();
            boolean zM32488c = currentTracks.m32488c(2);
            boolean zM32488c2 = currentTracks.m32488c(1);
            boolean zM32488c3 = currentTracks.m32488c(3);
            if (zM32488c || zM32488c2 || zM32488c3) {
                if (!zM32488c) {
                    m34366X0(j3, null, 0);
                }
                if (!zM32488c2) {
                    m34362T0(j3, null, 0);
                }
                if (!zM32488c3) {
                    m34364V0(j3, null, 0);
                }
            }
        }
        if (m34346C0(this.f40898o)) {
            PendingFormatUpdate pendingFormatUpdate = this.f40898o;
            Format format = pendingFormatUpdate.f40912a;
            if (format.f38953t != -1) {
                m34366X0(j3, format, pendingFormatUpdate.f40913b);
                this.f40898o = null;
            }
        }
        if (m34346C0(this.f40899p)) {
            PendingFormatUpdate pendingFormatUpdate2 = this.f40899p;
            m34362T0(j3, pendingFormatUpdate2.f40912a, pendingFormatUpdate2.f40913b);
            this.f40899p = null;
        }
        if (m34346C0(this.f40900q)) {
            PendingFormatUpdate pendingFormatUpdate3 = this.f40900q;
            m34364V0(j3, pendingFormatUpdate3.f40912a, pendingFormatUpdate3.f40913b);
            this.f40900q = null;
        }
    }

    /* JADX INFO: renamed from: T0 */
    private void m34362T0(long j3, Format format, int i3) {
        if (Util.m32981c(this.f40902s, format)) {
            return;
        }
        int i4 = (this.f40902s == null && i3 == 0) ? 1 : i3;
        this.f40902s = format;
        m34367Y0(0, j3, format, i4);
    }

    /* JADX INFO: renamed from: U0 */
    private void m34363U0(Player player, AnalyticsListener.Events events) {
        DrmInitData drmInitDataM34350G0;
        if (events.m34150a(0)) {
            AnalyticsListener.EventTime eventTimeM34152c = events.m34152c(0);
            if (this.f40893j != null) {
                m34365W0(eventTimeM34152c.f40840b, eventTimeM34152c.f40842d);
            }
        }
        if (events.m34150a(2) && this.f40893j != null && (drmInitDataM34350G0 = m34350G0(player.getCurrentTracks().m32487b())) != null) {
            AbstractC2654o2.m34497a(Util.m32999i(this.f40893j)).setDrmType(m34351H0(drmInitDataM34350G0));
        }
        if (events.m34150a(1011)) {
            this.f40909z++;
        }
    }

    /* JADX INFO: renamed from: V0 */
    private void m34364V0(long j3, Format format, int i3) {
        if (Util.m32981c(this.f40903t, format)) {
            return;
        }
        int i4 = (this.f40903t == null && i3 == 0) ? 1 : i3;
        this.f40903t = format;
        m34367Y0(2, j3, format, i4);
    }

    /* JADX INFO: renamed from: W0 */
    private void m34365W0(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        int iMo32281f;
        PlaybackMetrics.Builder builder = this.f40893j;
        if (mediaPeriodId == null || (iMo32281f = timeline.mo32281f(mediaPeriodId.f42654a)) == -1) {
            return;
        }
        timeline.m32358j(iMo32281f, this.f40889f);
        timeline.m32361r(this.f40889f.f39477d, this.f40888e);
        builder.setStreamType(m34355M0(this.f40888e.f39505d));
        Timeline.Window window = this.f40888e;
        if (window.f39516p != C16907C.TIME_UNSET && !window.f39514n && !window.f39511k && !window.m32395h()) {
            builder.setMediaDurationMillis(this.f40888e.m32393f());
        }
        builder.setPlaybackType(this.f40888e.m32395h() ? 2 : 1);
        this.f40883A = true;
    }

    /* JADX INFO: renamed from: X0 */
    private void m34366X0(long j3, Format format, int i3) {
        if (Util.m32981c(this.f40901r, format)) {
            return;
        }
        int i4 = (this.f40901r == null && i3 == 0) ? 1 : i3;
        this.f40901r = format;
        m34367Y0(1, j3, format, i4);
    }

    /* JADX INFO: renamed from: Y0 */
    private void m34367Y0(int i3, long j3, Format format, int i4) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = AbstractC2683u1.m34509a(i3).setTimeSinceCreatedMillis(j3 - this.f40887d);
        if (format != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(m34356N0(i4));
            String str = format.f38946m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = format.f38947n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = format.f38944k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i5 = format.f38943j;
            if (i5 != -1) {
                timeSinceCreatedMillis.setBitrate(i5);
            }
            int i6 = format.f38952s;
            if (i6 != -1) {
                timeSinceCreatedMillis.setWidth(i6);
            }
            int i7 = format.f38953t;
            if (i7 != -1) {
                timeSinceCreatedMillis.setHeight(i7);
            }
            int i8 = format.f38925A;
            if (i8 != -1) {
                timeSinceCreatedMillis.setChannelCount(i8);
            }
            int i9 = format.f38926B;
            if (i9 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i9);
            }
            String str4 = format.f38938d;
            if (str4 != null) {
                Pair pairM34353J0 = m34353J0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairM34353J0.first);
                Object obj = pairM34353J0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f3 = format.f38954u;
            if (f3 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f3);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f40883A = true;
        this.f40886c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    /* JADX INFO: renamed from: Z0 */
    private int m34368Z0(Player player) {
        int playbackState = player.getPlaybackState();
        if (this.f40904u) {
            return 5;
        }
        if (this.f40906w) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i3 = this.f40895l;
            if (i3 == 0 || i3 == 2) {
                return 2;
            }
            if (player.getPlayWhenReady()) {
                return player.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (player.getPlayWhenReady()) {
                return player.getPlaybackSuppressionReason() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.f40895l == 0) {
            return this.f40895l;
        }
        return 12;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void mo34074A(AnalyticsListener.EventTime eventTime, int i3, long j3) {
        AbstractC2581a.m34398A(this, eventTime, i3, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: A0 */
    public void mo34369A0(AnalyticsListener.EventTime eventTime, String str) {
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f40842d;
        if (mediaPeriodId == null || !mediaPeriodId.m36008c()) {
            m34348E0();
            this.f40892i = str;
            this.f40893j = AbstractC2664q2.m34501a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.2.1");
            m34365W0(eventTime.f40840b, eventTime.f40842d);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B */
    public /* synthetic */ void mo34075B(AnalyticsListener.EventTime eventTime, String str, long j3) {
        AbstractC2581a.m34443j0(this, eventTime, str, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: B0 */
    public /* synthetic */ void mo34076B0(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC2581a.m34457q0(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void mo34077C(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34464v(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: D */
    public /* synthetic */ void mo34078D(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        AbstractC2581a.m34437g0(this, eventTime, tracks);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: E */
    public void mo34370E(AnalyticsListener.EventTime eventTime, String str, boolean z2) {
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f40842d;
        if ((mediaPeriodId == null || !mediaPeriodId.m36008c()) && str.equals(this.f40892i)) {
            m34348E0();
        }
        this.f40890g.remove(str);
        this.f40891h.remove(str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: F */
    public void mo34079F(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        PendingFormatUpdate pendingFormatUpdate = this.f40898o;
        if (pendingFormatUpdate != null) {
            Format format = pendingFormatUpdate.f40912a;
            if (format.f38953t == -1) {
                this.f40898o = new PendingFormatUpdate(format.m31843b().m31916p0(videoSize.f39651b).m31895U(videoSize.f39652c).m31882H(), pendingFormatUpdate.f40913b, pendingFormatUpdate.f40914c);
            }
        }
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
        if (eventTime.f40842d == null) {
            return;
        }
        PendingFormatUpdate pendingFormatUpdate = new PendingFormatUpdate((Format) Assertions.m32644e(mediaLoadData.f42643c), mediaLoadData.f42644d, this.f40885b.mo34329e(eventTime.f40840b, (MediaSource.MediaPeriodId) Assertions.m32644e(eventTime.f40842d)));
        int i3 = mediaLoadData.f42642b;
        if (i3 != 0) {
            if (i3 == 1) {
                this.f40899p = pendingFormatUpdate;
                return;
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                this.f40900q = pendingFormatUpdate;
                return;
            }
        }
        this.f40898o = pendingFormatUpdate;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: J */
    public void mo34083J(Player player, AnalyticsListener.Events events) {
        if (events.m34153d() == 0) {
            return;
        }
        m34357O0(events);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m34363U0(player, events);
        m34359Q0(jElapsedRealtime);
        m34361S0(player, events, jElapsedRealtime);
        m34358P0(jElapsedRealtime);
        m34360R0(player, events, jElapsedRealtime);
        if (events.m34150a(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED)) {
            this.f40885b.mo34332h(events.m34152c(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo34084K(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC2581a.m34458r(this, eventTime, deviceInfo);
    }

    /* JADX INFO: renamed from: K0 */
    public LogSessionId m34371K0() {
        return this.f40886c.getSessionId();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: L */
    public /* synthetic */ void mo34085L(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34462t(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: M */
    public /* synthetic */ void mo34086M(AnalyticsListener.EventTime eventTime, Object obj, long j3) {
        AbstractC2581a.m34420W(this, eventTime, obj, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: N */
    public /* synthetic */ void mo34087N(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34400C(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: O */
    public /* synthetic */ void mo34088O(AnalyticsListener.EventTime eventTime, int i3, boolean z2) {
        AbstractC2581a.m34460s(this, eventTime, i3, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: P */
    public /* synthetic */ void mo34089P(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        AbstractC2581a.m34409L(this, eventTime, metadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ void mo34090Q(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC2581a.m34456q(this, eventTime, list);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: R */
    public /* synthetic */ void mo34091R(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34429c0(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: S */
    public void mo34092S(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        this.f40897n = playbackException;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: T */
    public /* synthetic */ void mo34093T(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34422Y(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: U */
    public void mo34094U(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.f40907x += decoderCounters.f40403g;
        this.f40908y += decoderCounters.f40401e;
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
    public /* synthetic */ void mo34097X(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        AbstractC2581a.m34424a(this, eventTime, audioAttributes);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Y */
    public /* synthetic */ void mo34098Y(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34433e0(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Z */
    public /* synthetic */ void mo34099Z(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC2581a.m34434f(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: a */
    public void mo34372a(AnalyticsListener.EventTime eventTime, String str, String str2) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: a0 */
    public /* synthetic */ void mo34100a0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34416S(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo34101b(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34401D(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: b0 */
    public void mo34102b0(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
        if (i3 == 1) {
            this.f40904u = true;
        }
        this.f40894k = i3;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo34103c(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34419V(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ void mo34104c0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC2581a.m34451n0(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo34105d(AnalyticsListener.EventTime eventTime, boolean z2, int i3) {
        AbstractC2581a.m34410M(this, eventTime, z2, i3);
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
    public /* synthetic */ void mo34108e0(AnalyticsListener.EventTime eventTime, float f3) {
        AbstractC2581a.m34461s0(this, eventTime, f3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo34109f(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34468z(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: f0 */
    public void mo34110f0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
        this.f40905v = mediaLoadData.f42641a;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: g */
    public void mo34111g(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f40842d;
        if (mediaPeriodId != null) {
            String strMo34329e = this.f40885b.mo34329e(eventTime.f40840b, (MediaSource.MediaPeriodId) Assertions.m32644e(mediaPeriodId));
            Long l2 = (Long) this.f40891h.get(strMo34329e);
            Long l3 = (Long) this.f40890g.get(strMo34329e);
            this.f40891h.put(strMo34329e, Long.valueOf((l2 == null ? 0L : l2.longValue()) + j3));
            this.f40890g.put(strMo34329e, Long.valueOf((l3 != null ? l3.longValue() : 0L) + ((long) i3)));
        }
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
    public /* synthetic */ void mo34114h0(AnalyticsListener.EventTime eventTime, int i3, long j3, long j4) {
        AbstractC2581a.m34450n(this, eventTime, i3, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo34115i(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34403F(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: i0 */
    public /* synthetic */ void mo34116i0(AnalyticsListener.EventTime eventTime, String str, long j3) {
        AbstractC2581a.m34428c(this, eventTime, str, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo34117j(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC2581a.m34430d(this, eventTime, str, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ void mo34118j0(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC2581a.m34446l(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo34119k(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        AbstractC2581a.m34435f0(this, eventTime, trackSelectionParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: k0 */
    public /* synthetic */ void mo34120k0(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC2581a.m34432e(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void mo34121l(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC2581a.m34467y(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: l0 */
    public /* synthetic */ void mo34122l0(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC2581a.m34447l0(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void mo34123m(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i3) {
        AbstractC2581a.m34407J(this, eventTime, mediaItem, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: m0 */
    public /* synthetic */ void mo34124m0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34463u(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo34125n(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC2581a.m34436g(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: n0 */
    public /* synthetic */ void mo34126n0(AnalyticsListener.EventTime eventTime, int i3, int i4, int i5, float f3) {
        AbstractC2581a.m34459r0(this, eventTime, i3, i4, i5, f3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void mo34127o(AnalyticsListener.EventTime eventTime, int i3, int i4) {
        AbstractC2581a.m34431d0(this, eventTime, i3, i4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: o0 */
    public /* synthetic */ void mo34128o0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34465w(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo34129p(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34466x(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: p0 */
    public /* synthetic */ void mo34130p0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34404G(this, eventTime, loadEventInfo, mediaLoadData);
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
    public /* synthetic */ void mo34135s(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34427b0(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: s0 */
    public /* synthetic */ void mo34136s0(AnalyticsListener.EventTime eventTime) {
        AbstractC2581a.m34425a0(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void mo34137t(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34412O(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: t0 */
    public /* synthetic */ void mo34138t0(AnalyticsListener.EventTime eventTime, long j3) {
        AbstractC2581a.m34406I(this, eventTime, j3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void mo34139u(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC2581a.m34440i(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: u0 */
    public /* synthetic */ void mo34140u0(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34421X(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void mo34141v(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        AbstractC2581a.m34411N(this, eventTime, playbackParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: v0 */
    public /* synthetic */ void mo34142v0(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        AbstractC2581a.m34454p(this, eventTime, cueGroup);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void mo34143w(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC2581a.m34448m(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo34144w0(AnalyticsListener.EventTime eventTime, String str, long j3, long j4) {
        AbstractC2581a.m34445k0(this, eventTime, str, j3, j4);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x */
    public /* synthetic */ void mo34145x(AnalyticsListener.EventTime eventTime, int i3) {
        AbstractC2581a.m34413P(this, eventTime, i3);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: x0 */
    public /* synthetic */ void mo34146x0(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC2581a.m34418U(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: y */
    public /* synthetic */ void mo34147y(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34439h0(this, eventTime, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: y0 */
    public void mo34373y0(AnalyticsListener.EventTime eventTime, String str) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z */
    public /* synthetic */ void mo34148z(AnalyticsListener.EventTime eventTime, boolean z2) {
        AbstractC2581a.m34405H(this, eventTime, z2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: z0 */
    public /* synthetic */ void mo34149z0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC2581a.m34402E(this, eventTime, loadEventInfo, mediaLoadData);
    }
}
