package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.input.OffsetMapping;
import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\u001ak\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001f\u001a\u00020\f*\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "Landroidx/compose/ui/text/input/TextFieldValue;", "textFieldValue", "Landroidx/compose/ui/text/input/OffsetMapping;", "offsetMapping", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "Landroid/graphics/Matrix;", "matrix", "Landroidx/compose/ui/geometry/Rect;", "innerTextFieldBounds", "decorationBoxBounds", "", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Landroid/graphics/Matrix;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "selectionStart", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;ILandroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/geometry/Rect;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "endOffset", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;IILandroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/geometry/Rect;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "", "x", "y", "c", "(Landroidx/compose/ui/geometry/Rect;FF)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LegacyCursorAnchorInfoBuilder_androidKt {
    /* JADX WARN: Code duplicated, block: B:10:0x0063  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.view.inputmethod.CursorAnchorInfo$Builder] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: a */
    private static final CursorAnchorInfo.Builder m7784a(CursorAnchorInfo.Builder builder, int i3, int i4, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, Rect rect) {
        ?? r7;
        int i5 = i3;
        int iMo7407b = offsetMapping.mo7407b(i5);
        int iMo7407b2 = offsetMapping.mo7407b(i4);
        float[] fArr = new float[(iMo7407b2 - iMo7407b) * 4];
        textLayoutResult.getMultiParagraph().m22076a(TextRangeKt.m22402b(iMo7407b, iMo7407b2), fArr, 0);
        while (i5 < i4) {
            int iMo7407b3 = offsetMapping.mo7407b(i5);
            int i6 = (iMo7407b3 - iMo7407b) * 4;
            Rect rect2 = new Rect(fArr[i6], fArr[i6 + 1], fArr[i6 + 2], fArr[i6 + 3]);
            boolean zM17507z = rect.m17507z(rect2);
            if (m7786c(rect, rect2.m17496o(), rect2.m17499r())) {
                r7 = zM17507z;
                if (!m7786c(rect, rect2.m17497p(), rect2.m17490i())) {
                    r7 = (zM17507z ? 1 : 0) | 2;
                }
            } else {
                r7 = (zM17507z ? 1 : 0) | 2;
            }
            builder.addCharacterBounds(i5, rect2.m17496o(), rect2.m17499r(), rect2.m17497p(), rect2.m17490i(), textLayoutResult.m22350c(iMo7407b3) == ResolvedTextDirection.Rtl ? r7 | 4 : r7);
            i5++;
        }
        return builder;
    }

    /* JADX INFO: renamed from: b */
    public static final CursorAnchorInfo m7785b(CursorAnchorInfo.Builder builder, TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, Matrix matrix, Rect rect, Rect rect2, boolean z2, boolean z3, boolean z4, boolean z5) {
        builder.reset();
        builder.setMatrix(matrix);
        int iM22393l = TextRange.m22393l(textFieldValue.getSelection());
        builder.setSelectionRange(iM22393l, TextRange.m22392k(textFieldValue.getSelection()));
        if (z2) {
            m7787d(builder, iM22393l, offsetMapping, textLayoutResult, rect);
        }
        if (z3) {
            TextRange composition = textFieldValue.getComposition();
            int iM22393l2 = composition != null ? TextRange.m22393l(composition.getPackedValue()) : -1;
            TextRange composition2 = textFieldValue.getComposition();
            int iM22392k = composition2 != null ? TextRange.m22392k(composition2.getPackedValue()) : -1;
            if (iM22393l2 >= 0 && iM22393l2 < iM22392k) {
                builder.setComposingText(iM22393l2, textFieldValue.m23114i().subSequence(iM22393l2, iM22392k));
                m7784a(builder, iM22393l2, iM22392k, offsetMapping, textLayoutResult, rect);
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33 && z4) {
            CursorAnchorInfoApi33Helper.m7624a(builder, rect2);
        }
        if (i3 >= 34 && z5) {
            CursorAnchorInfoApi34Helper.m7625a(builder, textLayoutResult, rect);
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7786c(Rect rect, float f3, float f4) {
        float fM17496o = rect.m17496o();
        if (f3 <= rect.m17497p() && fM17496o <= f3) {
            float fM17499r = rect.m17499r();
            if (f4 <= rect.m17490i() && fM17499r <= f4) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static final CursorAnchorInfo.Builder m7787d(CursorAnchorInfo.Builder builder, int i3, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, Rect rect) {
        if (i3 < 0) {
            return builder;
        }
        int iMo7407b = offsetMapping.mo7407b(i3);
        Rect rectM22352e = textLayoutResult.m22352e(iMo7407b);
        float fL = RangesKt.m151911l(rectM22352e.m17496o(), 0.0f, IntSize.m23637g(textLayoutResult.getSize()));
        boolean zM7786c = m7786c(rect, fL, rectM22352e.m17499r());
        boolean zM7786c2 = m7786c(rect, fL, rectM22352e.m17490i());
        boolean z2 = textLayoutResult.m22350c(iMo7407b) == ResolvedTextDirection.Rtl;
        int i4 = (zM7786c || zM7786c2) ? 1 : 0;
        if (!zM7786c || !zM7786c2) {
            i4 |= 2;
        }
        builder.setInsertionMarkerLocation(fL, rectM22352e.m17499r(), rectM22352e.m17490i(), rectM22352e.m17490i(), z2 ? i4 | 4 : i4);
        return builder;
    }
}
