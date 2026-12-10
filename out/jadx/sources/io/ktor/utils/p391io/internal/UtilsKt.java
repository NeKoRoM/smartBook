package io.ktor.utils.p391io.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\r\u001a\u00020\f*\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m150671d2 = {"", "name", "", "default", "a", "(Ljava/lang/String;I)I", "Ljava/nio/ByteBuffer;", "sub", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I", "prefix", "prefixSkip", "", "f", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)Z", "src", C13832nb.f102296q, "c", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I", "limit", "e", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final int m149117a(String name, int i3) {
        String property;
        Integer numN;
        Intrinsics.m151744j(name, "name");
        try {
            property = System.getProperty("io.ktor.utils.io." + name);
        } catch (SecurityException unused) {
            property = null;
        }
        return (property == null || (numN = StringsKt.m157950n(property)) == null) ? i3 : numN.intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final int m149118b(ByteBuffer byteBuffer, ByteBuffer sub) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        Intrinsics.m151744j(sub, "sub");
        int iPosition = sub.position();
        int iRemaining = sub.remaining();
        byte b3 = sub.get(iPosition);
        int iLimit = byteBuffer.limit();
        for (int iPosition2 = byteBuffer.position(); iPosition2 < iLimit; iPosition2++) {
            if (byteBuffer.get(iPosition2) == b3) {
                int i3 = 1;
                while (true) {
                    if (i3 < iRemaining) {
                        int i4 = iPosition2 + i3;
                        if (i4 != iLimit) {
                            if (byteBuffer.get(i4) != sub.get(iPosition + i3)) {
                                break;
                            }
                            i3++;
                        }
                    }
                    return iPosition2 - byteBuffer.position();
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m149119c(ByteBuffer byteBuffer, ByteBuffer src, int i3) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        Intrinsics.m151744j(src, "src");
        int iRemaining = byteBuffer.remaining();
        int iRemaining2 = src.remaining();
        if (iRemaining2 > iRemaining || iRemaining2 > i3) {
            iRemaining2 = Math.min(iRemaining, Math.min(iRemaining2, i3));
            int i4 = 1;
            if (1 <= iRemaining2) {
                while (true) {
                    byteBuffer.put(src.get());
                    if (i4 == iRemaining2) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            byteBuffer.put(src);
        }
        return iRemaining2;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m149120d(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = byteBuffer2.remaining();
        }
        return m149119c(byteBuffer, byteBuffer2, i3);
    }

    /* JADX INFO: renamed from: e */
    public static final int m149121e(ByteBuffer byteBuffer, ByteBuffer src, int i3) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        Intrinsics.m151744j(src, "src");
        return m149119c(byteBuffer, src, i3 - src.position());
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m149122f(ByteBuffer byteBuffer, ByteBuffer prefix, int i3) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        Intrinsics.m151744j(prefix, "prefix");
        int iMin = Math.min(byteBuffer.remaining(), prefix.remaining() - i3);
        if (iMin <= 0) {
            return false;
        }
        int iPosition = byteBuffer.position();
        int iPosition2 = prefix.position() + i3;
        for (int i4 = 0; i4 < iMin; i4++) {
            if (byteBuffer.get(iPosition + i4) != prefix.get(iPosition2 + i4)) {
                return false;
            }
        }
        return true;
    }
}
