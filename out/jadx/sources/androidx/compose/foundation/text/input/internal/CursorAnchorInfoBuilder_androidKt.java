package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u001ax\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m150671d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "", "text", "Landroidx/compose/ui/text/TextRange;", "selection", "composition", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "Landroid/graphics/Matrix;", "matrix", "Landroidx/compose/ui/geometry/Rect;", "innerTextFieldBounds", "decorationBoxBounds", "", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/TextRange;Landroidx/compose/ui/text/TextLayoutResult;Landroid/graphics/Matrix;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "selectionStart", "c", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;ILandroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/geometry/Rect;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "endOffset", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;IILandroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/geometry/Rect;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CursorAnchorInfoBuilder_androidKt {
    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX INFO: renamed from: a */
    private static final CursorAnchorInfo.Builder m7626a(CursorAnchorInfo.Builder builder, int i3, int i4, TextLayoutResult textLayoutResult, Rect rect) {
        ?? r4;
        float[] fArr = new float[(i4 - i3) * 4];
        textLayoutResult.getMultiParagraph().m22076a(TextRangeKt.m22402b(i3, i4), fArr, 0);
        for (int i5 = i3; i5 < i4; i5++) {
            int i6 = (i5 - i3) * 4;
            Rect rect2 = new Rect(fArr[i6], fArr[i6 + 1], fArr[i6 + 2], fArr[i6 + 3]);
            boolean zM17507z = rect.m17507z(rect2);
            if (LegacyCursorAnchorInfoBuilder_androidKt.m7786c(rect, rect2.m17496o(), rect2.m17499r())) {
                r4 = zM17507z;
                if (!LegacyCursorAnchorInfoBuilder_androidKt.m7786c(rect, rect2.m17497p(), rect2.m17490i())) {
                    r4 = (zM17507z ? 1 : 0) | 2;
                }
            } else {
                r4 = (zM17507z ? 1 : 0) | 2;
            }
            if (textLayoutResult.m22350c(i5) == ResolvedTextDirection.Rtl) {
                r4 = (r4 == true ? 1 : 0) | 4;
            }
            builder.addCharacterBounds(i5, rect2.m17496o(), rect2.m17499r(), rect2.m17497p(), rect2.m17490i(), r4 == true ? 1 : 0);
        }
        return builder;
    }

    /* JADX INFO: renamed from: b */
    public static final CursorAnchorInfo m7627b(CursorAnchorInfo.Builder builder, CharSequence charSequence, long j3, TextRange textRange, TextLayoutResult textLayoutResult, Matrix matrix, Rect rect, Rect rect2, boolean z2, boolean z3, boolean z4, boolean z5) {
        builder.reset();
        builder.setMatrix(matrix);
        int iM22393l = TextRange.m22393l(j3);
        builder.setSelectionRange(iM22393l, TextRange.m22392k(j3));
        if (z2) {
            m7628c(builder, iM22393l, textLayoutResult, rect);
        }
        if (z3) {
            int iM22393l2 = textRange != null ? TextRange.m22393l(textRange.getPackedValue()) : -1;
            int iM22392k = textRange != null ? TextRange.m22392k(textRange.getPackedValue()) : -1;
            if (iM22393l2 >= 0 && iM22393l2 < iM22392k) {
                builder.setComposingText(iM22393l2, charSequence.subSequence(iM22393l2, iM22392k));
                m7626a(builder, iM22393l2, iM22392k, textLayoutResult, rect);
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
    private static final CursorAnchorInfo.Builder m7628c(CursorAnchorInfo.Builder builder, int i3, TextLayoutResult textLayoutResult, Rect rect) {
        if (i3 < 0) {
            return builder;
        }
        Rect rectM22352e = textLayoutResult.m22352e(i3);
        float fL = RangesKt.m151911l(rectM22352e.m17496o(), 0.0f, IntSize.m23637g(textLayoutResult.getSize()));
        boolean zM7786c = LegacyCursorAnchorInfoBuilder_androidKt.m7786c(rect, fL, rectM22352e.m17499r());
        boolean zM7786c2 = LegacyCursorAnchorInfoBuilder_androidKt.m7786c(rect, fL, rectM22352e.m17490i());
        boolean z2 = textLayoutResult.m22350c(i3) == ResolvedTextDirection.Rtl;
        int i4 = (zM7786c || zM7786c2) ? 1 : 0;
        if (!zM7786c || !zM7786c2) {
            i4 |= 2;
        }
        builder.setInsertionMarkerLocation(fL, rectM22352e.m17499r(), rectM22352e.m17490i(), rectM22352e.m17490i(), z2 ? i4 | 4 : i4);
        return builder;
    }
}
