package io.ktor.util;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Ljava/nio/ByteBuffer;", "destination", "", "limit", "c", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I", "", "e", "(Ljava/nio/ByteBuffer;)[B", "size", "a", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NIOKt {
    /* JADX INFO: renamed from: a */
    public static final ByteBuffer m148127a(ByteBuffer byteBuffer, int i3) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        Intrinsics.m151743i(byteBufferSlice, "this@copy.slice()");
        Intrinsics.m151743i(byteBufferAllocate, "this@apply");
        m148130d(byteBufferSlice, byteBufferAllocate, 0, 2, null);
        byteBufferAllocate.clear();
        Intrinsics.m151743i(byteBufferAllocate, "allocate(size).apply {\n …ly)\n        clear()\n    }");
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ByteBuffer m148128b(ByteBuffer byteBuffer, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = byteBuffer.remaining();
        }
        return m148127a(byteBuffer, i3);
    }

    /* JADX INFO: renamed from: c */
    public static final int m148129c(ByteBuffer byteBuffer, ByteBuffer destination, int i3) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        Intrinsics.m151744j(destination, "destination");
        int iMin = Math.min(i3, Math.min(byteBuffer.remaining(), destination.remaining()));
        if (iMin == byteBuffer.remaining()) {
            destination.put(byteBuffer);
        } else {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + iMin);
            destination.put(byteBuffer);
            byteBuffer.limit(iLimit);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m148130d(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return m148129c(byteBuffer, byteBuffer2, i3);
    }

    /* JADX INFO: renamed from: e */
    public static final byte[] m148131e(ByteBuffer byteBuffer) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }
}
