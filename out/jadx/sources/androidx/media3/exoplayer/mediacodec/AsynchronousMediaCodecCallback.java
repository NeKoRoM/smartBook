package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.RequiresApi;
import androidx.collection.CircularIntArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class AsynchronousMediaCodecCallback extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    private final HandlerThread f42147b;

    /* JADX INFO: renamed from: c */
    private Handler f42148c;

    /* JADX INFO: renamed from: h */
    private MediaFormat f42153h;

    /* JADX INFO: renamed from: i */
    private MediaFormat f42154i;

    /* JADX INFO: renamed from: j */
    private MediaCodec.CodecException f42155j;

    /* JADX INFO: renamed from: k */
    private long f42156k;

    /* JADX INFO: renamed from: l */
    private boolean f42157l;

    /* JADX INFO: renamed from: m */
    private IllegalStateException f42158m;

    /* JADX INFO: renamed from: a */
    private final Object f42146a = new Object();

    /* JADX INFO: renamed from: d */
    private final CircularIntArray f42149d = new CircularIntArray();

    /* JADX INFO: renamed from: e */
    private final CircularIntArray f42150e = new CircularIntArray();

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f42151f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    private final ArrayDeque f42152g = new ArrayDeque();

    AsynchronousMediaCodecCallback(HandlerThread handlerThread) {
        this.f42147b = handlerThread;
    }

    /* JADX INFO: renamed from: b */
    private void m35437b(MediaFormat mediaFormat) {
        this.f42150e.m2202a(-2);
        this.f42152g.add(mediaFormat);
    }

    /* JADX INFO: renamed from: f */
    private void m35438f() {
        if (!this.f42152g.isEmpty()) {
            this.f42154i = (MediaFormat) this.f42152g.getLast();
        }
        this.f42149d.m2203b();
        this.f42150e.m2203b();
        this.f42151f.clear();
        this.f42152g.clear();
    }

    /* JADX INFO: renamed from: i */
    private boolean m35439i() {
        return this.f42156k > 0 || this.f42157l;
    }

    /* JADX INFO: renamed from: j */
    private void m35440j() {
        m35441k();
        m35442l();
    }

    /* JADX INFO: renamed from: k */
    private void m35441k() {
        IllegalStateException illegalStateException = this.f42158m;
        if (illegalStateException == null) {
            return;
        }
        this.f42158m = null;
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: l */
    private void m35442l() {
        MediaCodec.CodecException codecException = this.f42155j;
        if (codecException == null) {
            return;
        }
        this.f42155j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m35443m() {
        synchronized (this.f42146a) {
            try {
                if (this.f42157l) {
                    return;
                }
                long j3 = this.f42156k - 1;
                this.f42156k = j3;
                if (j3 > 0) {
                    return;
                }
                if (j3 < 0) {
                    m35444n(new IllegalStateException());
                } else {
                    m35438f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m35444n(IllegalStateException illegalStateException) {
        synchronized (this.f42146a) {
            this.f42158m = illegalStateException;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m35445c() {
        synchronized (this.f42146a) {
            try {
                m35440j();
                int iM2205e = -1;
                if (m35439i()) {
                    return -1;
                }
                if (!this.f42149d.m2204d()) {
                    iM2205e = this.f42149d.m2205e();
                }
                return iM2205e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public int m35446d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f42146a) {
            try {
                m35440j();
                if (m35439i()) {
                    return -1;
                }
                if (this.f42150e.m2204d()) {
                    return -1;
                }
                int iM2205e = this.f42150e.m2205e();
                if (iM2205e >= 0) {
                    Assertions.m32648i(this.f42153h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f42151f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM2205e == -2) {
                    this.f42153h = (MediaFormat) this.f42152g.remove();
                }
                return iM2205e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m35447e() {
        synchronized (this.f42146a) {
            this.f42156k++;
            ((Handler) Util.m32999i(this.f42148c)).post(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42276b.m35443m();
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public MediaFormat m35448g() {
        MediaFormat mediaFormat;
        synchronized (this.f42146a) {
            try {
                mediaFormat = this.f42153h;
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
    public void m35449h(MediaCodec mediaCodec) {
        Assertions.m32646g(this.f42148c == null);
        this.f42147b.start();
        Handler handler = new Handler(this.f42147b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f42148c = handler;
    }

    /* JADX INFO: renamed from: o */
    public void m35450o() {
        synchronized (this.f42146a) {
            this.f42157l = true;
            this.f42147b.quit();
            m35438f();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f42146a) {
            this.f42155j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i3) {
        synchronized (this.f42146a) {
            this.f42149d.m2202a(i3);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i3, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f42146a) {
            try {
                MediaFormat mediaFormat = this.f42154i;
                if (mediaFormat != null) {
                    m35437b(mediaFormat);
                    this.f42154i = null;
                }
                this.f42150e.m2202a(i3);
                this.f42151f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f42146a) {
            m35437b(mediaFormat);
            this.f42154i = null;
        }
    }
}
