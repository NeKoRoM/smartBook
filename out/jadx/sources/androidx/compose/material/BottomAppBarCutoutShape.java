package androidx.compose.material;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.OutlineKt;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathOperation;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0015\u001a\u00020\f*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m150671d2 = {"Landroidx/compose/material/BottomAppBarCutoutShape;", "Landroidx/compose/ui/graphics/Shape;", "cutoutShape", "Landroidx/compose/material/FabPlacement;", "fabPlacement", "<init>", "(Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/FabPlacement;)V", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/unit/Density;", "density", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)V", "", "cutoutStartPosition", "cutoutEndPosition", "cutoutRadius", "roundedEdgeRadius", "verticalOffset", "c", "(Landroidx/compose/ui/graphics/Path;FFFFF)V", "Landroidx/compose/ui/geometry/Size;", "size", "Landroidx/compose/ui/graphics/Outline;", "a", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/Shape;", "getCutoutShape", "()Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/material/FabPlacement;", "getFabPlacement", "()Landroidx/compose/material/FabPlacement;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final /* data */ class BottomAppBarCutoutShape implements Shape {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Shape cutoutShape;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final FabPlacement fabPlacement;

    public BottomAppBarCutoutShape(Shape shape, FabPlacement fabPlacement) {
        this.cutoutShape = shape;
        this.fabPlacement = fabPlacement;
    }

    /* JADX INFO: renamed from: b */
    private final void m9235b(Path path, LayoutDirection layoutDirection, Density density) {
        float fMo4383D1 = density.mo4383D1(AppBarKt.f12124e);
        float f3 = 2 * fMo4383D1;
        long jM17544a = SizeKt.m17544a(this.fabPlacement.getWidth() + f3, this.fabPlacement.getHeight() + f3);
        float left = this.fabPlacement.getLeft() - fMo4383D1;
        float fM17537i = left + Size.m17537i(jM17544a);
        float fM17535g = Size.m17535g(jM17544a) / 2.0f;
        OutlineKt.m18019a(path, this.cutoutShape.mo3980a(jM17544a, layoutDirection, density));
        path.mo17662g(OffsetKt.m17475a(left, -fM17535g));
        if (Intrinsics.m151739e(this.cutoutShape, RoundedCornerShapeKt.m6881f())) {
            m9236c(path, left, fM17537i, fM17535g, density.mo4383D1(AppBarKt.f12125f), 0.0f);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m9236c(Path path, float f3, float f4, float f5, float f6, float f7) {
        float f8 = -((float) Math.sqrt((f5 * f5) - (f7 * f7)));
        float f9 = f5 + f8;
        float f10 = f3 + f9;
        float f11 = f4 - f9;
        Pair pairM9139o = AppBarKt.m9139o(f8 - 1.0f, f7, f5);
        float fFloatValue = ((Number) pairM9139o.getFirst()).floatValue() + f5;
        float fFloatValue2 = ((Number) pairM9139o.getSecond()).floatValue() - f7;
        path.mo17656a(f10 - f6, 0.0f);
        path.mo17669n(f10 - 1.0f, 0.0f, f3 + fFloatValue, fFloatValue2);
        path.mo17657b(f4 - fFloatValue, fFloatValue2);
        path.mo17669n(f11 + 1.0f, 0.0f, f6 + f11, 0.0f);
        path.close();
    }

    @Override // androidx.compose.p005ui.graphics.Shape
    /* JADX INFO: renamed from: a */
    public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
        Path pathM17686a = AndroidPath_androidKt.m17686a();
        AbstractC1568q2.m18761c(pathM17686a, new Rect(0.0f, 0.0f, Size.m17537i(size), Size.m17535g(size)), null, 2, null);
        Path pathM17686a2 = AndroidPath_androidKt.m17686a();
        m9235b(pathM17686a2, layoutDirection, density);
        pathM17686a2.mo17670o(pathM17686a, pathM17686a2, PathOperation.INSTANCE.m18062a());
        return new Outline.Generic(pathM17686a2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomAppBarCutoutShape)) {
            return false;
        }
        BottomAppBarCutoutShape bottomAppBarCutoutShape = (BottomAppBarCutoutShape) other;
        return Intrinsics.m151739e(this.cutoutShape, bottomAppBarCutoutShape.cutoutShape) && Intrinsics.m151739e(this.fabPlacement, bottomAppBarCutoutShape.fabPlacement);
    }

    public int hashCode() {
        return (this.cutoutShape.hashCode() * 31) + this.fabPlacement.hashCode();
    }

    public String toString() {
        return "BottomAppBarCutoutShape(cutoutShape=" + this.cutoutShape + ", fabPlacement=" + this.fabPlacement + ')';
    }
}
