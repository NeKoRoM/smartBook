package androidx.compose.material;

import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1624b;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutModifier;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.DpSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0017\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/material/MinimumInteractiveComponentSizeModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/DpSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getSize-MYxV2XQ", "()J", "size", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class MinimumInteractiveComponentSizeModifier implements LayoutModifier {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long size;

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: D */
    public /* synthetic */ int mo2959D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19862a(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: I */
    public /* synthetic */ int mo2960I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19864c(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object mo2728X(Object obj, Function2 function2) {
        return AbstractC1436b.m17024b(this, obj, function2);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ boolean mo2731c0(Function1 function1) {
        return AbstractC1436b.m17023a(this, function1);
    }

    public boolean equals(Object other) {
        MinimumInteractiveComponentSizeModifier minimumInteractiveComponentSizeModifier = other instanceof MinimumInteractiveComponentSizeModifier ? (MinimumInteractiveComponentSizeModifier) other : null;
        if (minimumInteractiveComponentSizeModifier == null) {
            return false;
        }
        return DpSize.m23584h(this.size, minimumInteractiveComponentSizeModifier.size);
    }

    public int hashCode() {
        return DpSize.m23587k(this.size);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
        return AbstractC1435a.m16988a(this, modifier);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2735m(MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
        final int iMax = Math.max(placeableMo19637f0.getWidth(), measureScope.mo4391b1(DpSize.m23586j(this.size)));
        final int iMax2 = Math.max(placeableMo19637f0.getHeight(), measureScope.mo4391b1(DpSize.m23585i(this.size)));
        return AbstractC1627e.m19872b(measureScope, iMax, iMax2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.MinimumInteractiveComponentSizeModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m9784b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, MathKt.m151831d((iMax - placeableMo19637f0.getWidth()) / 2.0f), MathKt.m151831d((iMax2 - placeableMo19637f0.getHeight()) / 2.0f), 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9784b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2961v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19865d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2962y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return AbstractC1624b.m19863b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }
}
