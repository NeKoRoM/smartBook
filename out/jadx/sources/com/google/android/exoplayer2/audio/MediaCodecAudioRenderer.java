package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.AbstractC2747r;
import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* JADX INFO: renamed from: I0 */
    private final Context f74847I0;

    /* JADX INFO: renamed from: J0 */
    private final AudioRendererEventListener.EventDispatcher f74848J0;

    /* JADX INFO: renamed from: K0 */
    private final AudioSink f74849K0;

    /* JADX INFO: renamed from: L0 */
    private int f74850L0;

    /* JADX INFO: renamed from: M0 */
    private boolean f74851M0;

    /* JADX INFO: renamed from: N0 */
    private Format f74852N0;

    /* JADX INFO: renamed from: O0 */
    private Format f74853O0;

    /* JADX INFO: renamed from: P0 */
    private long f74854P0;

    /* JADX INFO: renamed from: Q0 */
    private boolean f74855Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f74856R0;

    /* JADX INFO: renamed from: S0 */
    private boolean f74857S0;

    /* JADX INFO: renamed from: T0 */
    private boolean f74858T0;

    /* JADX INFO: renamed from: U0 */
    private Renderer.WakeupListener f74859U0;

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m68930a(AudioSink audioSink, @Nullable Object obj) {
            audioSink.mo68746d(AbstractC2747r.m34859a(obj));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class AudioSinkListener implements AudioSink.Listener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediaCodecAudioRenderer f74860a;

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: a */
        public void mo68756a(Exception exc) {
            Log.m73737d("MediaCodecAudioRenderer", "Audio sink error", exc);
            this.f74860a.f74848J0.m68737l(exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: b */
        public void mo68757b(long j3) {
            this.f74860a.f74848J0.m68733B(j3);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: c */
        public void mo68758c() {
            this.f74860a.m67223t();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: d */
        public void mo68759d() {
            if (this.f74860a.f74859U0 != null) {
                this.f74860a.f74859U0.mo67549a();
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: e */
        public void mo68760e() {
            if (this.f74860a.f74859U0 != null) {
                this.f74860a.f74859U0.mo67550b();
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onPositionDiscontinuity() {
            this.f74860a.m68923l1();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z2) {
            this.f74860a.f74848J0.m68734C(z2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onUnderrun(int i3, long j3, long j4) {
            this.f74860a.f74848J0.m68735D(i3, j3, j4);
        }
    }

    /* JADX INFO: renamed from: f1 */
    private static boolean m68906f1(String str) {
        if (Util.f80617a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Util.f80619c)) {
            String str2 = Util.f80618b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g1 */
    private static boolean m68907g1() {
        if (Util.f80617a == 23) {
            String str = Util.f80620d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h1 */
    private int m68908h1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i3;
        if (!"OMX.google.raw.decoder".equals(mediaCodecInfo.f76434a) || (i3 = Util.f80617a) >= 24 || (i3 == 23 && Util.m74063w0(this.f74847I0))) {
            return format.f73598o;
        }
        return -1;
    }

    /* JADX INFO: renamed from: j1 */
    private static List m68909j1(MediaCodecSelector mediaCodecSelector, Format format, boolean z2, AudioSink audioSink) {
        MediaCodecInfo mediaCodecInfoM70258x;
        if (format.f73597n == null) {
            return ImmutableList.m80208z();
        }
        return (!audioSink.mo68743a(format) || (mediaCodecInfoM70258x = MediaCodecUtil.m70258x()) == null) ? MediaCodecUtil.m70256v(mediaCodecSelector, format, z2, false) : ImmutableList.m80194A(mediaCodecInfoM70258x);
    }

    /* JADX INFO: renamed from: m1 */
    private void m68910m1() {
        long currentPositionUs = this.f74849K0.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.f74856R0) {
                currentPositionUs = Math.max(this.f74854P0, currentPositionUs);
            }
            this.f74854P0 = currentPositionUs;
            this.f74856R0 = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: A0 */
    protected void mo68911A0() {
        super.mo68911A0();
        this.f74849K0.handleDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: B0 */
    protected void mo68912B0(DecoderInputBuffer decoderInputBuffer) {
        if (!this.f74855Q0 || decoderInputBuffer.m69047g()) {
            return;
        }
        if (Math.abs(decoderInputBuffer.f75034h - this.f74854P0) > 500000) {
            this.f74854P0 = decoderInputBuffer.f75034h;
        }
        this.f74855Q0 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: D */
    protected DecoderReuseEvaluation mo68913D(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationM70136f = mediaCodecInfo.m70136f(format, format2);
        int i3 = decoderReuseEvaluationM70136f.f75046e;
        if (m70206m0(format2)) {
            i3 |= 32768;
        }
        if (m68908h1(mediaCodecInfo, format2) > this.f74850L0) {
            i3 |= 64;
        }
        int i4 = i3;
        return new DecoderReuseEvaluation(mediaCodecInfo.f76434a, format, format2, i4 != 0 ? 0 : decoderReuseEvaluationM70136f.f75045d, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: E0 */
    protected boolean mo68914E0(long j3, long j4, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, Format format) throws ExoPlaybackException {
        Assertions.m73586e(byteBuffer);
        if (this.f74853O0 != null && (i4 & 2) != 0) {
            ((MediaCodecAdapter) Assertions.m73586e(mediaCodecAdapter)).mo70044e(i3, false);
            return true;
        }
        if (z2) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo70044e(i3, false);
            }
            this.f76453D0.f75023f += i5;
            this.f74849K0.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.f74849K0.mo68747e(byteBuffer, j5, i5)) {
                return false;
            }
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo70044e(i3, false);
            }
            this.f76453D0.f75022e += i5;
            return true;
        } catch (AudioSink.InitializationException e3) {
            throw m67212i(e3, this.f74852N0, e3.f74655c, 5001);
        } catch (AudioSink.WriteException e4) {
            throw m67212i(e4, format, e4.f74660c, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: J0 */
    protected void mo68915J0() throws ExoPlaybackException {
        try {
            this.f74849K0.playToEndOfStream();
        } catch (AudioSink.WriteException e3) {
            throw m67212i(e3, e3.f74661d, e3.f74660c, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: W0 */
    protected boolean mo68916W0(Format format) {
        return this.f74849K0.mo68743a(format);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: X0 */
    protected int mo68917X0(MediaCodecSelector mediaCodecSelector, Format format) {
        boolean z2;
        if (!MimeTypes.m73778o(format.f73597n)) {
            return AbstractC10020r1.m70603b(0);
        }
        int i3 = Util.f80617a >= 21 ? 32 : 0;
        boolean z3 = true;
        boolean z4 = format.f73584I != 0;
        boolean zM70176Y0 = MediaCodecRenderer.m70176Y0(format);
        int i4 = 8;
        if (zM70176Y0 && this.f74849K0.mo68743a(format) && (!z4 || MediaCodecUtil.m70258x() != null)) {
            return AbstractC10020r1.m70604c(4, 8, i3);
        }
        if ((!com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(format.f73597n) || this.f74849K0.mo68743a(format)) && this.f74849K0.mo68743a(Util.m74007Z(2, format.f73576A, format.f73577B))) {
            List listM68909j1 = m68909j1(mediaCodecSelector, format, false, this.f74849K0);
            if (listM68909j1.isEmpty()) {
                return AbstractC10020r1.m70603b(1);
            }
            if (!zM70176Y0) {
                return AbstractC10020r1.m70603b(2);
            }
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listM68909j1.get(0);
            boolean zM70141o = mediaCodecInfo.m70141o(format);
            if (!zM70141o) {
                int i5 = 1;
                while (true) {
                    if (i5 >= listM68909j1.size()) {
                        z3 = zM70141o;
                        z2 = true;
                        break;
                    }
                    MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listM68909j1.get(i5);
                    if (mediaCodecInfo2.m70141o(format)) {
                        mediaCodecInfo = mediaCodecInfo2;
                        z2 = false;
                        break;
                    }
                    i5++;
                }
            } else {
                z3 = zM70141o;
                z2 = true;
                break;
            }
            int i6 = z3 ? 4 : 3;
            if (z3 && mediaCodecInfo.m70143r(format)) {
                i4 = 16;
            }
            return AbstractC10020r1.m70605d(i6, i4, i3, mediaCodecInfo.f76441h ? 64 : 0, z2 ? 128 : 0);
        }
        return AbstractC10020r1.m70603b(1);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo67248b(PlaybackParameters playbackParameters) {
        this.f74849K0.mo68744b(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: c0 */
    protected float mo68918c0(float f3, Format format, Format[] formatArr) {
        int iMax = -1;
        for (Format format2 : formatArr) {
            int i3 = format2.f73577B;
            if (i3 != -1) {
                iMax = Math.max(iMax, i3);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f3 * iMax;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: e0 */
    protected List mo68919e0(MediaCodecSelector mediaCodecSelector, Format format, boolean z2) {
        return MediaCodecUtil.m70257w(m68909j1(mediaCodecSelector, format, z2, this.f74849K0), format);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: f0 */
    protected MediaCodecAdapter.Configuration mo68920f0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f3) {
        this.f74850L0 = m68921i1(mediaCodecInfo, format, m67217n());
        this.f74851M0 = m68906f1(mediaCodecInfo.f76434a);
        MediaFormat mediaFormatM68922k1 = m68922k1(format, mediaCodecInfo.f76436c, this.f74850L0, f3);
        this.f74853O0 = (!com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(mediaCodecInfo.f76435b) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(format.f73597n)) ? null : format;
        return MediaCodecAdapter.Configuration.m70109a(mediaCodecInfo, mediaFormatM68922k1, format, mediaCrypto);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public MediaClock getMediaClock() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.f74849K0.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
        if (getState() == 2) {
            m68910m1();
        }
        return this.f74854P0;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 2) {
            this.f74849K0.setVolume(((Float) obj).floatValue());
        }
        if (i3 == 3) {
            this.f74849K0.mo68750h((AudioAttributes) obj);
            return;
        }
        if (i3 == 6) {
            this.f74849K0.mo68754l((AuxEffectInfo) obj);
            return;
        }
        switch (i3) {
            case 9:
                this.f74849K0.mo68749g(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.f74849K0.setAudioSessionId(((Integer) obj).intValue());
                break;
            case 11:
                this.f74859U0 = (Renderer.WakeupListener) obj;
                break;
            case 12:
                if (Util.f80617a >= 23) {
                    Api23.m68930a(this.f74849K0, obj);
                }
                break;
            default:
                super.handleMessage(i3, obj);
                break;
        }
    }

    /* JADX INFO: renamed from: i1 */
    protected int m68921i1(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int iM68908h1 = m68908h1(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            return iM68908h1;
        }
        for (Format format2 : formatArr) {
            if (mediaCodecInfo.m70136f(format, format2).f75045d != 0) {
                iM68908h1 = Math.max(iM68908h1, m68908h1(mediaCodecInfo, format2));
            }
        }
        return iM68908h1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return super.isEnded() && this.f74849K0.isEnded();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return this.f74849K0.hasPendingData() || super.isReady();
    }

    /* JADX INFO: renamed from: k1 */
    protected MediaFormat m68922k1(Format format, String str, int i3, float f3) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.f73576A);
        mediaFormat.setInteger("sample-rate", format.f73577B);
        MediaFormatUtil.m73763l(mediaFormat, format.f73599p);
        MediaFormatUtil.m73762k(mediaFormat, "max-input-size", i3);
        int i4 = Util.f80617a;
        if (i4 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f && !m68907g1()) {
                mediaFormat.setFloat("operating-rate", f3);
            }
        }
        if (i4 <= 28 && "audio/ac4".equals(format.f73597n)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i4 >= 24 && this.f74849K0.mo68753k(Util.m74007Z(4, format.f73576A, format.f73577B)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i4 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: l1 */
    protected void m68923l1() {
        this.f74856R0 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        this.f74857S0 = true;
        this.f74852N0 = null;
        try {
            this.f74849K0.flush();
            try {
                super.mo67219p();
            } finally {
                this.f74848J0.m68740o(this.f76453D0);
            }
        } catch (Throwable th) {
            try {
                super.mo67219p();
                throw th;
            } finally {
                this.f74848J0.m68740o(this.f76453D0);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: q */
    protected void mo67220q(boolean z2, boolean z3) {
        super.mo67220q(z2, z3);
        this.f74848J0.m68741p(this.f76453D0);
        if (m67213j().f74082a) {
            this.f74849K0.mo68745c();
        } else {
            this.f74849K0.disableTunneling();
        }
        this.f74849K0.mo68751i(m67216m());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) throws ExoPlaybackException {
        super.mo67221r(j3, z2);
        if (this.f74858T0) {
            this.f74849K0.mo68752j();
        } else {
            this.f74849K0.flush();
        }
        this.f74854P0 = j3;
        this.f74855Q0 = true;
        this.f74856R0 = true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: s */
    protected void mo67222s() {
        this.f74849K0.release();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: t0 */
    protected void mo68924t0(Exception exc) {
        Log.m73737d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f74848J0.m68736k(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: u */
    protected void mo67224u() {
        try {
            super.mo67224u();
        } finally {
            if (this.f74857S0) {
                this.f74857S0 = false;
                this.f74849K0.reset();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: u0 */
    protected void mo68925u0(String str, MediaCodecAdapter.Configuration configuration, long j3, long j4) {
        this.f74848J0.m68738m(str, j3, j4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: v */
    protected void mo67225v() {
        super.mo67225v();
        this.f74849K0.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: v0 */
    protected void mo68926v0(String str) {
        this.f74848J0.m68739n(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: w */
    protected void mo67226w() {
        m68910m1();
        this.f74849K0.pause();
        super.mo67226w();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: w0 */
    protected DecoderReuseEvaluation mo68927w0(FormatHolder formatHolder) throws ExoPlaybackException {
        this.f74852N0 = (Format) Assertions.m73586e(formatHolder.f73643b);
        DecoderReuseEvaluation decoderReuseEvaluationMo68927w0 = super.mo68927w0(formatHolder);
        this.f74848J0.m68742q(this.f74852N0, decoderReuseEvaluationMo68927w0);
        return decoderReuseEvaluationMo68927w0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: x0 */
    protected void mo68928x0(Format format, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iM74005Y;
        int i3;
        Format format2 = this.f74853O0;
        int[] iArr = null;
        if (format2 != null) {
            format = format2;
        } else if (m70198Z() != null) {
            if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(format.f73597n)) {
                iM74005Y = format.f73578C;
            } else if (Util.f80617a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iM74005Y = mediaFormat.containsKey("v-bits-per-sample") ? Util.m74005Y(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iM74005Y = mediaFormat.getInteger("pcm-encoding");
            }
            Format formatM67608G = new Format.Builder().m67634g0(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW).m67628a0(iM74005Y).m67617P(format.f73579D).m67618Q(format.f73580E).m67611J(mediaFormat.getInteger("channel-count")).m67635h0(mediaFormat.getInteger("sample-rate")).m67608G();
            if (this.f74851M0 && formatM67608G.f73576A == 6 && (i3 = format.f73576A) < 6) {
                iArr = new int[i3];
                for (int i4 = 0; i4 < format.f73576A; i4++) {
                    iArr[i4] = i4;
                }
            }
            format = formatM67608G;
        }
        try {
            this.f74849K0.mo68755m(format, 0, iArr);
        } catch (AudioSink.ConfigurationException e3) {
            throw m67211h(e3, e3.f74653b, 5001);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: y0 */
    protected void mo68929y0(long j3) {
        this.f74849K0.mo68748f(j3);
    }
}
