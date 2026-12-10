package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class IterableByteBufferInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private Iterator f93859b;

    /* JADX INFO: renamed from: c */
    private ByteBuffer f93860c;

    /* JADX INFO: renamed from: d */
    private int f93861d = 0;

    /* JADX INFO: renamed from: f */
    private int f93862f;

    /* JADX INFO: renamed from: g */
    private int f93863g;

    /* JADX INFO: renamed from: h */
    private boolean f93864h;

    /* JADX INFO: renamed from: i */
    private byte[] f93865i;

    /* JADX INFO: renamed from: j */
    private int f93866j;

    /* JADX INFO: renamed from: k */
    private long f93867k;

    IterableByteBufferInputStream(Iterable iterable) {
        this.f93859b = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f93861d++;
        }
        this.f93862f = -1;
        if (m88418a()) {
            return;
        }
        this.f93860c = Internal.EMPTY_BYTE_BUFFER;
        this.f93862f = 0;
        this.f93863g = 0;
        this.f93867k = 0L;
    }

    /* JADX INFO: renamed from: a */
    private boolean m88418a() {
        this.f93862f++;
        if (!this.f93859b.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f93859b.next();
        this.f93860c = byteBuffer;
        this.f93863g = byteBuffer.position();
        if (this.f93860c.hasArray()) {
            this.f93864h = true;
            this.f93865i = this.f93860c.array();
            this.f93866j = this.f93860c.arrayOffset();
        } else {
            this.f93864h = false;
            this.f93867k = UnsafeUtil.m88756k(this.f93860c);
            this.f93865i = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m88419b(int i3) {
        int i4 = this.f93863g + i3;
        this.f93863g = i4;
        if (i4 == this.f93860c.limit()) {
            m88418a();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f93862f == this.f93861d) {
            return -1;
        }
        if (this.f93864h) {
            int i3 = this.f93865i[this.f93863g + this.f93866j] & 255;
            m88419b(1);
            return i3;
        }
        int iM88769x = UnsafeUtil.m88769x(((long) this.f93863g) + this.f93867k) & 255;
        m88419b(1);
        return iM88769x;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        if (this.f93862f == this.f93861d) {
            return -1;
        }
        int iLimit = this.f93860c.limit();
        int i5 = this.f93863g;
        int i6 = iLimit - i5;
        if (i4 > i6) {
            i4 = i6;
        }
        if (this.f93864h) {
            System.arraycopy(this.f93865i, i5 + this.f93866j, bArr, i3, i4);
            m88419b(i4);
        } else {
            int iPosition = this.f93860c.position();
            Java8Compatibility.m88423d(this.f93860c, this.f93863g);
            this.f93860c.get(bArr, i3, i4);
            Java8Compatibility.m88423d(this.f93860c, iPosition);
            m88419b(i4);
        }
        return i4;
    }
}
