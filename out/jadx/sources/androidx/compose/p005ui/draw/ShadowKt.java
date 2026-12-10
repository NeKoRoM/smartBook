package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.p005ui.graphics.RectangleShapeKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aF\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "elevation", "Landroidx/compose/ui/graphics/Shape;", "shape", "", "clip", "Landroidx/compose/ui/graphics/Color;", "ambientColor", "spotColor", "a", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Shape;ZJJ)Landroidx/compose/ui/Modifier;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ShadowKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m17182a(Modifier modifier, float f3, Shape shape, boolean z2, long j3, long j4) {
        return (C1840Dp.m23552g(f3, C1840Dp.m23553h((float) 0)) > 0 || z2) ? modifier.mo2732j0(new ShadowGraphicsLayerElement(f3, shape, z2, j3, j4, null)) : modifier;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m17183b(Modifier modifier, float f3, Shape shape, boolean z2, long j3, long j4, int i3, Object obj) {
        boolean z3;
        Shape shapeM18089a = (i3 & 2) != 0 ? RectangleShapeKt.m18089a() : shape;
        if ((i3 & 4) != 0) {
            z3 = false;
            if (C1840Dp.m23552g(f3, C1840Dp.m23553h(0)) > 0) {
                z3 = true;
            }
        } else {
            z3 = z2;
        }
        return m17182a(modifier, f3, shapeM18089a, z3, (i3 & 8) != 0 ? GraphicsLayerScopeKt.m17940a() : j3, (i3 & 16) != 0 ? GraphicsLayerScopeKt.m17940a() : j4);
    }
}
