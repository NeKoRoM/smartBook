package kotlin.collections.unsigned;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001a \u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0087\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a \u0010\u0006\u001a\u00020\u0002*\u0004\u0018\u00010\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u0005H\u0087\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a \u0010\t\u001a\u00020\u0002*\u0004\u0018\u00010\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\bH\u0087\u0004¢\u0006\u0004\b\t\u0010\n\u001a \u0010\f\u001a\u00020\u0002*\u0004\u0018\u00010\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u000bH\u0087\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u000e*\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u000e*\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u000e*\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lkotlin/UIntArray;", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I[I)Z", "Lkotlin/ULongArray;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([J[J)Z", "Lkotlin/UByteArray;", "c", "([B[B)Z", "Lkotlin/UShortArray;", "a", "([S[S)Z", "", "f", "([I)Ljava/lang/String;", "h", "([J)Ljava/lang/String;", "e", "([B)Ljava/lang/String;", "g", "([S)Ljava/lang/String;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/unsigned/UArraysKt")
@SourceDebugExtension
public class UArraysKt___UArraysKt extends UArraysKt___UArraysJvmKt {
    /* JADX INFO: renamed from: a */
    public static boolean m151379a(short[] sArr, short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m151380b(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m151381c(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m151382d(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    /* JADX INFO: renamed from: e */
    public static String m151383e(byte[] bArr) {
        String strE0;
        return (bArr == null || (strE0 = CollectionsKt.m151091E0(UByteArray.m150711a(bArr), ", ", C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, null, 56, null)) == null) ? "null" : strE0;
    }

    /* JADX INFO: renamed from: f */
    public static String m151384f(int[] iArr) {
        String strE0;
        return (iArr == null || (strE0 = CollectionsKt.m151091E0(UIntArray.m150734a(iArr), ", ", C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, null, 56, null)) == null) ? "null" : strE0;
    }

    /* JADX INFO: renamed from: g */
    public static String m151385g(short[] sArr) {
        String strE0;
        return (sArr == null || (strE0 = CollectionsKt.m151091E0(UShortArray.m150781a(sArr), ", ", C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, null, 56, null)) == null) ? "null" : strE0;
    }

    /* JADX INFO: renamed from: h */
    public static String m151386h(long[] jArr) {
        String strE0;
        return (jArr == null || (strE0 = CollectionsKt.m151091E0(ULongArray.m150758a(jArr), ", ", C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, null, 56, null)) == null) ? "null" : strE0;
    }
}
