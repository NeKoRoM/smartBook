package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class SynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f76532a;

    /* JADX INFO: renamed from: b */
    private ByteBuffer[] f76533b;

    /* JADX INFO: renamed from: c */
    private ByteBuffer[] f76534c;

    /* JADX INFO: loaded from: classes9.dex */
    public static class Factory implements MediaCodecAdapter.Factory {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter$1] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Factory
        /* JADX INFO: renamed from: a */
        public MediaCodecAdapter mo70057a(MediaCodecAdapter.Configuration configuration) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM70267b = m70267b(configuration);
                try {
                    TraceUtil.m73948a("configureCodec");
                    mediaCodecM70267b.configure(configuration.f76427b, configuration.f76429d, configuration.f76430e, configuration.f76431f);
                    TraceUtil.m73950c();
                    TraceUtil.m73948a("startCodec");
                    mediaCodecM70267b.start();
                    TraceUtil.m73950c();
                    return new SynchronousMediaCodecAdapter(mediaCodecM70267b);
                } catch (IOException | RuntimeException e3) {
                    e = e3;
                    mediaCodec = mediaCodecM70267b;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e4) {
                e = e4;
            } catch (RuntimeException e5) {
                e = e5;
            }
        }

        /* JADX INFO: renamed from: b */
        protected MediaCodec m70267b(MediaCodecAdapter.Configuration configuration) throws IOException {
            Assertions.m73586e(configuration.f76426a);
            String str = configuration.f76426a.f76434a;
            TraceUtil.m73948a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            TraceUtil.m73950c();
            return mediaCodecCreateByCodecName;
        }
    }

    private SynchronousMediaCodecAdapter(MediaCodec mediaCodec) {
        this.f76532a = mediaCodec;
        if (Util.f80617a < 21) {
            this.f76533b = mediaCodec.getInputBuffers();
            this.f76534c = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void m70266o(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j3, long j4) {
        onFrameRenderedListener.mo70111a(this, j3, j4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: a */
    public boolean mo70040a() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: b */
    public void mo70041b(Bundle bundle) {
        this.f76532a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: c */
    public void mo70042c(int i3, long j3) {
        this.f76532a.releaseOutputBuffer(i3, j3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: d */
    public int mo70043d(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f76532a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && Util.f80617a < 21) {
                this.f76534c = this.f76532a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: e */
    public void mo70044e(int i3, boolean z2) {
        this.f76532a.releaseOutputBuffer(i3, z2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: f */
    public MediaFormat mo70045f() {
        return this.f76532a.getOutputFormat();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f76532a.flush();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: g */
    public ByteBuffer mo70046g(int i3) {
        return Util.f80617a >= 21 ? this.f76532a.getInputBuffer(i3) : ((ByteBuffer[]) Util.m74036j(this.f76533b))[i3];
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: h */
    public void mo70047h(Surface surface) {
        this.f76532a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: i */
    public void mo70048i(int i3, int i4, int i5, long j3, int i6) {
        this.f76532a.queueInputBuffer(i3, i4, i5, j3, i6);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: j */
    public int mo70049j() {
        return this.f76532a.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: k */
    public ByteBuffer mo70050k(int i3) {
        return Util.f80617a >= 21 ? this.f76532a.getOutputBuffer(i3) : ((ByteBuffer[]) Util.m74036j(this.f76534c))[i3];
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: l */
    public void mo70051l(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5) {
        this.f76532a.queueSecureInputBuffer(i3, i4, cryptoInfo.m69053a(), j3, i5);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: m */
    public void mo70052m(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.f76532a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.google.android.exoplayer2.mediacodec.i
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f76542a.m70266o(onFrameRenderedListener, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void release() {
        this.f76533b = null;
        this.f76534c = null;
        this.f76532a.release();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i3) {
        this.f76532a.setVideoScalingMode(i3);
    }
}
