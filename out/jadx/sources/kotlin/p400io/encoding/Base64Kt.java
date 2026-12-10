package kotlin.p400io.encoding;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u000b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007\"\u001a\u0010\u0013\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u0012\u0004\b\u0012\u0010\r¨\u0006\u0014"}, m150671d2 = {"", "symbol", "", "e", "(I)Z", "", "a", "[B", "base64EncodeMap", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[I", "getBase64DecodeMap$annotations", "()V", "base64DecodeMap", "c", "base64UrlEncodeMap", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getBase64UrlDecodeMap$annotations", "base64UrlDecodeMap", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Base64Kt {

    /* JADX INFO: renamed from: a */
    private static final byte[] f175809a;

    /* JADX INFO: renamed from: b */
    private static final int[] f175810b;

    /* JADX INFO: renamed from: c */
    private static final byte[] f175811c;

    /* JADX INFO: renamed from: d */
    private static final int[] f175812d;

    static {
        byte[] bArr = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f175809a = bArr;
        int[] iArr = new int[256];
        int i3 = 0;
        ArraysKt.m150846A(iArr, -1, 0, 0, 6, null);
        iArr[61] = -2;
        int length = bArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            iArr[bArr[i4]] = i5;
            i4++;
            i5++;
        }
        f175810b = iArr;
        byte[] bArr2 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        f175811c = bArr2;
        int[] iArr2 = new int[256];
        ArraysKt.m150846A(iArr2, -1, 0, 0, 6, null);
        iArr2[61] = -2;
        int length2 = bArr2.length;
        int i6 = 0;
        while (i3 < length2) {
            iArr2[bArr2[i3]] = i6;
            i3++;
            i6++;
        }
        f175812d = iArr2;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m151549e(int i3) {
        if (i3 >= 0) {
            int[] iArr = f175810b;
            if (i3 < iArr.length && iArr[i3] != -1) {
                return true;
            }
        }
        return false;
    }
}
