package androidx.compose.animation;

import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutModifier;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\nJ!\u0010\r\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\nJ!\u0010\u000e\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/animation/LayoutModifierWithPassThroughIntrinsics;", "Landroidx/compose/ui/layout/LayoutModifier;", "<init>", "()V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "measurable", "", "height", "v", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "width", "I", "y", "D", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class LayoutModifierWithPassThroughIntrinsics implements LayoutModifier {
    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: D */
    public final int mo2959D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return intrinsicMeasurable.mo19633I(i3);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: I */
    public final int mo2960I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return intrinsicMeasurable.mo19634W(i3);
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

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
        return AbstractC1435a.m16988a(this, modifier);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: v */
    public final int mo2961v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return intrinsicMeasurable.mo19635a0(i3);
    }

    @Override // androidx.compose.p005ui.layout.LayoutModifier
    /* JADX INFO: renamed from: y */
    public final int mo2962y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return intrinsicMeasurable.mo19636c0(i3);
    }
}
