package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public final class MetadataItem extends Table {

    public static final class Vector extends BaseVector {
    }

    /* JADX INFO: renamed from: g */
    public MetadataItem m30602g(int i3, ByteBuffer byteBuffer) {
        m30603h(i3, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m30603h(int i3, ByteBuffer byteBuffer) {
        m30620c(i3, byteBuffer);
    }

    /* JADX INFO: renamed from: i */
    public int m30604i(int i3) {
        int iM30619b = m30619b(16);
        if (iM30619b != 0) {
            return this.f37457b.getInt(m30621d(iM30619b) + (i3 * 4));
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public int m30605j() {
        int iM30619b = m30619b(16);
        if (iM30619b != 0) {
            return m30622e(iM30619b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public boolean m30606k() {
        int iM30619b = m30619b(6);
        return (iM30619b == 0 || this.f37457b.get(iM30619b + this.f37456a) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public short m30607l() {
        int iM30619b = m30619b(14);
        if (iM30619b != 0) {
            return this.f37457b.getShort(iM30619b + this.f37456a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: m */
    public int m30608m() {
        int iM30619b = m30619b(4);
        if (iM30619b != 0) {
            return this.f37457b.getInt(iM30619b + this.f37456a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public short m30609n() {
        int iM30619b = m30619b(8);
        if (iM30619b != 0) {
            return this.f37457b.getShort(iM30619b + this.f37456a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: o */
    public short m30610o() {
        int iM30619b = m30619b(12);
        if (iM30619b != 0) {
            return this.f37457b.getShort(iM30619b + this.f37456a);
        }
        return (short) 0;
    }
}
