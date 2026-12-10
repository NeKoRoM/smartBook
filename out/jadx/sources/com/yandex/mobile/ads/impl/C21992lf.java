package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.compose.animation.core.AbstractC0565k;
import androidx.media3.decoder.AbstractC2570c;
import androidx.media3.exoplayer.mediacodec.AbstractC2861f;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class C21992lf {

    /* JADX INFO: renamed from: g */
    @GuardedBy
    private static final ArrayDeque<b> f155076g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h */
    private static final Object f155077h = new Object();

    /* JADX INFO: renamed from: a */
    private final MediaCodec f155078a;

    /* JADX INFO: renamed from: b */
    private final HandlerThread f155079b;

    /* JADX INFO: renamed from: c */
    private Handler f155080c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference<RuntimeException> f155081d;

    /* JADX INFO: renamed from: e */
    private final C22850yo f155082e;

    /* JADX INFO: renamed from: f */
    private boolean f155083f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf$a */
    /* JADX INFO: loaded from: classes5.dex */
    final class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C21992lf.this.m138559a(message);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lf$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        public int f155085a;

        /* JADX INFO: renamed from: b */
        public int f155086b;

        /* JADX INFO: renamed from: c */
        public int f155087c;

        /* JADX INFO: renamed from: d */
        public final MediaCodec.CryptoInfo f155088d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e */
        public long f155089e;

        /* JADX INFO: renamed from: f */
        public int f155090f;

        b() {
        }
    }

    public C21992lf(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C22850yo());
    }

    @VisibleForTesting
    C21992lf(MediaCodec mediaCodec, HandlerThread handlerThread, C22850yo c22850yo) {
        this.f155078a = mediaCodec;
        this.f155079b = handlerThread;
        this.f155082e = c22850yo;
        this.f155081d = new AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public void m138559a(Message message) {
        b bVar;
        int i3 = message.what;
        b bVar2 = null;
        if (i3 != 0) {
            if (i3 == 1) {
                bVar = (b) message.obj;
                int i4 = bVar.f155085a;
                int i5 = bVar.f155086b;
                MediaCodec.CryptoInfo cryptoInfo = bVar.f155088d;
                long j3 = bVar.f155089e;
                int i6 = bVar.f155090f;
                try {
                    synchronized (f155077h) {
                        this.f155078a.queueSecureInputBuffer(i4, i5, cryptoInfo, j3, i6);
                    }
                } catch (RuntimeException e3) {
                    AbstractC0565k.m3758a(this.f155081d, null, e3);
                }
            } else if (i3 != 2) {
                AbstractC0565k.m3758a(this.f155081d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f155082e.m143287e();
            }
            if (bVar2 != null) {
                m138560a(bVar2);
            }
        }
        bVar = (b) message.obj;
        try {
            this.f155078a.queueInputBuffer(bVar.f155085a, bVar.f155086b, bVar.f155087c, bVar.f155089e, bVar.f155090f);
        } catch (RuntimeException e4) {
            AbstractC0565k.m3758a(this.f155081d, null, e4);
        }
        bVar2 = bVar;
        if (bVar2 != null) {
            m138560a(bVar2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m138560a(b bVar) {
        ArrayDeque<b> arrayDeque = f155076g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    private static b m138562b() {
        ArrayDeque<b> arrayDeque = f155076g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138563a() {
        if (this.f155083f) {
            try {
                Handler handler = this.f155080c;
                handler.getClass();
                handler.removeCallbacksAndMessages(null);
                this.f155082e.m143285c();
                Handler handler2 = this.f155080c;
                handler2.getClass();
                handler2.obtainMessage(2).sendToTarget();
                this.f155082e.m143282a();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138564a(int i3, int i4, long j3, int i5) {
        RuntimeException andSet = this.f155081d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
        b bVarM138562b = m138562b();
        bVarM138562b.f155085a = i3;
        bVarM138562b.f155086b = 0;
        bVarM138562b.f155087c = i4;
        bVarM138562b.f155089e = j3;
        bVarM138562b.f155090f = i5;
        Handler handler = this.f155080c;
        int i6 = u12.f159069a;
        handler.obtainMessage(0, bVarM138562b).sendToTarget();
    }

    /* JADX INFO: renamed from: a */
    public final void m138565a(int i3, C22405rs c22405rs, long j3) {
        RuntimeException andSet = this.f155081d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
        b bVarM138562b = m138562b();
        bVarM138562b.f155085a = i3;
        bVarM138562b.f155086b = 0;
        bVarM138562b.f155087c = 0;
        bVarM138562b.f155089e = j3;
        bVarM138562b.f155090f = 0;
        MediaCodec.CryptoInfo cryptoInfo = bVarM138562b.f155088d;
        cryptoInfo.numSubSamples = c22405rs.f157970f;
        int[] iArr = c22405rs.f157968d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = c22405rs.f157969e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = c22405rs.f157966b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = c22405rs.f157965a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = c22405rs.f157967c;
        if (u12.f159069a >= 24) {
            AbstractC2861f.m35622a();
            cryptoInfo.setPattern(AbstractC2570c.m33394a(c22405rs.f157971g, c22405rs.f157972h));
        }
        this.f155080c.obtainMessage(1, bVarM138562b).sendToTarget();
    }

    /* JADX INFO: renamed from: c */
    public final void m138566c() {
        if (this.f155083f) {
            m138563a();
            this.f155079b.quit();
        }
        this.f155083f = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m138567d() {
        if (this.f155083f) {
            return;
        }
        this.f155079b.start();
        this.f155080c = new a(this.f155079b.getLooper());
        this.f155083f = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m138568e() throws InterruptedException {
        this.f155082e.m143285c();
        Handler handler = this.f155080c;
        handler.getClass();
        handler.obtainMessage(2).sendToTarget();
        this.f155082e.m143282a();
    }
}
