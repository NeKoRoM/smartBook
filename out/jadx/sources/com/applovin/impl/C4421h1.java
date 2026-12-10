package com.applovin.impl;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.media3.decoder.AbstractC2570c;
import androidx.media3.exoplayer.mediacodec.AbstractC2861f;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.applovin.impl.h1 */
/* JADX INFO: loaded from: classes11.dex */
class C4421h1 {

    /* JADX INFO: renamed from: h */
    private static final ArrayDeque f54819h = new ArrayDeque();

    /* JADX INFO: renamed from: i */
    private static final Object f54820i = new Object();

    /* JADX INFO: renamed from: a */
    private final MediaCodec f54821a;

    /* JADX INFO: renamed from: b */
    private final HandlerThread f54822b;

    /* JADX INFO: renamed from: c */
    private Handler f54823c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f54824d;

    /* JADX INFO: renamed from: e */
    private final C4237c4 f54825e;

    /* JADX INFO: renamed from: f */
    private final boolean f54826f;

    /* JADX INFO: renamed from: g */
    private boolean f54827g;

    /* JADX INFO: renamed from: com.applovin.impl.h1$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C4421h1.this.m48385a(message);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.h1$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        public int f54829a;

        /* JADX INFO: renamed from: b */
        public int f54830b;

        /* JADX INFO: renamed from: c */
        public int f54831c;

        /* JADX INFO: renamed from: d */
        public final MediaCodec.CryptoInfo f54832d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e */
        public long f54833e;

        /* JADX INFO: renamed from: f */
        public int f54834f;

        b() {
        }

        /* JADX INFO: renamed from: a */
        public void m48402a(int i3, int i4, int i5, long j3, int i6) {
            this.f54829a = i3;
            this.f54830b = i4;
            this.f54831c = i5;
            this.f54833e = j3;
            this.f54834f = i6;
        }
    }

    public C4421h1(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z2) {
        this(mediaCodec, handlerThread, z2, new C4237c4());
    }

    C4421h1(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z2, C4237c4 c4237c4) {
        this.f54821a = mediaCodec;
        this.f54822b = handlerThread;
        this.f54825e = c4237c4;
        this.f54824d = new AtomicReference();
        this.f54826f = z2 || m48394f();
    }

    /* JADX INFO: renamed from: a */
    private void m48382a() {
        this.f54825e.m46762c();
        ((Handler) AbstractC5288xp.m53932a(this.f54823c)).obtainMessage(2).sendToTarget();
        this.f54825e.m46760a();
    }

    /* JADX INFO: renamed from: a */
    private void m48383a(int i3, int i4, int i5, long j3, int i6) {
        try {
            this.f54821a.queueInputBuffer(i3, i4, i5, j3, i6);
        } catch (RuntimeException e3) {
            m48396a(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48384a(int i3, int i4, MediaCodec.CryptoInfo cryptoInfo, long j3, int i5) {
        try {
            if (!this.f54826f) {
                this.f54821a.queueSecureInputBuffer(i3, i4, cryptoInfo, j3, i5);
                return;
            }
            synchronized (f54820i) {
                this.f54821a.queueSecureInputBuffer(i3, i4, cryptoInfo, j3, i5);
            }
        } catch (RuntimeException e3) {
            m48396a(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48385a(Message message) {
        b bVar;
        int i3 = message.what;
        if (i3 == 0) {
            bVar = (b) message.obj;
            m48383a(bVar.f54829a, bVar.f54830b, bVar.f54831c, bVar.f54833e, bVar.f54834f);
        } else if (i3 != 1) {
            if (i3 != 2) {
                m48396a(new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f54825e.m46764e();
            }
            bVar = null;
        } else {
            bVar = (b) message.obj;
            m48384a(bVar.f54829a, bVar.f54830b, bVar.f54832d, bVar.f54833e, bVar.f54834f);
        }
        if (bVar != null) {
            m48386a(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48386a(b bVar) {
        ArrayDeque arrayDeque = f54819h;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48388a(C5341z4 c5341z4, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c5341z4.f60824f;
        cryptoInfo.numBytesOfClearData = m48390a(c5341z4.f60822d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m48390a(c5341z4.f60823e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) AbstractC4198b1.m46363a(m48389a(c5341z4.f60820b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) AbstractC4198b1.m46363a(m48389a(c5341z4.f60819a, cryptoInfo.iv));
        cryptoInfo.mode = c5341z4.f60821c;
        if (AbstractC5288xp.f60487a >= 24) {
            AbstractC2861f.m35622a();
            cryptoInfo.setPattern(AbstractC2570c.m33394a(c5341z4.f60825g, c5341z4.f60826h));
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m48389a(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    private static int[] m48390a(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: renamed from: c */
    private void m48391c() {
        ((Handler) AbstractC5288xp.m53932a(this.f54823c)).removeCallbacksAndMessages(null);
        m48382a();
        m48393e();
    }

    /* JADX INFO: renamed from: d */
    private static b m48392d() {
        ArrayDeque arrayDeque = f54819h;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return (b) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m48393e() {
        RuntimeException runtimeException = (RuntimeException) this.f54824d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m48394f() {
        String lowerCase = Ascii.toLowerCase(AbstractC5288xp.f60489c);
        return lowerCase.contains("samsung") || lowerCase.contains("motorola");
    }

    /* JADX INFO: renamed from: a */
    public void m48395a(int i3, int i4, C5341z4 c5341z4, long j3, int i5) {
        m48393e();
        b bVarM48392d = m48392d();
        bVarM48392d.m48402a(i3, i4, 0, j3, i5);
        m48388a(c5341z4, bVarM48392d.f54832d);
        ((Handler) AbstractC5288xp.m53932a(this.f54823c)).obtainMessage(1, bVarM48392d).sendToTarget();
    }

    /* JADX INFO: renamed from: a */
    void m48396a(RuntimeException runtimeException) {
        this.f54824d.set(runtimeException);
    }

    /* JADX INFO: renamed from: b */
    public void m48397b() {
        if (this.f54827g) {
            try {
                m48391c();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m48398b(int i3, int i4, int i5, long j3, int i6) {
        m48393e();
        b bVarM48392d = m48392d();
        bVarM48392d.m48402a(i3, i4, i5, j3, i6);
        ((Handler) AbstractC5288xp.m53932a(this.f54823c)).obtainMessage(0, bVarM48392d).sendToTarget();
    }

    /* JADX INFO: renamed from: g */
    public void m48399g() {
        if (this.f54827g) {
            m48397b();
            this.f54822b.quit();
        }
        this.f54827g = false;
    }

    /* JADX INFO: renamed from: h */
    public void m48400h() {
        if (this.f54827g) {
            return;
        }
        this.f54822b.start();
        this.f54823c = new a(this.f54822b.getLooper());
        this.f54827g = true;
    }

    /* JADX INFO: renamed from: i */
    public void m48401i() {
        m48382a();
    }
}
