package androidx.content.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
abstract class AllocatedBuffer {
    AllocatedBuffer() {
    }

    /* JADX INFO: renamed from: i */
    public static AllocatedBuffer m29133i(final ByteBuffer byteBuffer) {
        Internal.m29748b(byteBuffer, "buffer");
        return new AllocatedBuffer() { // from class: androidx.datastore.preferences.protobuf.AllocatedBuffer.1
            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: a */
            public byte[] mo29137a() {
                return byteBuffer.array();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: b */
            public int mo29138b() {
                return byteBuffer.arrayOffset();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: c */
            public boolean mo29139c() {
                return byteBuffer.hasArray();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: d */
            public boolean mo29140d() {
                return true;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: e */
            public int mo29141e() {
                return byteBuffer.limit();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: f */
            public ByteBuffer mo29142f() {
                return byteBuffer;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: g */
            public int mo29143g() {
                return byteBuffer.position();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: h */
            public AllocatedBuffer mo29144h(int i3) {
                byteBuffer.position(i3);
                return this;
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public static AllocatedBuffer m29134j(byte[] bArr) {
        return m29136l(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: k */
    public static AllocatedBuffer m29135k(byte[] bArr, int i3, int i4) {
        if (i3 < 0 || i4 < 0 || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        return m29136l(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: l */
    private static AllocatedBuffer m29136l(final byte[] bArr, final int i3, final int i4) {
        return new AllocatedBuffer() { // from class: androidx.datastore.preferences.protobuf.AllocatedBuffer.2

            /* JADX INFO: renamed from: a */
            private int f36574a;

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: a */
            public byte[] mo29137a() {
                return bArr;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: b */
            public int mo29138b() {
                return i3;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: c */
            public boolean mo29139c() {
                return true;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: d */
            public boolean mo29140d() {
                return false;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: e */
            public int mo29141e() {
                return i4;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: f */
            public ByteBuffer mo29142f() {
                throw new UnsupportedOperationException();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: g */
            public int mo29143g() {
                return this.f36574a;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: h */
            public AllocatedBuffer mo29144h(int i5) {
                if (i5 >= 0 && i5 <= i4) {
                    this.f36574a = i5;
                    return this;
                }
                throw new IllegalArgumentException("Invalid position: " + i5);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo29137a();

    /* JADX INFO: renamed from: b */
    public abstract int mo29138b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo29139c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo29140d();

    /* JADX INFO: renamed from: e */
    public abstract int mo29141e();

    /* JADX INFO: renamed from: f */
    public abstract ByteBuffer mo29142f();

    /* JADX INFO: renamed from: g */
    public abstract int mo29143g();

    /* JADX INFO: renamed from: h */
    public abstract AllocatedBuffer mo29144h(int i3);
}
