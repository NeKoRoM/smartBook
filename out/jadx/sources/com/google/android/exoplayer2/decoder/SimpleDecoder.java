package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends DecoderOutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {

    /* JADX INFO: renamed from: a */
    private final Thread f75047a;

    /* JADX INFO: renamed from: b */
    private final Object f75048b = new Object();

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f75049c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private final ArrayDeque f75050d = new ArrayDeque();

    /* JADX INFO: renamed from: e */
    private final DecoderInputBuffer[] f75051e;

    /* JADX INFO: renamed from: f */
    private final DecoderOutputBuffer[] f75052f;

    /* JADX INFO: renamed from: g */
    private int f75053g;

    /* JADX INFO: renamed from: h */
    private int f75054h;

    /* JADX INFO: renamed from: i */
    private DecoderInputBuffer f75055i;

    /* JADX INFO: renamed from: j */
    private DecoderException f75056j;

    /* JADX INFO: renamed from: k */
    private boolean f75057k;

    /* JADX INFO: renamed from: l */
    private boolean f75058l;

    /* JADX INFO: renamed from: m */
    private int f75059m;

    protected SimpleDecoder(DecoderInputBuffer[] decoderInputBufferArr, DecoderOutputBuffer[] decoderOutputBufferArr) {
        this.f75051e = decoderInputBufferArr;
        this.f75053g = decoderInputBufferArr.length;
        for (int i3 = 0; i3 < this.f75053g; i3++) {
            this.f75051e[i3] = mo69076c();
        }
        this.f75052f = decoderOutputBufferArr;
        this.f75054h = decoderOutputBufferArr.length;
        for (int i4 = 0; i4 < this.f75054h; i4++) {
            this.f75052f[i4] = mo69077d();
        }
        Thread thread = new Thread("ExoPlayer:SimpleDecoder") { // from class: com.google.android.exoplayer2.decoder.SimpleDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.this.m69075p();
            }
        };
        this.f75047a = thread;
        thread.start();
    }

    /* JADX INFO: renamed from: b */
    private boolean m69069b() {
        return !this.f75049c.isEmpty() && this.f75054h > 0;
    }

    /* JADX INFO: renamed from: g */
    private boolean m69070g() {
        DecoderException decoderExceptionMo69078e;
        synchronized (this.f75048b) {
            while (!this.f75058l && !m69069b()) {
                try {
                    this.f75048b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f75058l) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.f75049c.removeFirst();
            DecoderOutputBuffer[] decoderOutputBufferArr = this.f75052f;
            int i3 = this.f75054h - 1;
            this.f75054h = i3;
            DecoderOutputBuffer decoderOutputBuffer = decoderOutputBufferArr[i3];
            boolean z2 = this.f75057k;
            this.f75057k = false;
            if (decoderInputBuffer.m69048h()) {
                decoderOutputBuffer.m69042a(4);
            } else {
                if (decoderInputBuffer.m69047g()) {
                    decoderOutputBuffer.m69042a(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.m69049i()) {
                    decoderOutputBuffer.m69042a(134217728);
                }
                try {
                    decoderExceptionMo69078e = mo69079f(decoderInputBuffer, decoderOutputBuffer, z2);
                } catch (OutOfMemoryError e3) {
                    decoderExceptionMo69078e = mo69078e(e3);
                } catch (RuntimeException e4) {
                    decoderExceptionMo69078e = mo69078e(e4);
                }
                if (decoderExceptionMo69078e != null) {
                    synchronized (this.f75048b) {
                        this.f75056j = decoderExceptionMo69078e;
                    }
                    return false;
                }
            }
            synchronized (this.f75048b) {
                try {
                    if (this.f75057k) {
                        decoderOutputBuffer.mo69066m();
                    } else if (decoderOutputBuffer.m69047g()) {
                        this.f75059m++;
                        decoderOutputBuffer.mo69066m();
                    } else {
                        decoderOutputBuffer.f75041d = this.f75059m;
                        this.f75059m = 0;
                        this.f75050d.addLast(decoderOutputBuffer);
                    }
                    m69073m(decoderInputBuffer);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m69071j() {
        if (m69069b()) {
            this.f75048b.notify();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m69072k() throws DecoderException {
        DecoderException decoderException = this.f75056j;
        if (decoderException != null) {
            throw decoderException;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m69073m(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.mo69043b();
        DecoderInputBuffer[] decoderInputBufferArr = this.f75051e;
        int i3 = this.f75053g;
        this.f75053g = i3 + 1;
        decoderInputBufferArr[i3] = decoderInputBuffer;
    }

    /* JADX INFO: renamed from: o */
    private void m69074o(DecoderOutputBuffer decoderOutputBuffer) {
        decoderOutputBuffer.mo69043b();
        DecoderOutputBuffer[] decoderOutputBufferArr = this.f75052f;
        int i3 = this.f75054h;
        this.f75054h = i3 + 1;
        decoderOutputBufferArr[i3] = decoderOutputBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m69075p() {
        do {
            try {
            } catch (InterruptedException e3) {
                throw new IllegalStateException(e3);
            }
        } while (m69070g());
    }

    /* JADX INFO: renamed from: c */
    protected abstract DecoderInputBuffer mo69076c();

    /* JADX INFO: renamed from: d */
    protected abstract DecoderOutputBuffer mo69077d();

    /* JADX INFO: renamed from: e */
    protected abstract DecoderException mo69078e(Throwable th);

    /* JADX INFO: renamed from: f */
    protected abstract DecoderException mo69079f(DecoderInputBuffer decoderInputBuffer, DecoderOutputBuffer decoderOutputBuffer, boolean z2);

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public final void flush() {
        synchronized (this.f75048b) {
            try {
                this.f75057k = true;
                this.f75059m = 0;
                DecoderInputBuffer decoderInputBuffer = this.f75055i;
                if (decoderInputBuffer != null) {
                    m69073m(decoderInputBuffer);
                    this.f75055i = null;
                }
                while (!this.f75049c.isEmpty()) {
                    m69073m((DecoderInputBuffer) this.f75049c.removeFirst());
                }
                while (!this.f75050d.isEmpty()) {
                    ((DecoderOutputBuffer) this.f75050d.removeFirst()).mo69066m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final DecoderInputBuffer dequeueInputBuffer() {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.f75048b) {
            m69072k();
            Assertions.m73588g(this.f75055i == null);
            int i3 = this.f75053g;
            if (i3 == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.f75051e;
                int i4 = i3 - 1;
                this.f75053g = i4;
                decoderInputBuffer = decoderInputBufferArr[i4];
            }
            this.f75055i = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final DecoderOutputBuffer dequeueOutputBuffer() {
        synchronized (this.f75048b) {
            try {
                m69072k();
                if (this.f75050d.isEmpty()) {
                    return null;
                }
                return (DecoderOutputBuffer) this.f75050d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        synchronized (this.f75048b) {
            m69072k();
            Assertions.m73582a(decoderInputBuffer == this.f75055i);
            this.f75049c.addLast(decoderInputBuffer);
            m69071j();
            this.f75055i = null;
        }
    }

    /* JADX INFO: renamed from: n */
    protected void m69083n(DecoderOutputBuffer decoderOutputBuffer) {
        synchronized (this.f75048b) {
            m69074o(decoderOutputBuffer);
            m69071j();
        }
    }

    /* JADX INFO: renamed from: q */
    protected final void m69084q(int i3) {
        Assertions.m73588g(this.f75053g == this.f75051e.length);
        for (DecoderInputBuffer decoderInputBuffer : this.f75051e) {
            decoderInputBuffer.m69062n(i3);
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void release() {
        synchronized (this.f75048b) {
            this.f75058l = true;
            this.f75048b.notify();
        }
        try {
            this.f75047a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
