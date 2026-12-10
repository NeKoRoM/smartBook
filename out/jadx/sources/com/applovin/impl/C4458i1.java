package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.applovin.impl.i1 */
/* JADX INFO: loaded from: classes11.dex */
final class C4458i1 extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    private final HandlerThread f55048b;

    /* JADX INFO: renamed from: c */
    private Handler f55049c;

    /* JADX INFO: renamed from: h */
    private MediaFormat f55054h;

    /* JADX INFO: renamed from: i */
    private MediaFormat f55055i;

    /* JADX INFO: renamed from: j */
    private MediaCodec.CodecException f55056j;

    /* JADX INFO: renamed from: k */
    private long f55057k;

    /* JADX INFO: renamed from: l */
    private boolean f55058l;

    /* JADX INFO: renamed from: m */
    private IllegalStateException f55059m;

    /* JADX INFO: renamed from: a */
    private final Object f55047a = new Object();

    /* JADX INFO: renamed from: d */
    private final C4753nb f55050d = new C4753nb();

    /* JADX INFO: renamed from: e */
    private final C4753nb f55051e = new C4753nb();

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f55052f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    private final ArrayDeque f55053g = new ArrayDeque();

    C4458i1(HandlerThread handlerThread) {
        this.f55048b = handlerThread;
    }

    /* JADX INFO: renamed from: a */
    private void m48625a(MediaFormat mediaFormat) {
        this.f55051e.m50226a(-2);
        this.f55053g.add(mediaFormat);
    }

    /* JADX INFO: renamed from: a */
    private void m48627a(IllegalStateException illegalStateException) {
        synchronized (this.f55047a) {
            this.f55059m = illegalStateException;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m48628b() {
        if (!this.f55053g.isEmpty()) {
            this.f55055i = (MediaFormat) this.f55053g.getLast();
        }
        this.f55050d.m50225a();
        this.f55051e.m50225a();
        this.f55052f.clear();
        this.f55053g.clear();
        this.f55056j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void m48629b(Runnable runnable) {
        synchronized (this.f55047a) {
            m48631d(runnable);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m48631d(Runnable runnable) {
        if (this.f55058l) {
            return;
        }
        long j3 = this.f55057k - 1;
        this.f55057k = j3;
        if (j3 > 0) {
            return;
        }
        if (j3 < 0) {
            m48627a(new IllegalStateException());
            return;
        }
        m48628b();
        try {
            runnable.run();
        } catch (IllegalStateException e3) {
            m48627a(e3);
        } catch (Exception e4) {
            m48627a(new IllegalStateException(e4));
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m48632d() {
        return this.f55057k > 0 || this.f55058l;
    }

    /* JADX INFO: renamed from: e */
    private void m48633e() {
        m48634f();
        m48635g();
    }

    /* JADX INFO: renamed from: f */
    private void m48634f() {
        IllegalStateException illegalStateException = this.f55059m;
        if (illegalStateException == null) {
            return;
        }
        this.f55059m = null;
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: g */
    private void m48635g() {
        MediaCodec.CodecException codecException = this.f55056j;
        if (codecException == null) {
            return;
        }
        this.f55056j = null;
        throw codecException;
    }

    /* JADX INFO: renamed from: a */
    public int m48636a() {
        synchronized (this.f55047a) {
            try {
                int iM50228d = -1;
                if (m48632d()) {
                    return -1;
                }
                m48633e();
                if (!this.f55050d.m50227c()) {
                    iM50228d = this.f55050d.m50228d();
                }
                return iM50228d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m48637a(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f55047a) {
            try {
                if (m48632d()) {
                    return -1;
                }
                m48633e();
                if (this.f55051e.m50227c()) {
                    return -1;
                }
                int iM50228d = this.f55051e.m50228d();
                if (iM50228d >= 0) {
                    AbstractC4198b1.m46368b(this.f55054h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f55052f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM50228d == -2) {
                    this.f55054h = (MediaFormat) this.f55053g.remove();
                }
                return iM50228d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48638a(MediaCodec mediaCodec) {
        AbstractC4198b1.m46369b(this.f55049c == null);
        this.f55048b.start();
        Handler handler = new Handler(this.f55048b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f55049c = handler;
    }

    /* JADX INFO: renamed from: a */
    public void m48639a(final Runnable runnable) {
        synchronized (this.f55047a) {
            this.f55057k++;
            ((Handler) AbstractC5288xp.m53932a(this.f55049c)).post(new Runnable() { // from class: com.applovin.impl.ey
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54314b.m48629b(runnable);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public MediaFormat m48640c() {
        MediaFormat mediaFormat;
        synchronized (this.f55047a) {
            try {
                mediaFormat = this.f55054h;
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
    public void m48641h() {
        synchronized (this.f55047a) {
            this.f55058l = true;
            this.f55048b.quit();
            m48628b();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f55047a) {
            this.f55056j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i3) {
        synchronized (this.f55047a) {
            this.f55050d.m50226a(i3);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i3, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f55047a) {
            try {
                MediaFormat mediaFormat = this.f55055i;
                if (mediaFormat != null) {
                    m48625a(mediaFormat);
                    this.f55055i = null;
                }
                this.f55051e.m50226a(i3);
                this.f55052f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f55047a) {
            m48625a(mediaFormat);
            this.f55055i = null;
        }
    }
}
