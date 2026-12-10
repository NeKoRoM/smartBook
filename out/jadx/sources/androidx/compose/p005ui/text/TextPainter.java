package androidx.compose.p005ui.text;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AbstractC1562p0;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextForegroundStyle;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/text/TextPainter;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "", "a", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/text/TextLayoutResult;)V", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextPainter {

    /* JADX INFO: renamed from: a */
    public static final TextPainter f29895a = new TextPainter();

    private TextPainter() {
    }

    /* JADX INFO: renamed from: a */
    public final void m22381a(Canvas canvas, TextLayoutResult textLayoutResult) {
        boolean z2 = textLayoutResult.m22356i() && !TextOverflow.m23497f(textLayoutResult.getLayoutInput().getOverflow(), TextOverflow.INSTANCE.m23503c());
        if (z2) {
            Rect rectM17511c = RectKt.m17511c(Offset.INSTANCE.m17474c(), SizeKt.m17544a(IntSize.m23637g(textLayoutResult.getSize()), IntSize.m23636f(textLayoutResult.getSize())));
            canvas.mo17556e();
            AbstractC1562p0.m18741e(canvas, rectM17511c, 0, 2, null);
        }
        SpanStyle spanStyleM22444y = textLayoutResult.getLayoutInput().getStyle().m22444y();
        TextDecoration textDecoration = spanStyleM22444y.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = TextDecoration.INSTANCE.m23435c();
        }
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow = spanStyleM22444y.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.m18119a();
        }
        Shadow shadow2 = shadow;
        DrawStyle drawStyle = spanStyleM22444y.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = Fill.f26874a;
        }
        DrawStyle drawStyle2 = drawStyle;
        try {
            Brush brushM22276f = spanStyleM22444y.m22276f();
            if (brushM22276f != null) {
                textLayoutResult.getMultiParagraph().m22075E(canvas, brushM22276f, (64 & 4) != 0 ? Float.NaN : spanStyleM22444y.getTextForegroundStyle() != TextForegroundStyle.Unspecified.f30591b ? spanStyleM22444y.getTextForegroundStyle().getAlpha() : 1.0f, (64 & 8) != 0 ? null : shadow2, (64 & 16) != 0 ? null : textDecoration2, (64 & 32) != 0 ? null : drawStyle2, (64 & 64) != 0 ? DrawScope.INSTANCE.m18477a() : 0);
            } else {
                textLayoutResult.getMultiParagraph().m22074C(canvas, (32 & 2) != 0 ? Color.INSTANCE.m17842f() : spanStyleM22444y.getTextForegroundStyle() != TextForegroundStyle.Unspecified.f30591b ? spanStyleM22444y.getTextForegroundStyle().getValue() : Color.INSTANCE.m17837a(), (32 & 4) != 0 ? null : shadow2, (32 & 8) != 0 ? null : textDecoration2, (32 & 16) == 0 ? drawStyle2 : null, (32 & 32) != 0 ? DrawScope.INSTANCE.m18477a() : 0);
            }
        } finally {
            if (z2) {
                canvas.mo17567p();
            }
        }
    }
}
