package androidx.compose.p005ui.text.android.style;

import android.graphics.Paint;
import android.text.Layout;
import androidx.compose.p005ui.text.android.TextLayout_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m150671d2 = {"Landroid/text/Layout;", "", "lineIndex", "Landroid/graphics/Paint;", "paint", "", "a", "(Landroid/text/Layout;ILandroid/graphics/Paint;)F", "c", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class IndentationFixSpan_androidKt {

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30031a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f30031a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final float m22692a(Layout layout, int i3, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i3);
        if (!TextLayout_androidKt.m22621m(layout, i3) || layout.getParagraphDirection(i3) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float primaryHorizontal = (layout.getPrimaryHorizontal(layout.getLineStart(i3) + layout.getEllipsisStart(i3)) - lineLeft) + paint.measureText("…");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i3);
        if ((paragraphAlignment == null ? -1 : WhenMappings.f30031a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - primaryHorizontal) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - primaryHorizontal;
        }
        return fAbs + width;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ float m22693b(Layout layout, int i3, Paint paint, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            paint = layout.getPaint();
        }
        return m22692a(layout, i3, paint);
    }

    /* JADX INFO: renamed from: c */
    public static final float m22694c(Layout layout, int i3, Paint paint) {
        float width;
        float width2;
        if (!TextLayout_androidKt.m22621m(layout, i3)) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i3) != -1 || layout.getWidth() >= layout.getLineRight(i3)) {
            return 0.0f;
        }
        float lineRight = (layout.getLineRight(i3) - layout.getPrimaryHorizontal(layout.getLineStart(i3) + layout.getEllipsisStart(i3))) + paint.measureText("…");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i3);
        if ((paragraphAlignment != null ? WhenMappings.f30031a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i3);
            width2 = (layout.getWidth() - lineRight) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i3);
            width2 = layout.getWidth() - lineRight;
        }
        return width - width2;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ float m22695d(Layout layout, int i3, Paint paint, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            paint = layout.getPaint();
        }
        return m22694c(layout, i3, paint);
    }
}
