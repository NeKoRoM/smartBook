package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataList extends Table {

    public static final class Vector extends BaseVector {
    }

    /* JADX INFO: renamed from: i */
    public static MetadataList m30611i(ByteBuffer byteBuffer) {
        return m30612j(byteBuffer, new MetadataList());
    }

    /* JADX INFO: renamed from: j */
    public static MetadataList m30612j(ByteBuffer byteBuffer, MetadataList metadataList) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return metadataList.m30613g(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* JADX INFO: renamed from: g */
    public MetadataList m30613g(int i3, ByteBuffer byteBuffer) {
        m30614h(i3, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m30614h(int i3, ByteBuffer byteBuffer) {
        m30620c(i3, byteBuffer);
    }

    /* JADX INFO: renamed from: k */
    public MetadataItem m30615k(MetadataItem metadataItem, int i3) {
        int iM30619b = m30619b(6);
        if (iM30619b != 0) {
            return metadataItem.m30602g(m30618a(m30621d(iM30619b) + (i3 * 4)), this.f37457b);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m30616l() {
        int iM30619b = m30619b(6);
        if (iM30619b != 0) {
            return m30622e(iM30619b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public int m30617m() {
        int iM30619b = m30619b(4);
        if (iM30619b != 0) {
            return this.f37457b.getInt(iM30619b + this.f37456a);
        }
        return 0;
    }
}
