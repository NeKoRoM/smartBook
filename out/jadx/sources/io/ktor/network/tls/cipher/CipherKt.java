package io.ktor.network.tls.cipher;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\u000f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"", "", "offset", "", "data", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([BIJ)V", "", "c", "([BIS)V", "Ljava/nio/ByteBuffer;", "a", "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "EmptyByteBuffer", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CipherKt {

    /* JADX INFO: renamed from: a */
    private static final ByteBuffer f168962a;

    static {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        Intrinsics.m151743i(byteBufferAllocate, "allocate(0)");
        f168962a = byteBufferAllocate;
    }

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer m147967a() {
        return f168962a;
    }

    /* JADX INFO: renamed from: b */
    public static final void m147968b(byte[] bArr, int i3, long j3) {
        Intrinsics.m151744j(bArr, "<this>");
        for (int i4 = 0; i4 < 8; i4++) {
            bArr[i4 + i3] = (byte) (j3 >>> ((7 - i4) * 8));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m147969c(byte[] bArr, int i3, short s2) {
        Intrinsics.m151744j(bArr, "<this>");
        for (int i4 = 0; i4 < 2; i4++) {
            bArr[i4 + i3] = (byte) (s2 >>> ((1 - i4) * 8));
        }
    }
}
