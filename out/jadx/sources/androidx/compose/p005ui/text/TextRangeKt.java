package androidx.compose.p005ui.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a$\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m150671d2 = {"", "Landroidx/compose/ui/text/TextRange;", "range", "", "e", "(Ljava/lang/CharSequence;J)Ljava/lang/String;", "", "start", TtmlNode.END, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)J", "index", "a", "(I)J", "minimumValue", "maximumValue", "c", "(JII)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextRangeKt {
    /* JADX INFO: renamed from: a */
    public static final long m22401a(int i3) {
        return m22402b(i3, i3);
    }

    /* JADX INFO: renamed from: b */
    public static final long m22402b(int i3, int i4) {
        return TextRange.m22384c(m22404d(i3, i4));
    }

    /* JADX INFO: renamed from: c */
    public static final long m22403c(long j3, int i3, int i4) {
        int iM = RangesKt.m151912m(TextRange.m22395n(j3), i3, i4);
        int iM2 = RangesKt.m151912m(TextRange.m22390i(j3), i3, i4);
        return (iM == TextRange.m22395n(j3) && iM2 == TextRange.m22390i(j3)) ? j3 : m22402b(iM, iM2);
    }

    /* JADX INFO: renamed from: d */
    private static final long m22404d(int i3, int i4) {
        if (i3 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i3 + ", end: " + i4 + ']').toString());
        }
        if (i4 >= 0) {
            return (((long) i4) & 4294967295L) | (((long) i3) << 32);
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i3 + ", end: " + i4 + ']').toString());
    }

    /* JADX INFO: renamed from: e */
    public static final String m22405e(CharSequence charSequence, long j3) {
        return charSequence.subSequence(TextRange.m22393l(j3), TextRange.m22392k(j3)).toString();
    }
}
