package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.RequiresApi;
import androidx.compose.animation.core.AbstractC0565k;
import androidx.media3.decoder.AbstractC2570c;
import androidx.media3.exoplayer.mediacodec.AbstractC2861f;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
@Deprecated
class AsynchronousMediaCodecBufferEnqueuer {

    /* JADX INFO: renamed from: g */
    private static final ArrayDeque f76385g = new ArrayDeque();

    /* JADX INFO: renamed from: h */
    private static final Object f76386h = new Object();

    /* JADX INFO: renamed from: a */
    private final MediaCodec f76387a;

    /* JADX INFO: renamed from: b */
    private final HandlerThread f76388b;

    /* JADX INFO: renamed from: c */
    private Handler f76389c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f76390d;

    /* JADX INFO: renamed from: e */
    private final ConditionVariable f76391e;

    /* JADX INFO: renamed from: f */
    private boolean f76392f;

    /* JADX INFO: loaded from: classes2.dex */
    private static class MessageParams {

        /* JADX INFO: renamed from: a */
        public int f76394a;

        /* JADX INFO: renamed from: b */
        public int f76395b;

        /* JADX INFO: renamed from: c */
        public int f76396c;

        /* JADX INFO: renamed from: d */
        public final MediaCodec.CryptoInfo f76397d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e */
        public long f76398e;

        /* JADX INFO: renamed from: f */
        public int f76399f;

        MessageParams() {
        }

        /* JADX INFO: renamed from: a */
        public void m70077a(int i3, int i4, int i5, long j3, int i6) {
            this.f76394a = i3;
            this.f76395b = i4;
            this.f76396c = i5;
            this.f76398e = j3;
            this.f76399f = i6;
        }
    }

    public AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new ConditionVariable());
    }

    AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread, ConditionVariable conditionVariable) {
        this.f76387a = mediaCodec;
        this.f76388b = handlerThread;
        this.f76391e = conditionVariable;
        this.f76390d = new AtomicReference();
    }

    /* JADX INFO: renamed from: b */
    private void m70060b() {
        this.f76391e.m73629d();
        ((Handler) Assertions.m73586e(this.f76389c)).obtainMessage(2).sendToTarget();
        this.f76391e.m73626a();
    }

    /* JADX INFO: renamed from: c */
    private static void m70061c(CryptoInfo cryptoInfo, MediaCodec.CryptoInfo cryptoInfo2) {
        cryptoInfo2.numSubSamples = cryptoInfo.f75011f;
        cryptoInfo2.numBytesOfClearData = m70063e(cryptoInfo.f75009d, cryptoInfo2.numBytesOfClearData);
        cryptoInfo2.numBytesOfEncryptedData = m70063e(cryptoInfo.f75010e, cryptoInfo2.numBytesOfEncryptedData);
        cryptoInfo2.key = (byte[]) Assertions.m73586e(m70062d(cryptoInfo.f75007b, cryptoInfo2.key));
        cryptoInfo2.iv = (byte[]) Assertions.m73586e(m70062d(cryptoInfo.f75006a, cryptoInfo2.iv));
        cryptoInfo2.mode = cryptoInfo.f75008c;
        if (Util.f80617a >= 24) {
            AbstractC2861f.m35622a();
            cryptoInfo2.setPattern(AbstractC2570c.m33394a(cryptoInfo.f75012g, cryptoInfo.f75013h));
        }
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m70062d(byte[] bArr, byte[] bArr2) {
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
    private static int[] m70063e(int[] iArr, int[] iArr2) {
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
    public void m70064f(Message message) {
        MessageParams messageParams;
        int i3 = message.what;
        if (i3 == 0) {
            messageParams = (MessageParams) message.obj;
            m70065g(messageParams.f76394a, messageParams.f76395b, messageParams.f76396c, messageParams.f76398e, messageParams.f76399f);
        } else if (i3 != 1) {
            messageParams = null;
            if (i3 != 2) {
                AbstractC0565k.m3758a(this.f76390d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f76391e.m73631f();
            }
        } else {
            messageParams = (MessageParams) message.obj;
            m70066h(messageParams.f76394a, messageParams.f76395b, messageParams.f76397d, messageParams.f76398e, messageParams.f76399f);
        }
        if (messageParams != null) {
            m70069o(messageParams);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m70065g(int i3, int i4, int i5, long j3, int i6) {
        try {
            this.f76387a.queueInputBuffer(i3, i4, i5, j3, i6);
        } catch (RuntimeException e3) {
            AbstractC0565k.m3758a(this.f76390d, null, e3);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m70066h(int i3, int i4, MediaCodec.CryptoInfo cryptoInfo, long j3, int i5) {
        try {
            synchronized (f76386h) {
                this.f76387a.queueSecureInputBuffer(i3, i4, cryptoInfo, j3, i5);
            }
        } catch (RuntimeException e3) {
            AbstractC0565k.m3758a(this.f76390d, null, e3);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m70067j() {
        ((Handler) Assertions.m73586e(this.f76389c)).removeCallbacksAndMessages(null);
        m70060b();
    }

    /* JADX INFO: renamed from: k */
    private static MessageParams m70068k() {
        ArrayDeque arrayDeque = f76385g;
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
    private static void m70069o(MessageParams messageParams) {
        ArrayDeque arrayDeque = f76385g;
        synchronized (arrayDeque) {
            arrayDeque.add(messageParams);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m70070i() {
        if (this.f76392f) {
            try {
                m70067j();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m70071l() {
        RuntimeException runtimeException = (RuntimeException) this.f76390d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m70072m(int i3, int i4, int i5, long j3, int i6) {
        m70071l();
        MessageParams messageParamsM70068k = m70068k();
        messageParamsM70068k.m70077a(i3, i4, i5, j3, i6);
        ((Handler) Util.m74036j(this.f76389c)).obtainMessage(0, messageParamsM70068k).sendToTarget();
    }

    /* JADX INFO: renamed from: n */
    public void m70073n(int i3, int i4, CryptoInfo cryptoInfo, long j3, int i5) {
        m70071l();
        MessageParams messageParamsM70068k = m70068k();
        messageParamsM70068k.m70077a(i3, i4, 0, j3, i5);
        m70061c(cryptoInfo, messageParamsM70068k.f76397d);
        ((Handler) Util.m74036j(this.f76389c)).obtainMessage(1, messageParamsM70068k).sendToTarget();
    }

    /* JADX INFO: renamed from: p */
    public void m70074p() {
        if (this.f76392f) {
            m70070i();
            this.f76388b.quit();
        }
        this.f76392f = false;
    }

    /* JADX INFO: renamed from: q */
    public void m70075q() {
        if (this.f76392f) {
            return;
        }
        this.f76388b.start();
        this.f76389c = new Handler(this.f76388b.getLooper()) { // from class: com.google.android.exoplayer2.mediacodec.AsynchronousMediaCodecBufferEnqueuer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                AsynchronousMediaCodecBufferEnqueuer.this.m70064f(message);
            }
        };
        this.f76392f = true;
    }

    /* JADX INFO: renamed from: r */
    public void m70076r() {
        m70060b();
    }
}
