package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.MediaClock;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.extractor.VorbisUtil;
import com.google.common.collect.ImmutableList;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* JADX INFO: renamed from: I0 */
    private final Context f41421I0;

    /* JADX INFO: renamed from: J0 */
    private final AudioRendererEventListener.EventDispatcher f41422J0;

    /* JADX INFO: renamed from: K0 */
    private final AudioSink f41423K0;

    /* JADX INFO: renamed from: L0 */
    private int f41424L0;

    /* JADX INFO: renamed from: M0 */
    private boolean f41425M0;

    /* JADX INFO: renamed from: N0 */
    private boolean f41426N0;

    /* JADX INFO: renamed from: O0 */
    private Format f41427O0;

    /* JADX INFO: renamed from: P0 */
    private Format f41428P0;

    /* JADX INFO: renamed from: Q0 */
    private long f41429Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f41430R0;

    /* JADX INFO: renamed from: S0 */
    private boolean f41431S0;

    /* JADX INFO: renamed from: T0 */
    private Renderer.WakeupListener f41432T0;

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m34792a(AudioSink audioSink, @Nullable Object obj) {
            audioSink.mo34593d(AbstractC2747r.m34859a(obj));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private final class AudioSinkListener implements AudioSink.Listener {
        private AudioSinkListener() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: a */
        public void mo34607a(Exception exc) {
            Log.m32762d("MediaCodecAudioRenderer", "Audio sink error", exc);
            MediaCodecAudioRenderer.this.f41422J0.m34582n(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: b */
        public void mo34608b(long j3) {
            MediaCodecAudioRenderer.this.f41422J0.m34578H(j3);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: c */
        public void mo34609c() {
            MediaCodecAudioRenderer.this.m33435D();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: d */
        public void mo34610d() {
            if (MediaCodecAudioRenderer.this.f41432T0 != null) {
                MediaCodecAudioRenderer.this.f41432T0.mo33816a();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: e */
        public void mo34611e() {
            if (MediaCodecAudioRenderer.this.f41432T0 != null) {
                MediaCodecAudioRenderer.this.f41432T0.mo33817b();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: j */
        public void mo34612j(AudioSink.AudioTrackConfig audioTrackConfig) {
            MediaCodecAudioRenderer.this.f41422J0.m34583o(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: k */
        public void mo34613k(AudioSink.AudioTrackConfig audioTrackConfig) {
            MediaCodecAudioRenderer.this.f41422J0.m34584p(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onPositionDiscontinuity() {
            MediaCodecAudioRenderer.this.m34774C1();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z2) {
            MediaCodecAudioRenderer.this.f41422J0.m34579I(z2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onUnderrun(int i3, long j3, long j4) {
            MediaCodecAudioRenderer.this.f41422J0.m34580J(i3, j3, j4);
        }
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z2, Handler handler, AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1, factory, mediaCodecSelector, z2, 44100.0f);
        this.f41421I0 = context.getApplicationContext();
        this.f41423K0 = audioSink;
        this.f41422J0 = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        audioSink.mo34598i(new AudioSinkListener());
    }

    /* JADX INFO: renamed from: A1 */
    private static List m34763A1(MediaCodecSelector mediaCodecSelector, Format format, boolean z2, AudioSink audioSink) {
        MediaCodecInfo mediaCodecInfoM35610x;
        if (format.f38947n == null) {
            return ImmutableList.m80208z();
        }
        return (!audioSink.mo34590a(format) || (mediaCodecInfoM35610x = MediaCodecUtil.m35610x()) == null) ? MediaCodecUtil.m35608v(mediaCodecSelector, format, z2, false) : ImmutableList.m80194A(mediaCodecInfoM35610x);
    }

    /* JADX INFO: renamed from: D1 */
    private void m34764D1() {
        long currentPositionUs = this.f41423K0.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.f41430R0) {
                currentPositionUs = Math.max(this.f41429Q0, currentPositionUs);
            }
            this.f41429Q0 = currentPositionUs;
            this.f41430R0 = false;
        }
    }

    /* JADX INFO: renamed from: u1 */
    private static boolean m34768u1(String str) {
        if (Util.f39943a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Util.f39945c)) {
            String str2 = Util.f39944b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v1 */
    private static boolean m34769v1(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    /* JADX INFO: renamed from: w1 */
    private static boolean m34770w1() {
        if (Util.f39943a == 23) {
            String str = Util.f39946d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x1 */
    private int m34771x1(Format format) {
        AudioOffloadSupport audioOffloadSupportMo34604o = this.f41423K0.mo34604o(format);
        if (!audioOffloadSupportMo34604o.f41206a) {
            return 0;
        }
        int i3 = audioOffloadSupportMo34604o.f41207b ? 1536 : 512;
        return audioOffloadSupportMo34604o.f41208c ? i3 | C13781a.f101803n : i3;
    }

    /* JADX INFO: renamed from: y1 */
    private int m34772y1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i3;
        if (!"OMX.google.raw.decoder".equals(mediaCodecInfo.f42172a) || (i3 = Util.f39943a) >= 24 || (i3 == 23 && Util.m32924A0(this.f41421I0))) {
            return format.f38948o;
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: A */
    protected void mo33432A(boolean z2, boolean z3) {
        super.mo33432A(z2, z3);
        this.f41422J0.m34588t(this.f42191D0);
        if (m33455s().f40804b) {
            this.f41423K0.mo34592c();
        } else {
            this.f41423K0.disableTunneling();
        }
        this.f41423K0.mo34606q(m33459w());
        this.f41423K0.mo34603n(m33454r());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) throws ExoPlaybackException {
        super.mo33433B(j3, z2);
        this.f41423K0.flush();
        this.f41429Q0 = j3;
        this.f41430R0 = true;
    }

    /* JADX INFO: renamed from: B1 */
    protected MediaFormat m34773B1(Format format, String str, int i3, float f3) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.f38925A);
        mediaFormat.setInteger("sample-rate", format.f38926B);
        MediaFormatUtil.m32794l(mediaFormat, format.f38949p);
        MediaFormatUtil.m32793k(mediaFormat, "max-input-size", i3);
        int i4 = Util.f39943a;
        if (i4 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f && !m34770w1()) {
                mediaFormat.setFloat("operating-rate", f3);
            }
        }
        if (i4 <= 28 && "audio/ac4".equals(format.f38947n)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i4 >= 24 && this.f41423K0.mo34601l(Util.m32988e0(4, format.f38925A, format.f38926B)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i4 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: C */
    protected void mo33434C() {
        this.f41423K0.release();
    }

    /* JADX INFO: renamed from: C1 */
    protected void m34774C1() {
        this.f41430R0 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: E */
    protected void mo33436E() {
        try {
            super.mo33436E();
        } finally {
            if (this.f41431S0) {
                this.f41431S0 = false;
                this.f41423K0.reset();
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: F */
    protected void mo33437F() {
        super.mo33437F();
        this.f41423K0.play();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: G */
    protected void mo33438G() {
        m34764D1();
        this.f41423K0.pause();
        super.mo33438G();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: I0 */
    protected void mo34775I0(Exception exc) {
        Log.m32762d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f41422J0.m34581m(exc);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: J0 */
    protected void mo34776J0(String str, MediaCodecAdapter.Configuration configuration, long j3, long j4) {
        this.f41422J0.m34585q(str, j3, j4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: K0 */
    protected void mo34777K0(String str) {
        this.f41422J0.m34586r(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: L0 */
    protected DecoderReuseEvaluation mo34778L0(FormatHolder formatHolder) throws ExoPlaybackException {
        Format format = (Format) Assertions.m32644e(formatHolder.f40669b);
        this.f41427O0 = format;
        DecoderReuseEvaluation decoderReuseEvaluationMo34778L0 = super.mo34778L0(formatHolder);
        this.f41422J0.m34589u(format, decoderReuseEvaluationMo34778L0);
        return decoderReuseEvaluationMo34778L0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: M0 */
    protected void mo34779M0(Format format, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iM32985d0;
        int i3;
        Format format2 = this.f41428P0;
        int[] iArrM37333a = null;
        if (format2 != null) {
            format = format2;
        } else if (m35552k0() != null) {
            Assertions.m32644e(mediaFormat);
            if (MimeTypes.AUDIO_RAW.equals(format.f38947n)) {
                iM32985d0 = format.f38927C;
            } else if (Util.f39943a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iM32985d0 = mediaFormat.containsKey("v-bits-per-sample") ? Util.m32985d0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iM32985d0 = mediaFormat.getInteger("pcm-encoding");
            }
            Format formatM31882H = new Format.Builder().m31909i0(MimeTypes.AUDIO_RAW).m31903c0(iM32985d0).m31892R(format.f38928D).m31893S(format.f38929E).m31902b0(format.f38945l).m31897W(format.f38936b).m31899Y(format.f38937c).m31900Z(format.f38938d).m31911k0(format.f38939f).m31907g0(format.f38940g).m31885K(mediaFormat.getInteger("channel-count")).m31910j0(mediaFormat.getInteger("sample-rate")).m31882H();
            if (this.f41425M0 && formatM31882H.f38925A == 6 && (i3 = format.f38925A) < 6) {
                iArrM37333a = new int[i3];
                for (int i4 = 0; i4 < format.f38925A; i4++) {
                    iArrM37333a[i4] = i4;
                }
            } else if (this.f41426N0) {
                iArrM37333a = VorbisUtil.m37333a(formatM31882H.f38925A);
            }
            format = formatM31882H;
        }
        try {
            if (Util.f39943a >= 29) {
                if (!m35537A0() || m33455s().f40803a == 0) {
                    this.f41423K0.mo34599j(0);
                } else {
                    this.f41423K0.mo34599j(m33455s().f40803a);
                }
            }
            this.f41423K0.mo34600k(format, 0, iArrM37333a);
        } catch (AudioSink.ConfigurationException e3) {
            throw m33452p(e3, e3.f41220b, 5001);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: N0 */
    protected void mo34780N0(long j3) {
        this.f41423K0.mo34595f(j3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: O */
    protected DecoderReuseEvaluation mo34781O(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationM35483e = mediaCodecInfo.m35483e(format, format2);
        int i3 = decoderReuseEvaluationM35483e.f40413e;
        if (m35538B0(format2)) {
            i3 |= 32768;
        }
        if (m34772y1(mediaCodecInfo, format2) > this.f41424L0) {
            i3 |= 64;
        }
        int i4 = i3;
        return new DecoderReuseEvaluation(mediaCodecInfo.f42172a, format, format2, i4 != 0 ? 0 : decoderReuseEvaluationM35483e.f40412d, i4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: P0 */
    protected void mo34782P0() {
        super.mo34782P0();
        this.f41423K0.handleDiscontinuity();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: T0 */
    protected boolean mo34783T0(long j3, long j4, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, Format format) throws ExoPlaybackException {
        Assertions.m32644e(byteBuffer);
        if (this.f41428P0 != null && (i4 & 2) != 0) {
            ((MediaCodecAdapter) Assertions.m32644e(mediaCodecAdapter)).mo35402e(i3, false);
            return true;
        }
        if (z2) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo35402e(i3, false);
            }
            this.f42191D0.f40402f += i5;
            this.f41423K0.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.f41423K0.mo34594e(byteBuffer, j5, i5)) {
                return false;
            }
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo35402e(i3, false);
            }
            this.f42191D0.f40401e += i5;
            return true;
        } catch (AudioSink.InitializationException e3) {
            throw m33453q(e3, this.f41427O0, e3.f41222c, 5001);
        } catch (AudioSink.WriteException e4) {
            throw m33453q(e4, format, e4.f41227c, (!m35537A0() || m33455s().f40803a == 0) ? IronSourceConstants.errorCode_isReadyException : IronSourceConstants.errorCode_loadInProgress);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: Y0 */
    protected void mo34784Y0() throws ExoPlaybackException {
        try {
            this.f41423K0.playToEndOfStream();
        } catch (AudioSink.WriteException e3) {
            throw m33453q(e3, e3.f41228d, e3.f41227c, m35537A0() ? IronSourceConstants.errorCode_loadInProgress : IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo33486b(PlaybackParameters playbackParameters) {
        this.f41423K0.mo34591b(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    public MediaClock getMediaClock() {
        return this;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.f41423K0.getPlaybackParameters();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public long getPositionUs() {
        if (getState() == 2) {
            m34764D1();
        }
        return this.f41429Q0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 2) {
            this.f41423K0.setVolume(((Float) Assertions.m32644e(obj)).floatValue());
        }
        if (i3 == 3) {
            this.f41423K0.mo34597h((AudioAttributes) Assertions.m32644e((AudioAttributes) obj));
            return;
        }
        if (i3 == 6) {
            this.f41423K0.mo34602m((AuxEffectInfo) Assertions.m32644e((AuxEffectInfo) obj));
            return;
        }
        switch (i3) {
            case 9:
                this.f41423K0.mo34596g(((Boolean) Assertions.m32644e(obj)).booleanValue());
                break;
            case 10:
                this.f41423K0.setAudioSessionId(((Integer) Assertions.m32644e(obj)).intValue());
                break;
            case 11:
                this.f41432T0 = (Renderer.WakeupListener) obj;
                break;
            case 12:
                if (Util.f39943a >= 23) {
                    Api23.m34792a(this.f41423K0, obj);
                }
                break;
            default:
                super.handleMessage(i3, obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return super.isEnded() && this.f41423K0.isEnded();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return this.f41423K0.hasPendingData() || super.isReady();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: l1 */
    protected boolean mo34785l1(Format format) {
        if (m33455s().f40803a != 0) {
            int iM34771x1 = m34771x1(format);
            if ((iM34771x1 & 512) != 0) {
                if (m33455s().f40803a == 2 || (iM34771x1 & 1024) != 0) {
                    return true;
                }
                if (format.f38928D == 0 && format.f38929E == 0) {
                    return true;
                }
            }
        }
        return this.f41423K0.mo34590a(format);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: m1 */
    protected int mo34786m1(MediaCodecSelector mediaCodecSelector, Format format) {
        int i3;
        boolean z2;
        if (!androidx.media3.common.MimeTypes.m32127o(format.f38947n)) {
            return AbstractC2909r1.m35802c(0);
        }
        int i4 = Util.f39943a >= 21 ? 32 : 0;
        boolean z3 = true;
        boolean z4 = format.f38934J != 0;
        boolean zM35529n1 = MediaCodecRenderer.m35529n1(format);
        if (!zM35529n1 || (z4 && MediaCodecUtil.m35610x() == null)) {
            i3 = 0;
        } else {
            int iM34771x1 = m34771x1(format);
            if (this.f41423K0.mo34590a(format)) {
                return AbstractC2909r1.m35804e(4, 8, i4, iM34771x1);
            }
            i3 = iM34771x1;
        }
        if ((!MimeTypes.AUDIO_RAW.equals(format.f38947n) || this.f41423K0.mo34590a(format)) && this.f41423K0.mo34590a(Util.m32988e0(2, format.f38925A, format.f38926B))) {
            List listM34763A1 = m34763A1(mediaCodecSelector, format, false, this.f41423K0);
            if (listM34763A1.isEmpty()) {
                return AbstractC2909r1.m35802c(1);
            }
            if (!zM35529n1) {
                return AbstractC2909r1.m35802c(2);
            }
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listM34763A1.get(0);
            boolean zM35488n = mediaCodecInfo.m35488n(format);
            if (!zM35488n) {
                int i5 = 1;
                while (true) {
                    if (i5 >= listM34763A1.size()) {
                        z3 = zM35488n;
                        z2 = true;
                        break;
                    }
                    MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listM34763A1.get(i5);
                    if (mediaCodecInfo2.m35488n(format)) {
                        mediaCodecInfo = mediaCodecInfo2;
                        z2 = false;
                        break;
                    }
                    i5++;
                }
            } else {
                z3 = zM35488n;
                z2 = true;
                break;
            }
            return AbstractC2909r1.m35806g(z3 ? 4 : 3, (z3 && mediaCodecInfo.m35490q(format)) ? 16 : 8, i4, mediaCodecInfo.f42179h ? 64 : 0, z2 ? 128 : 0, i3);
        }
        return AbstractC2909r1.m35802c(1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: n0 */
    protected float mo34787n0(float f3, Format format, Format[] formatArr) {
        int iMax = -1;
        for (Format format2 : formatArr) {
            int i3 = format2.f38926B;
            if (i3 != -1) {
                iMax = Math.max(iMax, i3);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f3 * iMax;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: p0 */
    protected List mo34788p0(MediaCodecSelector mediaCodecSelector, Format format, boolean z2) {
        return MediaCodecUtil.m35609w(m34763A1(mediaCodecSelector, format, z2, this.f41423K0), format);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: q0 */
    protected MediaCodecAdapter.Configuration mo34789q0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f3) {
        this.f41424L0 = m34791z1(mediaCodecInfo, format, m33460x());
        this.f41425M0 = m34768u1(mediaCodecInfo.f42172a);
        this.f41426N0 = m34769v1(mediaCodecInfo.f42172a);
        MediaFormat mediaFormatM34773B1 = m34773B1(format, mediaCodecInfo.f42174c, this.f41424L0, f3);
        this.f41428P0 = (!MimeTypes.AUDIO_RAW.equals(mediaCodecInfo.f42173b) || MimeTypes.AUDIO_RAW.equals(format.f38947n)) ? null : format;
        return MediaCodecAdapter.Configuration.m35458a(mediaCodecInfo, mediaFormatM34773B1, format, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: u0 */
    protected void mo34790u0(DecoderInputBuffer decoderInputBuffer) {
        Format format;
        if (Util.f39943a < 29 || (format = decoderInputBuffer.f40323c) == null || !Objects.equals(format.f38947n, MimeTypes.AUDIO_OPUS) || !m35537A0()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(decoderInputBuffer.f40328i);
        int i3 = ((Format) Assertions.m32644e(decoderInputBuffer.f40323c)).f38928D;
        if (byteBuffer.remaining() == 8) {
            this.f41423K0.mo34605p(i3, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C16907C.NANOS_PER_SECOND));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f41431S0 = true;
        this.f41427O0 = null;
        try {
            this.f41423K0.flush();
            try {
                super.mo33462z();
            } finally {
                this.f41422J0.m34587s(this.f42191D0);
            }
        } catch (Throwable th) {
            try {
                super.mo33462z();
                throw th;
            } finally {
                this.f41422J0.m34587s(this.f42191D0);
            }
        }
    }

    /* JADX INFO: renamed from: z1 */
    protected int m34791z1(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int iM34772y1 = m34772y1(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            return iM34772y1;
        }
        for (Format format2 : formatArr) {
            if (mediaCodecInfo.m35483e(format, format2).f40412d != 0) {
                iM34772y1 = Math.max(iM34772y1, m34772y1(mediaCodecInfo, format2));
            }
        }
        return iM34772y1;
    }
}
