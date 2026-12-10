package androidx.compose.p005ui.text.platform;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.BrushKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.ShaderBrush;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.text.MultiParagraph;
import androidx.compose.p005ui.text.ParagraphInfo;
import androidx.compose.p005ui.text.style.TextDecoration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a^\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aT\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/ui/text/MultiParagraph;", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "Landroidx/compose/ui/graphics/Brush;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/Shadow;", "shadow", "Landroidx/compose/ui/text/style/TextDecoration;", "decoration", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "", "a", "(Landroidx/compose/ui/text/MultiParagraph;Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidMultiParagraphDraw_androidKt {
    /* JADX INFO: renamed from: a */
    public static final void m23201a(MultiParagraph multiParagraph, Canvas canvas, Brush brush, float f3, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i3) {
        canvas.mo17556e();
        if (multiParagraph.getParagraphInfoList().size() <= 1 || (brush instanceof SolidColor)) {
            m23202b(multiParagraph, canvas, brush, f3, shadow, textDecoration, drawStyle, i3);
        } else if (brush instanceof ShaderBrush) {
            List paragraphInfoList = multiParagraph.getParagraphInfoList();
            int size = paragraphInfoList.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i4 = 0; i4 < size; i4++) {
                ParagraphInfo paragraphInfo = (ParagraphInfo) paragraphInfoList.get(i4);
                height += paragraphInfo.getParagraph().getHeight();
                fMax = Math.max(fMax, paragraphInfo.getParagraph().getWidth());
            }
            Shader shaderMo17800c = ((ShaderBrush) brush).mo17800c(SizeKt.m17544a(fMax, height));
            Matrix matrix = new Matrix();
            shaderMo17800c.getLocalMatrix(matrix);
            List paragraphInfoList2 = multiParagraph.getParagraphInfoList();
            int size2 = paragraphInfoList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ParagraphInfo paragraphInfo2 = (ParagraphInfo) paragraphInfoList2.get(i5);
                paragraphInfo2.getParagraph().mo21962v(canvas, BrushKt.m17799a(shaderMo17800c), f3, shadow, textDecoration, drawStyle, i3);
                canvas.mo17554b(0.0f, paragraphInfo2.getParagraph().getHeight());
                matrix.setTranslate(0.0f, -paragraphInfo2.getParagraph().getHeight());
                shaderMo17800c.setLocalMatrix(matrix);
            }
        }
        canvas.mo17567p();
    }

    /* JADX INFO: renamed from: b */
    private static final void m23202b(MultiParagraph multiParagraph, Canvas canvas, Brush brush, float f3, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i3) {
        List paragraphInfoList = multiParagraph.getParagraphInfoList();
        int size = paragraphInfoList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) paragraphInfoList.get(i4);
            paragraphInfo.getParagraph().mo21962v(canvas, brush, f3, shadow, textDecoration, drawStyle, i3);
            canvas.mo17554b(0.0f, paragraphInfo.getParagraph().getHeight());
        }
    }
}
