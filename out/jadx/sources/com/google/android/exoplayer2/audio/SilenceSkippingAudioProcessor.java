package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class SilenceSkippingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private final long f74880i;

    /* JADX INFO: renamed from: j */
    private final long f74881j;

    /* JADX INFO: renamed from: k */
    private final short f74882k;

    /* JADX INFO: renamed from: l */
    private int f74883l;

    /* JADX INFO: renamed from: m */
    private boolean f74884m;

    /* JADX INFO: renamed from: n */
    private byte[] f74885n;

    /* JADX INFO: renamed from: o */
    private byte[] f74886o;

    /* JADX INFO: renamed from: p */
    private int f74887p;

    /* JADX INFO: renamed from: q */
    private int f74888q;

    /* JADX INFO: renamed from: r */
    private int f74889r;

    /* JADX INFO: renamed from: s */
    private boolean f74890s;

    /* JADX INFO: renamed from: t */
    private long f74891t;

    /* JADX INFO: renamed from: h */
    private int m68961h(long j3) {
        return (int) ((j3 * ((long) this.f74708b.f74647a)) / 1000000);
    }

    /* JADX INFO: renamed from: i */
    private int m68962i(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f74882k);
        int i3 = this.f74883l;
        return ((iLimit / i3) * i3) + i3;
    }

    /* JADX INFO: renamed from: j */
    private int m68963j(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f74882k) {
                int i3 = this.f74883l;
                return i3 * (iPosition / i3);
            }
        }
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: l */
    private void m68964l(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m68799g(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f74890s = true;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m68965m(byte[] bArr, int i3) {
        m68799g(i3).put(bArr, 0, i3).flip();
        if (i3 > 0) {
            this.f74890s = true;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m68966n(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM68963j = m68963j(byteBuffer);
        int iPosition = iM68963j - byteBuffer.position();
        byte[] bArr = this.f74885n;
        int length = bArr.length;
        int i3 = this.f74888q;
        int i4 = length - i3;
        if (iM68963j < iLimit && iPosition < i4) {
            m68965m(bArr, i3);
            this.f74888q = 0;
            this.f74887p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i4);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f74885n, this.f74888q, iMin);
        int i5 = this.f74888q + iMin;
        this.f74888q = i5;
        byte[] bArr2 = this.f74885n;
        if (i5 == bArr2.length) {
            if (this.f74890s) {
                m68965m(bArr2, this.f74889r);
                this.f74891t += (long) ((this.f74888q - (this.f74889r * 2)) / this.f74883l);
            } else {
                this.f74891t += (long) ((i5 - this.f74889r) / this.f74883l);
            }
            m68969r(byteBuffer, this.f74885n, this.f74888q);
            this.f74888q = 0;
            this.f74887p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: o */
    private void m68967o(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f74885n.length));
        int iM68962i = m68962i(byteBuffer);
        if (iM68962i == byteBuffer.position()) {
            this.f74887p = 1;
        } else {
            byteBuffer.limit(iM68962i);
            m68964l(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: p */
    private void m68968p(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM68963j = m68963j(byteBuffer);
        byteBuffer.limit(iM68963j);
        this.f74891t += (long) (byteBuffer.remaining() / this.f74883l);
        m68969r(byteBuffer, this.f74886o, this.f74889r);
        if (iM68963j < iLimit) {
            m68965m(this.f74886o, this.f74889r);
            this.f74887p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m68969r(ByteBuffer byteBuffer, byte[] bArr, int i3) {
        int iMin = Math.min(byteBuffer.remaining(), this.f74889r);
        int i4 = this.f74889r - iMin;
        System.arraycopy(bArr, i3 - i4, this.f74886o, 0, i4);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f74886o, i4, iMin);
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo68795c(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f74649c == 2) {
            return this.f74884m ? audioFormat : AudioProcessor.AudioFormat.f74646e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo68796d() {
        if (this.f74884m) {
            this.f74883l = this.f74708b.f74650d;
            int iM68961h = m68961h(this.f74880i) * this.f74883l;
            if (this.f74885n.length != iM68961h) {
                this.f74885n = new byte[iM68961h];
            }
            int iM68961h2 = m68961h(this.f74881j) * this.f74883l;
            this.f74889r = iM68961h2;
            if (this.f74886o.length != iM68961h2) {
                this.f74886o = new byte[iM68961h2];
            }
        }
        this.f74887p = 0;
        this.f74891t = 0L;
        this.f74888q = 0;
        this.f74890s = false;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: e */
    protected void mo68797e() {
        int i3 = this.f74888q;
        if (i3 > 0) {
            m68965m(this.f74885n, i3);
        }
        if (this.f74890s) {
            return;
        }
        this.f74891t += (long) (this.f74889r / this.f74883l);
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo68798f() {
        this.f74884m = false;
        this.f74889r = 0;
        byte[] bArr = Util.f80622f;
        this.f74885n = bArr;
        this.f74886o = bArr;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f74884m;
    }

    /* JADX INFO: renamed from: k */
    public long m68970k() {
        return this.f74891t;
    }

    /* JADX INFO: renamed from: q */
    public void m68971q(boolean z2) {
        this.f74884m = z2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m68794b()) {
            int i3 = this.f74887p;
            if (i3 == 0) {
                m68967o(byteBuffer);
            } else if (i3 == 1) {
                m68966n(byteBuffer);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                m68968p(byteBuffer);
            }
        }
    }
}
