package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.RequiresApi;
import androidx.compose.animation.core.AbstractC0565k;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.AbstractC2570c;
import androidx.media3.decoder.CryptoInfo;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
class AsynchronousMediaCodecBufferEnqueuer {

    /* JADX INFO: renamed from: g */
    private static final ArrayDeque f42131g = new ArrayDeque();

    /* JADX INFO: renamed from: h */
    private static final Object f42132h = new Object();

    /* JADX INFO: renamed from: a */
    private final MediaCodec f42133a;

    /* JADX INFO: renamed from: b */
    private final HandlerThread f42134b;

    /* JADX INFO: renamed from: c */
    private Handler f42135c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f42136d;

    /* JADX INFO: renamed from: e */
    private final ConditionVariable f42137e;

    /* JADX INFO: renamed from: f */
    private boolean f42138f;

    /* JADX INFO: loaded from: classes2.dex */
    private static class MessageParams {

        /* JADX INFO: renamed from: a */
        public int f42140a;

        /* JADX INFO: renamed from: b */
        public int f42141b;

        /* JADX INFO: renamed from: c */
        public int f42142c;

        /* JADX INFO: renamed from: d */
        public final MediaCodec.CryptoInfo f42143d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e */
        public long f42144e;

        /* JADX INFO: renamed from: f */
        public int f42145f;

        MessageParams() {
        }

        /* JADX INFO: renamed from: a */
        public void m35435a(int i3, int i4, int i5, long j3, int i6) {
            this.f42140a = i3;
            this.f42141b = i4;
            this.f42142c = i5;
            this.f42144e = j3;
            this.f42145f = i6;
        }
    }

    public AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new ConditionVariable());
    }

    AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread, ConditionVariable conditionVariable) {
        this.f42133a = mediaCodec;
        this.f42134b = handlerThread;
        this.f42137e = conditionVariable;
        this.f42136d = new AtomicReference();
    }

    /* JADX INFO: renamed from: b */
    private void m35418b() {
        this.f42137e.m32683d();
        ((Handler) Assertions.m32644e(this.f42135c)).obtainMessage(2).sendToTarget();
        this.f42137e.m32680a();
    }

    /* JADX INFO: renamed from: c */
    private static void m35419c(CryptoInfo cryptoInfo, MediaCodec.CryptoInfo cryptoInfo2) {
        cryptoInfo2.numSubSamples = cryptoInfo.f40316f;
        cryptoInfo2.numBytesOfClearData = m35421e(cryptoInfo.f40314d, cryptoInfo2.numBytesOfClearData);
        cryptoInfo2.numBytesOfEncryptedData = m35421e(cryptoInfo.f40315e, cryptoInfo2.numBytesOfEncryptedData);
        cryptoInfo2.key = (byte[]) Assertions.m32644e(m35420d(cryptoInfo.f40312b, cryptoInfo2.key));
        cryptoInfo2.iv = (byte[]) Assertions.m32644e(m35420d(cryptoInfo.f40311a, cryptoInfo2.iv));
        cryptoInfo2.mode = cryptoInfo.f40313c;
        if (Util.f39943a >= 24) {
            AbstractC2861f.m35622a();
            cryptoInfo2.setPattern(AbstractC2570c.m33394a(cryptoInfo.f40317g, cryptoInfo.f40318h));
        }
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m35420d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    private static int[] m35421e(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m35422f(Message message) {
        MessageParams messageParams;
        int i3 = message.what;
        if (i3 == 0) {
            messageParams = (MessageParams) message.obj;
            m35423g(messageParams.f42140a, messageParams.f42141b, messageParams.f42142c, messageParams.f42144e, messageParams.f42145f);
        } else if (i3 != 1) {
            messageParams = null;
            if (i3 != 2) {
                AbstractC0565k.m3758a(this.f42136d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f42137e.m32685f();
            }
        } else {
            messageParams = (MessageParams) message.obj;
            m35424h(messageParams.f42140a, messageParams.f42141b, messageParams.f42143d, messageParams.f42144e, messageParams.f42145f);
        }
        if (messageParams != null) {
            m35427o(messageParams);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m35423g(int i3, int i4, int i5, long j3, int i6) {
        try {
            this.f42133a.queueInputBuffer(i3, i4, i5, j3, i6);
        } catch (RuntimeException e3) {
            AbstractC0565k.m3758a(this.f42136d, null, e3);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m35424h(int i3, int i4, MediaCodec.CryptoInfo cryptoInfo, long j3, int i5) {
        try {
            synchronized (f42132h) {
                this.f42133a.queueSecureInputBuffer(i3, i4, cryptoInfo, j3, i5);
            }
        } catch (RuntimeException e3) {
            AbstractC0565k.m3758a(this.f42136d, null, e3);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m35425j() {
        ((Handler) Assertions.m32644e(this.f42135c)).removeCallbacksAndMessages(null);
        m35418b();
    }

    /* JADX INFO: renamed from: k */
    private static MessageParams m35426k() {
        ArrayDeque arrayDeque = f42131g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new MessageParams();
                }
                return (MessageParams) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private static void m35427o(MessageParams messageParams) {
        ArrayDeque arrayDeque = f42131g;
        synchronized (arrayDeque) {
            arrayDeque.add(messageParams);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m35428i() {
        if (this.f42138f) {
            try {
                m35425j();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m35429l() {
        RuntimeException runtimeException = (RuntimeException) this.f42136d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m35430m(int i3, int i4, int i5, long j3, int i6) {
        m35429l();
        MessageParams messageParamsM35426k = m35426k();
        messageParamsM35426k.m35435a(i3, i4, i5, j3, i6);
        ((Handler) Util.m32999i(this.f42135c)).obtainMessage(0, messageParamsM35426k).sendToTarget();
    }

    /* JADX INFO: renamed from: n */
    public void m35431n(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5) {
        m35429l();
        MessageParams messageParamsM35426k = m35426k();
        messageParamsM35426k.m35435a(i3, i4, 0, j3, i5);
        m35419c(cryptoInfo, messageParamsM35426k.f42143d);
        ((Handler) Util.m32999i(this.f42135c)).obtainMessage(1, messageParamsM35426k).sendToTarget();
    }

    /* JADX INFO: renamed from: p */
    public void m35432p() {
        if (this.f42138f) {
            m35428i();
            this.f42134b.quit();
        }
        this.f42138f = false;
    }

    /* JADX INFO: renamed from: q */
    public void m35433q() {
        if (this.f42138f) {
            return;
        }
        this.f42134b.start();
        this.f42135c = new Handler(this.f42134b.getLooper()) { // from class: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                AsynchronousMediaCodecBufferEnqueuer.this.m35422f(message);
            }
        };
        this.f42138f = true;
    }

    /* JADX INFO: renamed from: r */
    public void m35434r() {
        m35418b();
    }
}
