package androidx.constraintlayout.compose;

import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, m150672k = 3, m150673mv = {1, 8, 0})
public final class ConstraintLayoutKt$ConstraintLayout$measurePolicy$1$1 implements MeasurePolicy {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MutableState f31120a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Measurer f31121b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ConstraintSetForInlineDsl f31122c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ int f31123d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ MutableState f31124e;

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
        this.f31120a.getValue();
        long jM24131x = this.f31121b.m24131x(j3, measureScope.getLayoutDirection(), this.f31122c, list, this.f31123d);
        this.f31124e.getValue();
        int iM23637g = IntSize.m23637g(jM24131x);
        int iM23636f = IntSize.m23636f(jM24131x);
        final Measurer measurer = this.f31121b;
        return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$ConstraintLayout$measurePolicy$1$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m24014b(Placeable.PlacementScope placementScope) {
                measurer.m24130w(placementScope, list);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m24014b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: b */
    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i3);
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: c */
    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i3);
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: d */
    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i3);
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: g */
    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i3);
    }
}
