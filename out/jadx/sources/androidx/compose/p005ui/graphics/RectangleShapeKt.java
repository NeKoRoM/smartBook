package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\" \u0010\u0006\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/graphics/Shape;", "a", "Landroidx/compose/ui/graphics/Shape;", "()Landroidx/compose/ui/graphics/Shape;", "getRectangleShape$annotations", "()V", "RectangleShape", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RectangleShapeKt {

    /* JADX INFO: renamed from: a */
    private static final Shape f26657a = new Shape() { // from class: androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1
        @Override // androidx.compose.p005ui.graphics.Shape
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Outline.Rectangle mo3980a(long size, LayoutDirection layoutDirection, Density density) {
            return new Outline.Rectangle(SizeKt.m17546c(size));
        }

        public String toString() {
            return "RectangleShape";
        }
    };

    /* JADX INFO: renamed from: a */
    public static final Shape m18089a() {
        return f26657a;
    }
}
