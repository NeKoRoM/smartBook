package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
@Deprecated
final class AsynchronousMediaCodecCallback extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    private final HandlerThread f76401b;

    /* JADX INFO: renamed from: c */
    private Handler f76402c;

    /* JADX INFO: renamed from: h */
    private MediaFormat f76407h;

    /* JADX INFO: renamed from: i */
    private MediaFormat f76408i;

    /* JADX INFO: renamed from: j */
    private MediaCodec.CodecException f76409j;

    /* JADX INFO: renamed from: k */
    private long f76410k;

    /* JADX INFO: renamed from: l */
    private boolean f76411l;

    /* JADX INFO: renamed from: m */
    private IllegalStateException f76412m;

    /* JADX INFO: renamed from: a */
    private final Object f76400a = new Object();

    /* JADX INFO: renamed from: d */
    private final IntArrayQueue f76403d = new IntArrayQueue();

    /* JADX INFO: renamed from: e */
    private final IntArrayQueue f76404e = new IntArrayQueue();

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f76405f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    private final ArrayDeque f76406g = new ArrayDeque();

    AsynchronousMediaCodecCallback(HandlerThread handlerThread) {
        this.f76401b = handlerThread;
    }

    /* JADX INFO: renamed from: b */
    private void m70079b(MediaFormat mediaFormat) {
        this.f76404e.m70105a(-2);
        this.f76406g.add(mediaFormat);
    }

    /* JADX INFO: renamed from: f */
    private void m70080f() {
        if (!this.f76406g.isEmpty()) {
            this.f76408i = (MediaFormat) this.f76406g.getLast();
        }
        this.f76403d.m70106b();
        this.f76404e.m70106b();
        this.f76405f.clear();
        this.f76406g.clear();
    }

    /* JADX INFO: renamed from: i */
    private boolean m70081i() {
        return this.f76410k > 0 || this.f76411l;
    }

    /* JADX INFO: renamed from: j */
    private void m70082j() {
        m70083k();
        m70084l();
    }

    /* JADX INFO: renamed from: k */
    private void m70083k() {
        IllegalStateException illegalStateException = this.f76412m;
        if (illegalStateException == null) {
            return;
        }
        this.f76412m = null;
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: l */
    private void m70084l() {
        MediaCodec.CodecException codecException = this.f76409j;
        if (codecException == null) {
            return;
        }
        this.f76409j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m70085m() {
        synchronized (this.f76400a) {
            try {
                if (this.f76411l) {
                    return;
                }
                long j3 = this.f76410k - 1;
                this.f76410k = j3;
                if (j3 > 0) {
                    return;
                }
                if (j3 < 0) {
                    m70086n(new IllegalStateException());
                } else {
                    m70080f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m70086n(IllegalStateException illegalStateException) {
        synchronized (this.f76400a) {
            this.f76412m = illegalStateException;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m70087c() {
        synchronized (this.f76400a) {
            try {
                m70082j();
                int iM70108e = -1;
                if (m70081i()) {
                    return -1;
                }
                if (!this.f76403d.m70107d()) {
                    iM70108e = this.f76403d.m70108e();
                }
                return iM70108e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public int m70088d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f76400a) {
            try {
                m70082j();
                if (m70081i()) {
                    return -1;
                }
                if (this.f76404e.m70107d()) {
                    return -1;
                }
                int iM70108e = this.f76404e.m70108e();
                if (iM70108e >= 0) {
                    Assertions.m73590i(this.f76407h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f76405f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM70108e == -2) {
                    this.f76407h = (MediaFormat) this.f76406g.remove();
                }
                return iM70108e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m70089e() {
        synchronized (this.f76400a) {
            this.f76410k++;
            ((Handler) Util.m74036j(this.f76402c)).post(new Runnable() { // from class: com.google.android.exoplayer2.mediacodec.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76539b.m70085m();
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public MediaFormat m70090g() {
        MediaFormat mediaFormat;
        synchronized (this.f76400a) {
            try {
                mediaFormat = this.f76407h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: h */
    public void m70091h(MediaCodec mediaCodec) {
        Assertions.m73588g(this.f76402c == null);
        this.f76401b.start();
        Handler handler = new Handler(this.f76401b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f76402c = handler;
    }

    /* JADX INFO: renamed from: o */
    public void m70092o() {
        synchronized (this.f76400a) {
            this.f76411l = true;
            this.f76401b.quit();
            m70080f();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f76400a) {
            this.f76409j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i3) {
        synchronized (this.f76400a) {
            this.f76403d.m70105a(i3);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i3, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f76400a) {
            try {
                MediaFormat mediaFormat = this.f76408i;
                if (mediaFormat != null) {
                    m70079b(mediaFormat);
                    this.f76408i = null;
                }
                this.f76404e.m70105a(i3);
                this.f76405f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f76400a) {
            m70079b(mediaFormat);
            this.f76408i = null;
        }
    }
}
