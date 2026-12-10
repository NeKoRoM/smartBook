package androidx.compose.p005ui.text;

import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.text.style.TextDecoration;

/* JADX INFO: renamed from: androidx.compose.ui.text.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1761a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m22454a(Paragraph paragraph, Canvas canvas, long j3, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-LG529CI");
        }
        paragraph.mo21957q(canvas, (i4 & 2) != 0 ? Color.INSTANCE.m17842f() : j3, (i4 & 4) != 0 ? null : shadow, (i4 & 8) != 0 ? null : textDecoration, (i4 & 16) == 0 ? drawStyle : null, (i4 & 32) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m22455b(Paragraph paragraph, Canvas canvas, Brush brush, float f3, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-hn5TExg");
        }
        paragraph.mo21962v(canvas, brush, (i4 & 4) != 0 ? Float.NaN : f3, (i4 & 8) != 0 ? null : shadow, (i4 & 16) != 0 ? null : textDecoration, (i4 & 32) != 0 ? null : drawStyle, (i4 & 64) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
    }
}
