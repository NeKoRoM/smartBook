package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class SynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f42269a;

    /* JADX INFO: renamed from: b */
    private ByteBuffer[] f42270b;

    /* JADX INFO: renamed from: c */
    private ByteBuffer[] f42271c;

    /* JADX INFO: loaded from: classes7.dex */
    public static class Factory implements MediaCodecAdapter.Factory {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter$1] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
        /* JADX INFO: renamed from: a */
        public MediaCodecAdapter mo35415a(MediaCodecAdapter.Configuration configuration) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM35619b = m35619b(configuration);
                try {
                    TraceUtil.m32914a("configureCodec");
                    mediaCodecM35619b.configure(configuration.f42165b, configuration.f42167d, configuration.f42168e, configuration.f42169f);
                    TraceUtil.m32916c();
                    TraceUtil.m32914a("startCodec");
                    mediaCodecM35619b.start();
                    TraceUtil.m32916c();
                    return new SynchronousMediaCodecAdapter(mediaCodecM35619b);
                } catch (IOException | RuntimeException e3) {
                    e = e3;
                    mediaCodec = mediaCodecM35619b;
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
        protected MediaCodec m35619b(MediaCodecAdapter.Configuration configuration) throws IOException {
            Assertions.m32644e(configuration.f42164a);
            String str = configuration.f42164a.f42172a;
            TraceUtil.m32914a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            TraceUtil.m32916c();
            return mediaCodecCreateByCodecName;
        }
    }

    private SynchronousMediaCodecAdapter(MediaCodec mediaCodec) {
        this.f42269a = mediaCodec;
        if (Util.f39943a < 21) {
            this.f42270b = mediaCodec.getInputBuffers();
            this.f42271c = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void m35618o(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j3, long j4) {
        onFrameRenderedListener.mo35460a(this, j3, j4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: a */
    public boolean mo35398a() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: b */
    public void mo35399b(Bundle bundle) {
        this.f42269a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: c */
    public void mo35400c(int i3, long j3) {
        this.f42269a.releaseOutputBuffer(i3, j3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: d */
    public int mo35401d(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f42269a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && Util.f39943a < 21) {
                this.f42271c = this.f42269a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: e */
    public void mo35402e(int i3, boolean z2) {
        this.f42269a.releaseOutputBuffer(i3, z2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: f */
    public MediaFormat mo35403f() {
        return this.f42269a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f42269a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: g */
    public ByteBuffer mo35404g(int i3) {
        return Util.f39943a >= 21 ? this.f42269a.getInputBuffer(i3) : ((ByteBuffer[]) Util.m32999i(this.f42270b))[i3];
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: h */
    public void mo35405h(Surface surface) {
        this.f42269a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: i */
    public void mo35406i(int i3, int i4, int i5, long j3, int i6) {
        this.f42269a.queueInputBuffer(i3, i4, i5, j3, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: j */
    public int mo35407j() {
        return this.f42269a.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: k */
    public ByteBuffer mo35408k(int i3) {
        return Util.f39943a >= 21 ? this.f42269a.getOutputBuffer(i3) : ((ByteBuffer[]) Util.m32999i(this.f42271c))[i3];
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: l */
    public void mo35409l(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.f42269a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.y
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f42279a.m35618o(onFrameRenderedListener, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: m */
    public void mo35410m(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5) {
        this.f42269a.queueSecureInputBuffer(i3, i4, cryptoInfo.m33360a(), j3, i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void release() {
        this.f42270b = null;
        this.f42271c = null;
        this.f42269a.release();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i3) {
        this.f42269a.setVideoScalingMode(i3);
    }
}
