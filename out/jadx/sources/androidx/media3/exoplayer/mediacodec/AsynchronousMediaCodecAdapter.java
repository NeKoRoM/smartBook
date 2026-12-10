package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.decoder.CryptoInfo;
import com.google.common.base.Supplier;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f42122a;

    /* JADX INFO: renamed from: b */
    private final AsynchronousMediaCodecCallback f42123b;

    /* JADX INFO: renamed from: c */
    private final AsynchronousMediaCodecBufferEnqueuer f42124c;

    /* JADX INFO: renamed from: d */
    private final boolean f42125d;

    /* JADX INFO: renamed from: e */
    private boolean f42126e;

    /* JADX INFO: renamed from: f */
    private int f42127f;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Factory implements MediaCodecAdapter.Factory {

        /* JADX INFO: renamed from: a */
        private final Supplier f42128a;

        /* JADX INFO: renamed from: b */
        private final Supplier f42129b;

        /* JADX INFO: renamed from: c */
        private final boolean f42130c;

        public Factory(final int i3, boolean z2) {
            this(new Supplier() { // from class: androidx.media3.exoplayer.mediacodec.d
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m35413e(i3);
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.mediacodec.e
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m35414f(i3);
                }
            }, z2);
        }

        Factory(Supplier supplier, Supplier supplier2, boolean z2) {
            this.f42128a = supplier;
            this.f42129b = supplier2;
            this.f42130c = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ HandlerThread m35413e(int i3) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m35392r(i3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ HandlerThread m35414f(int i3) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m35393s(i3));
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public AsynchronousMediaCodecAdapter mo35415a(MediaCodecAdapter.Configuration configuration) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            String str = configuration.f42164a.f42172a;
            AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter = null;
            try {
                TraceUtil.m32914a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter2 = new AsynchronousMediaCodecAdapter(mediaCodecCreateByCodecName, (HandlerThread) this.f42128a.get(), (HandlerThread) this.f42129b.get(), this.f42130c);
                    try {
                        TraceUtil.m32916c();
                        asynchronousMediaCodecAdapter2.m35395u(configuration.f42165b, configuration.f42167d, configuration.f42168e, configuration.f42169f);
                        return asynchronousMediaCodecAdapter2;
                    } catch (Exception e3) {
                        e = e3;
                        asynchronousMediaCodecAdapter = asynchronousMediaCodecAdapter2;
                        if (asynchronousMediaCodecAdapter != null) {
                            asynchronousMediaCodecAdapter.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Exception e5) {
                e = e5;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    private AsynchronousMediaCodecAdapter(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z2) {
        this.f42122a = mediaCodec;
        this.f42123b = new AsynchronousMediaCodecCallback(handlerThread);
        this.f42124c = new AsynchronousMediaCodecBufferEnqueuer(mediaCodec, handlerThread2);
        this.f42125d = z2;
        this.f42127f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static String m35392r(int i3) {
        return m35394t(i3, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static String m35393s(int i3) {
        return m35394t(i3, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* JADX INFO: renamed from: t */
    private static String m35394t(int i3, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i3 == 1) {
            sb.append("Audio");
        } else if (i3 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i3);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m35395u(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i3) {
        this.f42123b.m35449h(this.f42122a);
        TraceUtil.m32914a("configureCodec");
        this.f42122a.configure(mediaFormat, surface, mediaCrypto, i3);
        TraceUtil.m32916c();
        this.f42124c.m35433q();
        TraceUtil.m32914a("startCodec");
        this.f42122a.start();
        TraceUtil.m32916c();
        this.f42127f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void m35396v(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j3, long j4) {
        onFrameRenderedListener.mo35460a(this, j3, j4);
    }

    /* JADX INFO: renamed from: w */
    private void m35397w() {
        if (this.f42125d) {
            try {
                this.f42124c.m35434r();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: a */
    public boolean mo35398a() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: b */
    public void mo35399b(Bundle bundle) {
        m35397w();
        this.f42122a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: c */
    public void mo35400c(int i3, long j3) {
        this.f42122a.releaseOutputBuffer(i3, j3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: d */
    public int mo35401d(MediaCodec.BufferInfo bufferInfo) {
        this.f42124c.m35429l();
        return this.f42123b.m35446d(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: e */
    public void mo35402e(int i3, boolean z2) {
        this.f42122a.releaseOutputBuffer(i3, z2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: f */
    public MediaFormat mo35403f() {
        return this.f42123b.m35448g();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f42124c.m35428i();
        this.f42122a.flush();
        this.f42123b.m35447e();
        this.f42122a.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: g */
    public ByteBuffer mo35404g(int i3) {
        return this.f42122a.getInputBuffer(i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: h */
    public void mo35405h(Surface surface) {
        m35397w();
        this.f42122a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: i */
    public void mo35406i(int i3, int i4, int i5, long j3, int i6) {
        this.f42124c.m35430m(i3, i4, i5, j3, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: j */
    public int mo35407j() {
        this.f42124c.m35429l();
        return this.f42123b.m35445c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: k */
    public ByteBuffer mo35408k(int i3) {
        return this.f42122a.getOutputBuffer(i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: l */
    public void mo35409l(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        m35397w();
        this.f42122a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.c
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f42272a.m35396v(onFrameRenderedListener, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: m */
    public void mo35410m(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5) {
        this.f42124c.m35431n(i3, i4, cryptoInfo, j3, i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void release() {
        try {
            if (this.f42127f == 1) {
                this.f42124c.m35432p();
                this.f42123b.m35450o();
            }
            this.f42127f = 2;
        } finally {
            if (!this.f42126e) {
                this.f42122a.release();
                this.f42126e = true;
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i3) {
        m35397w();
        this.f42122a.setVideoScalingMode(i3);
    }
}
