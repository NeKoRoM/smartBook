package androidx.compose.p005ui.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a<\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m150671d2 = {"", "Landroidx/compose/ui/text/ParagraphInfo;", "paragraphInfoList", "", "index", "a", "(Ljava/util/List;I)I", "", "y", "c", "(Ljava/util/List;F)I", "Landroidx/compose/ui/text/TextRange;", "range", "Lkotlin/Function1;", "", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V", "lineIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MultiParagraphKt {
    /* JADX INFO: renamed from: a */
    public static final int m22115a(List list, int i3) {
        byte b3;
        int size = list.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) list.get(i5);
            if (paragraphInfo.getStartIndex() > i3) {
                b3 = 1;
            } else {
                b3 = paragraphInfo.getEndIndex() <= i3 ? (byte) -1 : (byte) 0;
            }
            if (b3 < 0) {
                i4 = i5 + 1;
            } else {
                if (b3 <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    /* JADX INFO: renamed from: b */
    public static final int m22116b(List list, int i3) {
        byte b3;
        int size = list.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) list.get(i5);
            if (paragraphInfo.getStartLineIndex() > i3) {
                b3 = 1;
            } else {
                b3 = paragraphInfo.getEndLineIndex() <= i3 ? (byte) -1 : (byte) 0;
            }
            if (b3 < 0) {
                i4 = i5 + 1;
            } else {
                if (b3 <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    /* JADX INFO: renamed from: c */
    public static final int m22117c(List list, float f3) {
        byte b3;
        if (f3 <= 0.0f) {
            return 0;
        }
        if (f3 >= ((ParagraphInfo) CollectionsKt.m151093G0(list)).getBottom()) {
            return CollectionsKt.m151044p(list);
        }
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            ParagraphInfo paragraphInfo = (ParagraphInfo) list.get(i4);
            if (paragraphInfo.getTop() > f3) {
                b3 = 1;
            } else {
                b3 = paragraphInfo.getBottom() <= f3 ? (byte) -1 : (byte) 0;
            }
            if (b3 < 0) {
                i3 = i4 + 1;
            } else {
                if (b3 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: renamed from: d */
    public static final void m22118d(List list, long j3, Function1 function1) {
        int size = list.size();
        for (int iM22115a = m22115a(list, TextRange.m22393l(j3)); iM22115a < size; iM22115a++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) list.get(iM22115a);
            if (paragraphInfo.getStartIndex() >= TextRange.m22392k(j3)) {
                return;
            }
            if (paragraphInfo.getStartIndex() != paragraphInfo.getEndIndex()) {
                function1.invoke(paragraphInfo);
            }
        }
    }
}
