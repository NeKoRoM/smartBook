package androidx.compose.p005ui.text.android;

import android.graphics.RectF;
import android.text.Layout;
import androidx.compose.p005ui.text.android.selection.SegmentFinder;
import androidx.compose.p005ui.text.android.selection.SegmentFinder_androidKt;
import androidx.compose.p005ui.text.android.selection.WordSegmentFinder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\r\u001aO\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a]\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001am\u0010\u001e\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001am\u0010 \u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b \u0010\u001f\u001a'\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010#\u001a#\u0010'\u001a\u00020\n*\u00020\u00052\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, m150671d2 = {"Landroidx/compose/ui/text/android/TextLayout;", "Landroid/text/Layout;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/ui/text/android/LayoutHelper;", "layoutHelper", "Landroid/graphics/RectF;", "rect", "", "granularity", "Lkotlin/Function2;", "", "inclusionStrategy", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/android/TextLayout;Landroid/text/Layout;Landroidx/compose/ui/text/android/LayoutHelper;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "lineIndex", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "segmentFinder", "getStart", "f", "(Landroidx/compose/ui/text/android/TextLayout;Landroid/text/Layout;Landroidx/compose/ui/text/android/LayoutHelper;ILandroid/graphics/RectF;Landroidx/compose/ui/text/android/selection/SegmentFinder;Lkotlin/jvm/functions/Function2;Z)I", "Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "lineStart", "lineTop", "lineBottom", "", "runLeft", "runRight", "", "horizontalBounds", "e", "(Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;Landroid/graphics/RectF;IIIFF[FLandroidx/compose/ui/text/android/selection/SegmentFinder;Lkotlin/jvm/functions/Function2;)I", "c", "offset", "a", "(II[F)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, TtmlNode.LEFT, TtmlNode.RIGHT, "g", "(Landroid/graphics/RectF;FF)Z", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextLayoutGetRangeForRectExtensions_androidKt {
    /* JADX INFO: renamed from: a */
    private static final float m22602a(int i3, int i4, float[] fArr) {
        return fArr[(i3 - i4) * 2];
    }

    /* JADX INFO: renamed from: b */
    private static final float m22603b(int i3, int i4, float[] fArr) {
        return fArr[((i3 - i4) * 2) + 1];
    }

    /* JADX INFO: renamed from: c */
    private static final int m22604c(LayoutHelper.BidiRun bidiRun, RectF rectF, int i3, int i4, int i5, float f3, float f4, float[] fArr, SegmentFinder segmentFinder, Function2 function2) {
        int start;
        int iMo22670d;
        if (!m22608g(rectF, f3, f4)) {
            return -1;
        }
        if ((bidiRun.getIsRtl() || rectF.right < f4) && (!bidiRun.getIsRtl() || rectF.left > f3)) {
            start = bidiRun.getStart();
            int end = bidiRun.getEnd();
            while (end - start > 1) {
                int i6 = (end + start) / 2;
                float fM22602a = m22602a(i6, i3, fArr);
                if ((bidiRun.getIsRtl() || fM22602a <= rectF.right) && (!bidiRun.getIsRtl() || fM22602a >= rectF.left)) {
                    start = i6;
                } else {
                    end = i6;
                }
            }
            if (bidiRun.getIsRtl()) {
                start = end;
            }
        } else {
            start = bidiRun.getEnd() - 1;
        }
        int iMo22669c = segmentFinder.mo22669c(start + 1);
        if (iMo22669c == -1 || (iMo22670d = segmentFinder.mo22670d(iMo22669c)) <= bidiRun.getStart()) {
            return -1;
        }
        int iD = RangesKt.m151903d(iMo22669c, bidiRun.getStart());
        int iH = RangesKt.m151907h(iMo22670d, bidiRun.getEnd());
        RectF rectF2 = new RectF(0.0f, i4, 0.0f, i5);
        while (true) {
            rectF2.left = bidiRun.getIsRtl() ? m22602a(iH - 1, i3, fArr) : m22602a(iD, i3, fArr);
            rectF2.right = bidiRun.getIsRtl() ? m22603b(iD, i3, fArr) : m22603b(iH - 1, i3, fArr);
            if (((Boolean) function2.invoke(rectF2, rectF)).booleanValue()) {
                return iH;
            }
            iH = segmentFinder.mo22667a(iH);
            if (iH == -1 || iH <= bidiRun.getStart()) {
                return -1;
            }
            iD = RangesKt.m151903d(segmentFinder.mo22669c(iH), bidiRun.getStart());
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int[] m22605d(TextLayout textLayout, Layout layout, LayoutHelper layoutHelper, RectF rectF, int i3, Function2 function2) {
        int i4;
        int i5;
        SegmentFinder wordSegmentFinder = i3 == 1 ? new WordSegmentFinder(textLayout.m22572G(), textLayout.m22574I()) : SegmentFinder_androidKt.m22673a(textLayout.m22572G(), textLayout.getTextPaint());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > textLayout.m22587l(lineForVertical) && (lineForVertical = lineForVertical + 1) >= textLayout.getLineCount()) {
            return null;
        }
        int i6 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < textLayout.m22598w(0)) {
            return null;
        }
        int iM22607f = m22607f(textLayout, layout, layoutHelper, i6, rectF, wordSegmentFinder, function2, true);
        while (true) {
            i4 = i6;
            i5 = iM22607f;
            if (i5 != -1 || i4 >= lineForVertical2) {
                break;
            }
            i6 = i4 + 1;
            iM22607f = m22607f(textLayout, layout, layoutHelper, i6, rectF, wordSegmentFinder, function2, true);
        }
        if (i5 == -1) {
            return null;
        }
        int iM22607f2 = m22607f(textLayout, layout, layoutHelper, lineForVertical2, rectF, wordSegmentFinder, function2, false);
        while (iM22607f2 == -1 && i4 < lineForVertical2) {
            lineForVertical2--;
            iM22607f2 = m22607f(textLayout, layout, layoutHelper, lineForVertical2, rectF, wordSegmentFinder, function2, false);
        }
        if (iM22607f2 == -1) {
            return null;
        }
        return new int[]{wordSegmentFinder.mo22669c(i5 + 1), wordSegmentFinder.mo22670d(iM22607f2 - 1)};
    }

    /* JADX INFO: renamed from: e */
    private static final int m22606e(LayoutHelper.BidiRun bidiRun, RectF rectF, int i3, int i4, int i5, float f3, float f4, float[] fArr, SegmentFinder segmentFinder, Function2 function2) {
        int start;
        int iMo22669c;
        if (!m22608g(rectF, f3, f4)) {
            return -1;
        }
        if ((bidiRun.getIsRtl() || rectF.left > f3) && (!bidiRun.getIsRtl() || rectF.right < f4)) {
            start = bidiRun.getStart();
            int end = bidiRun.getEnd();
            while (end - start > 1) {
                int i6 = (end + start) / 2;
                float fM22602a = m22602a(i6, i3, fArr);
                if ((bidiRun.getIsRtl() || fM22602a <= rectF.left) && (!bidiRun.getIsRtl() || fM22602a >= rectF.right)) {
                    start = i6;
                } else {
                    end = i6;
                }
            }
            if (bidiRun.getIsRtl()) {
                start = end;
            }
        } else {
            start = bidiRun.getStart();
        }
        int iMo22670d = segmentFinder.mo22670d(start);
        if (iMo22670d == -1 || (iMo22669c = segmentFinder.mo22669c(iMo22670d)) >= bidiRun.getEnd()) {
            return -1;
        }
        int iD = RangesKt.m151903d(iMo22669c, bidiRun.getStart());
        int iH = RangesKt.m151907h(iMo22670d, bidiRun.getEnd());
        RectF rectF2 = new RectF(0.0f, i4, 0.0f, i5);
        while (true) {
            rectF2.left = bidiRun.getIsRtl() ? m22602a(iH - 1, i3, fArr) : m22602a(iD, i3, fArr);
            rectF2.right = bidiRun.getIsRtl() ? m22603b(iD, i3, fArr) : m22603b(iH - 1, i3, fArr);
            if (((Boolean) function2.invoke(rectF2, rectF)).booleanValue()) {
                return iD;
            }
            iD = segmentFinder.mo22668b(iD);
            if (iD == -1 || iD >= bidiRun.getEnd()) {
                return -1;
            }
            iH = RangesKt.m151907h(segmentFinder.mo22670d(iD), bidiRun.getEnd());
        }
    }

    /* JADX INFO: renamed from: f */
    private static final int m22607f(TextLayout textLayout, Layout layout, LayoutHelper layoutHelper, int i3, RectF rectF, SegmentFinder segmentFinder, Function2 function2, boolean z2) {
        int lineTop = layout.getLineTop(i3);
        int lineBottom = layout.getLineBottom(i3);
        int lineStart = layout.getLineStart(i3);
        int lineEnd = layout.getLineEnd(i3);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        textLayout.m22579b(i3, fArr);
        LayoutHelper.BidiRun[] bidiRunArrM22502d = layoutHelper.m22502d(i3);
        IntProgression intProgressionS0 = z2 ? ArraysKt.m151000s0(bidiRunArrM22502d) : RangesKt.m151917r(ArraysKt.m151008w0(bidiRunArrM22502d), 0);
        int first = intProgressionS0.getFirst();
        int last = intProgressionS0.getLast();
        int step = intProgressionS0.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return -1;
        }
        int i4 = first;
        while (true) {
            LayoutHelper.BidiRun bidiRun = bidiRunArrM22502d[i4];
            float fM22602a = bidiRun.getIsRtl() ? m22602a(bidiRun.getEnd() - 1, lineStart, fArr) : m22602a(bidiRun.getStart(), lineStart, fArr);
            float fM22603b = bidiRun.getIsRtl() ? m22603b(bidiRun.getStart(), lineStart, fArr) : m22603b(bidiRun.getEnd() - 1, lineStart, fArr);
            int iM22606e = z2 ? m22606e(bidiRun, rectF, lineStart, lineTop, lineBottom, fM22602a, fM22603b, fArr, segmentFinder, function2) : m22604c(bidiRun, rectF, lineStart, lineTop, lineBottom, fM22602a, fM22603b, fArr, segmentFinder, function2);
            if (iM22606e >= 0) {
                return iM22606e;
            }
            if (i4 == last) {
                return -1;
            }
            i4 += step;
            last = last;
            bidiRunArrM22502d = bidiRunArrM22502d;
        }
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m22608g(RectF rectF, float f3, float f4) {
        return f4 >= rectF.left && f3 <= rectF.right;
    }
}
