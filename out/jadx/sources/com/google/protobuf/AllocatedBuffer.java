package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
@CheckReturnValue
abstract class AllocatedBuffer {
    AllocatedBuffer() {
    }

    /* JADX INFO: renamed from: i */
    public static AllocatedBuffer m87981i(final ByteBuffer byteBuffer) {
        Internal.checkNotNull(byteBuffer, "buffer");
        return new AllocatedBuffer() { // from class: com.google.protobuf.AllocatedBuffer.1
            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: a */
            public byte[] mo87985a() {
                return byteBuffer.array();
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: b */
            public int mo87986b() {
                return byteBuffer.arrayOffset();
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: c */
            public boolean mo87987c() {
                return byteBuffer.hasArray();
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: d */
            public boolean mo87988d() {
                return true;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: e */
            public int mo87989e() {
                return byteBuffer.limit();
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: f */
            public ByteBuffer mo87990f() {
                return byteBuffer;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: g */
            public int mo87991g() {
                return byteBuffer.position();
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: h */
            public AllocatedBuffer mo87992h(int i3) {
                Java8Compatibility.m88423d(byteBuffer, i3);
                return this;
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public static AllocatedBuffer m87982j(byte[] bArr) {
        return m87984l(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: k */
    public static AllocatedBuffer m87983k(byte[] bArr, int i3, int i4) {
        if (i3 < 0 || i4 < 0 || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        return m87984l(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: l */
    private static AllocatedBuffer m87984l(final byte[] bArr, final int i3, final int i4) {
        return new AllocatedBuffer() { // from class: com.google.protobuf.AllocatedBuffer.2

            /* JADX INFO: renamed from: a */
            private int f93639a;

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: a */
            public byte[] mo87985a() {
                return bArr;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: b */
            public int mo87986b() {
                return i3;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: c */
            public boolean mo87987c() {
                return true;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: d */
            public boolean mo87988d() {
                return false;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: e */
            public int mo87989e() {
                return i4;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: f */
            public ByteBuffer mo87990f() {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: g */
            public int mo87991g() {
                return this.f93639a;
            }

            @Override // com.google.protobuf.AllocatedBuffer
            /* JADX INFO: renamed from: h */
            public AllocatedBuffer mo87992h(int i5) {
                if (i5 >= 0 && i5 <= i4) {
                    this.f93639a = i5;
                    return this;
                }
                throw new IllegalArgumentException("Invalid position: " + i5);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo87985a();

    /* JADX INFO: renamed from: b */
    public abstract int mo87986b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo87987c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo87988d();

    /* JADX INFO: renamed from: e */
    public abstract int mo87989e();

    /* JADX INFO: renamed from: f */
    public abstract ByteBuffer mo87990f();

    /* JADX INFO: renamed from: g */
    public abstract int mo87991g();

    /* JADX INFO: renamed from: h */
    public abstract AllocatedBuffer mo87992h(int i3);
}
