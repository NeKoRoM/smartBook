package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.common.base.Supplier;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Deprecated
final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f76376a;

    /* JADX INFO: renamed from: b */
    private final AsynchronousMediaCodecCallback f76377b;

    /* JADX INFO: renamed from: c */
    private final AsynchronousMediaCodecBufferEnqueuer f76378c;

    /* JADX INFO: renamed from: d */
    private final boolean f76379d;

    /* JADX INFO: renamed from: e */
    private boolean f76380e;

    /* JADX INFO: renamed from: f */
    private int f76381f;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Factory implements MediaCodecAdapter.Factory {

        /* JADX INFO: renamed from: a */
        private final Supplier f76382a;

        /* JADX INFO: renamed from: b */
        private final Supplier f76383b;

        /* JADX INFO: renamed from: c */
        private final boolean f76384c;

        public Factory(final int i3, boolean z2) {
            this(new Supplier() { // from class: com.google.android.exoplayer2.mediacodec.b
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m70055e(i3);
                }
            }, new Supplier() { // from class: com.google.android.exoplayer2.mediacodec.c
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m70056f(i3);
                }
            }, z2);
        }

        Factory(Supplier supplier, Supplier supplier2, boolean z2) {
            this.f76382a = supplier;
            this.f76383b = supplier2;
            this.f76384c = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ HandlerThread m70055e(int i3) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m70034r(i3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ HandlerThread m70056f(int i3) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m70035s(i3));
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Factory
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public AsynchronousMediaCodecAdapter mo70057a(MediaCodecAdapter.Configuration configuration) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            String str = configuration.f76426a.f76434a;
            AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter = null;
            try {
                TraceUtil.m73948a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter2 = new AsynchronousMediaCodecAdapter(mediaCodecCreateByCodecName, (HandlerThread) this.f76382a.get(), (HandlerThread) this.f76383b.get(), this.f76384c);
                    try {
                        TraceUtil.m73950c();
                        asynchronousMediaCodecAdapter2.m70037u(configuration.f76427b, configuration.f76429d, configuration.f76430e, configuration.f76431f);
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
        this.f76376a = mediaCodec;
        this.f76377b = new AsynchronousMediaCodecCallback(handlerThread);
        this.f76378c = new AsynchronousMediaCodecBufferEnqueuer(mediaCodec, handlerThread2);
        this.f76379d = z2;
        this.f76381f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static String m70034r(int i3) {
        return m70036t(i3, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static String m70035s(int i3) {
        return m70036t(i3, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* JADX INFO: renamed from: t */
    private static String m70036t(int i3, String str) {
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
    public void m70037u(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i3) {
        this.f76377b.m70091h(this.f76376a);
        TraceUtil.m73948a("configureCodec");
        this.f76376a.configure(mediaFormat, surface, mediaCrypto, i3);
        TraceUtil.m73950c();
        this.f76378c.m70075q();
        TraceUtil.m73948a("startCodec");
        this.f76376a.start();
        TraceUtil.m73950c();
        this.f76381f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void m70038v(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j3, long j4) {
        onFrameRenderedListener.mo70111a(this, j3, j4);
    }

    /* JADX INFO: renamed from: w */
    private void m70039w() {
        if (this.f76379d) {
            try {
                this.f76378c.m70076r();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: a */
    public boolean mo70040a() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: b */
    public void mo70041b(Bundle bundle) {
        m70039w();
        this.f76376a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: c */
    public void mo70042c(int i3, long j3) {
        this.f76376a.releaseOutputBuffer(i3, j3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: d */
    public int mo70043d(MediaCodec.BufferInfo bufferInfo) {
        this.f76378c.m70071l();
        return this.f76377b.m70088d(bufferInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: e */
    public void mo70044e(int i3, boolean z2) {
        this.f76376a.releaseOutputBuffer(i3, z2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: f */
    public MediaFormat mo70045f() {
        return this.f76377b.m70090g();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f76378c.m70070i();
        this.f76376a.flush();
        this.f76377b.m70089e();
        this.f76376a.start();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: g */
    public ByteBuffer mo70046g(int i3) {
        return this.f76376a.getInputBuffer(i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: h */
    public void mo70047h(Surface surface) {
        m70039w();
        this.f76376a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: i */
    public void mo70048i(int i3, int i4, int i5, long j3, int i6) {
        this.f76378c.m70072m(i3, i4, i5, j3, i6);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: j */
    public int mo70049j() {
        this.f76378c.m70071l();
        return this.f76377b.m70087c();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: k */
    public ByteBuffer mo70050k(int i3) {
        return this.f76376a.getOutputBuffer(i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: l */
    public void mo70051l(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5) {
        this.f76378c.m70073n(i3, i4, cryptoInfo, j3, i5);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: m */
    public void mo70052m(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        m70039w();
        this.f76376a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.google.android.exoplayer2.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j3, long j4) {
                this.f76535a.m70038v(onFrameRenderedListener, mediaCodec, j3, j4);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void release() {
        try {
            if (this.f76381f == 1) {
                this.f76378c.m70074p();
                this.f76377b.m70092o();
            }
            this.f76381f = 2;
        } finally {
            if (!this.f76380e) {
                this.f76376a.release();
                this.f76380e = true;
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i3) {
        m70039w();
        this.f76376a.setVideoScalingMode(i3);
    }
}
