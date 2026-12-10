package kotlinx.p402io;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0006\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"", "size", "offset", "byteCount", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJJ)V", "startIndex", "endIndex", "a", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(B)Ljava/lang/String;", "", "e", "(I)Ljava/lang/String;", "", "[C", "c", "()[C", "HEX_DIGIT_CHARS", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class _UtilKt {

    /* JADX INFO: renamed from: a */
    private static final char[] f182527a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static final void m159808a(long j3, long j4, long j5) {
        if (j4 < 0 || j5 > j3) {
            throw new IndexOutOfBoundsException("startIndex (" + j4 + ") and endIndex (" + j5 + ") are not within the range [0..size(" + j3 + "))");
        }
        if (j4 <= j5) {
            return;
        }
        throw new IllegalArgumentException("startIndex (" + j4 + ") > endIndex (" + j5 + ')');
    }

    /* JADX INFO: renamed from: b */
    public static final void m159809b(long j3, long j4, long j5) {
        if (j4 < 0 || j4 > j3 || j3 - j4 < j5 || j5 < 0) {
            throw new IllegalArgumentException("offset (" + j4 + ") and byteCount (" + j5 + ") are not within the range [0..size(" + j3 + "))");
        }
    }

    /* JADX INFO: renamed from: c */
    public static final char[] m159810c() {
        return f182527a;
    }

    /* JADX INFO: renamed from: d */
    public static final String m159811d(byte b3) {
        char[] cArr = f182527a;
        return StringsKt.m157974t(new char[]{cArr[(b3 >> 4) & 15], cArr[b3 & Ascii.f52489SI]});
    }

    /* JADX INFO: renamed from: e */
    public static final String m159812e(int i3) {
        int i4 = 0;
        if (i3 == 0) {
            return "0";
        }
        char[] cArr = f182527a;
        char[] cArr2 = {cArr[(i3 >> 28) & 15], cArr[(i3 >> 24) & 15], cArr[(i3 >> 20) & 15], cArr[(i3 >> 16) & 15], cArr[(i3 >> 12) & 15], cArr[(i3 >> 8) & 15], cArr[(i3 >> 4) & 15], cArr[i3 & 15]};
        while (i4 < 8 && cArr2[i4] == '0') {
            i4++;
        }
        return StringsKt.m157975u(cArr2, i4, 8);
    }
}
