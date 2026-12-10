package androidx.media3.decoder;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends DecoderOutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {

    /* JADX INFO: renamed from: a */
    private final Thread f40336a;

    /* JADX INFO: renamed from: e */
    private final DecoderInputBuffer[] f40340e;

    /* JADX INFO: renamed from: f */
    private final DecoderOutputBuffer[] f40341f;

    /* JADX INFO: renamed from: g */
    private int f40342g;

    /* JADX INFO: renamed from: h */
    private int f40343h;

    /* JADX INFO: renamed from: i */
    private DecoderInputBuffer f40344i;

    /* JADX INFO: renamed from: j */
    private DecoderException f40345j;

    /* JADX INFO: renamed from: k */
    private boolean f40346k;

    /* JADX INFO: renamed from: l */
    private boolean f40347l;

    /* JADX INFO: renamed from: m */
    private int f40348m;

    /* JADX INFO: renamed from: b */
    private final Object f40337b = new Object();

    /* JADX INFO: renamed from: n */
    private long f40349n = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f40338c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private final ArrayDeque f40339d = new ArrayDeque();

    protected SimpleDecoder(DecoderInputBuffer[] decoderInputBufferArr, DecoderOutputBuffer[] decoderOutputBufferArr) {
        this.f40340e = decoderInputBufferArr;
        this.f40342g = decoderInputBufferArr.length;
        for (int i3 = 0; i3 < this.f40342g; i3++) {
            this.f40340e[i3] = mo33383e();
        }
        this.f40341f = decoderOutputBufferArr;
        this.f40343h = decoderOutputBufferArr.length;
        for (int i4 = 0; i4 < this.f40343h; i4++) {
            this.f40341f[i4] = mo33384f();
        }
        Thread thread = new Thread("ExoPlayer:SimpleDecoder") { // from class: androidx.media3.decoder.SimpleDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.this.m33381r();
            }
        };
        this.f40336a = thread;
        thread.start();
    }

    /* JADX INFO: renamed from: d */
    private boolean m33375d() {
        return !this.f40338c.isEmpty() && this.f40343h > 0;
    }

    /* JADX INFO: renamed from: i */
    private boolean m33376i() {
        DecoderException decoderExceptionMo33385g;
        synchronized (this.f40337b) {
            while (!this.f40347l && !m33375d()) {
                try {
                    this.f40337b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f40347l) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.f40338c.removeFirst();
            DecoderOutputBuffer[] decoderOutputBufferArr = this.f40341f;
            int i3 = this.f40343h - 1;
            this.f40343h = i3;
            DecoderOutputBuffer decoderOutputBuffer = decoderOutputBufferArr[i3];
            boolean z2 = this.f40346k;
            this.f40346k = false;
            if (decoderInputBuffer.m33355h()) {
                decoderOutputBuffer.m33349a(4);
            } else {
                long j3 = decoderInputBuffer.f40327h;
                decoderOutputBuffer.f40333c = j3;
                if (!m33389l(j3) || decoderInputBuffer.m33354g()) {
                    decoderOutputBuffer.m33349a(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.m33356i()) {
                    decoderOutputBuffer.m33349a(134217728);
                }
                try {
                    decoderExceptionMo33385g = mo33386h(decoderInputBuffer, decoderOutputBuffer, z2);
                } catch (OutOfMemoryError e3) {
                    decoderExceptionMo33385g = mo33385g(e3);
                } catch (RuntimeException e4) {
                    decoderExceptionMo33385g = mo33385g(e4);
                }
                if (decoderExceptionMo33385g != null) {
                    synchronized (this.f40337b) {
                        this.f40345j = decoderExceptionMo33385g;
                    }
                    return false;
                }
            }
            synchronized (this.f40337b) {
                try {
                    if (this.f40346k) {
                        decoderOutputBuffer.mo33372m();
                    } else if ((!decoderOutputBuffer.m33355h() && !m33389l(decoderOutputBuffer.f40333c)) || decoderOutputBuffer.m33354g() || decoderOutputBuffer.f40335f) {
                        this.f40348m++;
                        decoderOutputBuffer.mo33372m();
                    } else {
                        decoderOutputBuffer.f40334d = this.f40348m;
                        this.f40348m = 0;
                        this.f40339d.addLast(decoderOutputBuffer);
                    }
                    m33379o(decoderInputBuffer);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m33377m() {
        if (m33375d()) {
            this.f40337b.notify();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m33378n() throws DecoderException {
        DecoderException decoderException = this.f40345j;
        if (decoderException != null) {
            throw decoderException;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m33379o(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.mo33350b();
        DecoderInputBuffer[] decoderInputBufferArr = this.f40340e;
        int i3 = this.f40342g;
        this.f40342g = i3 + 1;
        decoderInputBufferArr[i3] = decoderInputBuffer;
    }

    /* JADX INFO: renamed from: q */
    private void m33380q(DecoderOutputBuffer decoderOutputBuffer) {
        decoderOutputBuffer.mo33350b();
        DecoderOutputBuffer[] decoderOutputBufferArr = this.f40341f;
        int i3 = this.f40343h;
        this.f40343h = i3 + 1;
        decoderOutputBufferArr[i3] = decoderOutputBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m33381r() {
        do {
            try {
            } catch (InterruptedException e3) {
                throw new IllegalStateException(e3);
            }
        } while (m33376i());
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: a */
    public final void mo33365a(long j3) {
        synchronized (this.f40337b) {
            try {
                Assertions.m32646g(this.f40342g == this.f40340e.length || this.f40346k);
                this.f40349n = j3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        synchronized (this.f40337b) {
            m33378n();
            Assertions.m32640a(decoderInputBuffer == this.f40344i);
            this.f40338c.addLast(decoderInputBuffer);
            m33377m();
            this.f40344i = null;
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract DecoderInputBuffer mo33383e();

    /* JADX INFO: renamed from: f */
    protected abstract DecoderOutputBuffer mo33384f();

    @Override // androidx.media3.decoder.Decoder
    public final void flush() {
        synchronized (this.f40337b) {
            try {
                this.f40346k = true;
                this.f40348m = 0;
                DecoderInputBuffer decoderInputBuffer = this.f40344i;
                if (decoderInputBuffer != null) {
                    m33379o(decoderInputBuffer);
                    this.f40344i = null;
                }
                while (!this.f40338c.isEmpty()) {
                    m33379o((DecoderInputBuffer) this.f40338c.removeFirst());
                }
                while (!this.f40339d.isEmpty()) {
                    ((DecoderOutputBuffer) this.f40339d.removeFirst()).mo33372m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    protected abstract DecoderException mo33385g(Throwable th);

    /* JADX INFO: renamed from: h */
    protected abstract DecoderException mo33386h(DecoderInputBuffer decoderInputBuffer, DecoderOutputBuffer decoderOutputBuffer, boolean z2);

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final DecoderInputBuffer dequeueInputBuffer() {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.f40337b) {
            m33378n();
            Assertions.m32646g(this.f40344i == null);
            int i3 = this.f40342g;
            if (i3 == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.f40340e;
                int i4 = i3 - 1;
                this.f40342g = i4;
                decoderInputBuffer = decoderInputBufferArr[i4];
            }
            this.f40344i = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final DecoderOutputBuffer dequeueOutputBuffer() {
        synchronized (this.f40337b) {
            try {
                m33378n();
                if (this.f40339d.isEmpty()) {
                    return null;
                }
                return (DecoderOutputBuffer) this.f40339d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    protected final boolean m33389l(long j3) {
        boolean z2;
        synchronized (this.f40337b) {
            long j4 = this.f40349n;
            z2 = j4 == C16907C.TIME_UNSET || j3 >= j4;
        }
        return z2;
    }

    /* JADX INFO: renamed from: p */
    protected void m33390p(DecoderOutputBuffer decoderOutputBuffer) {
        synchronized (this.f40337b) {
            m33380q(decoderOutputBuffer);
            m33377m();
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public void release() {
        synchronized (this.f40337b) {
            this.f40347l = true;
            this.f40337b.notify();
        }
        try {
            this.f40336a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: s */
    protected final void m33391s(int i3) {
        Assertions.m32646g(this.f40342g == this.f40340e.length);
        for (DecoderInputBuffer decoderInputBuffer : this.f40340e) {
            decoderInputBuffer.m33368n(i3);
        }
    }
}
