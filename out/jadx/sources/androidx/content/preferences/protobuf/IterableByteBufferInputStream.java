package androidx.content.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class IterableByteBufferInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private Iterator f36914b;

    /* JADX INFO: renamed from: c */
    private ByteBuffer f36915c;

    /* JADX INFO: renamed from: d */
    private int f36916d;

    /* JADX INFO: renamed from: f */
    private int f36917f;

    /* JADX INFO: renamed from: g */
    private int f36918g;

    /* JADX INFO: renamed from: h */
    private boolean f36919h;

    /* JADX INFO: renamed from: i */
    private byte[] f36920i;

    /* JADX INFO: renamed from: j */
    private int f36921j;

    /* JADX INFO: renamed from: k */
    private long f36922k;

    /* JADX INFO: renamed from: a */
    private boolean m29773a() {
        this.f36917f++;
        if (!this.f36914b.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f36914b.next();
        this.f36915c = byteBuffer;
        this.f36918g = byteBuffer.position();
        if (this.f36915c.hasArray()) {
            this.f36919h = true;
            this.f36920i = this.f36915c.array();
            this.f36921j = this.f36915c.arrayOffset();
        } else {
            this.f36919h = false;
            this.f36922k = UnsafeUtil.m30153i(this.f36915c);
            this.f36920i = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m29774b(int i3) {
        int i4 = this.f36918g + i3;
        this.f36918g = i4;
        if (i4 == this.f36915c.limit()) {
            m29773a();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f36917f == this.f36916d) {
            return -1;
        }
        if (this.f36919h) {
            int i3 = this.f36920i[this.f36918g + this.f36921j] & 255;
            m29774b(1);
            return i3;
        }
        int iM30166v = UnsafeUtil.m30166v(((long) this.f36918g) + this.f36922k) & 255;
        m29774b(1);
        return iM30166v;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        if (this.f36917f == this.f36916d) {
            return -1;
        }
        int iLimit = this.f36915c.limit();
        int i5 = this.f36918g;
        int i6 = iLimit - i5;
        if (i4 > i6) {
            i4 = i6;
        }
        if (this.f36919h) {
            System.arraycopy(this.f36920i, i5 + this.f36921j, bArr, i3, i4);
            m29774b(i4);
        } else {
            int iPosition = this.f36915c.position();
            this.f36915c.position(this.f36918g);
            this.f36915c.get(bArr, i3, i4);
            this.f36915c.position(iPosition);
            m29774b(i4);
        }
        return i4;
    }
}
