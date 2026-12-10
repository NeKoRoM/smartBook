package androidx.compose.material3;

import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m150671d2 = {"Landroidx/compose/material3/CenteredContentMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "<init>", "()V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class CenteredContentMeasurePolicy implements MeasurePolicy {
    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
        final ArrayList arrayList;
        int iH;
        int iM23518l = Constraints.m23518l(j3);
        int iM23519m = Constraints.m23519m(j3);
        int size = list.size();
        if (size < 1) {
            return AbstractC1627e.m19872b(measureScope, iM23518l, iM23519m, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.CenteredContentMeasurePolicy$measure$1
                /* JADX INFO: renamed from: b */
                public final void m11028b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11028b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        int i3 = 0;
        if (Constraints.m23514h(j3)) {
            int i4 = iM23518l / size;
            int iM11757j = ExpressiveNavigationBarKt.m11757j(size, iM23518l);
            intRef.f175967b = iM11757j;
            int i5 = (iM23518l - (iM11757j * 2)) / size;
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                int iMo19633I = ((Measurable) list.get(i6)).mo19633I(i5);
                if (iM23519m < iMo19633I) {
                    iM23519m = RangesKt.m151907h(iMo19633I, Constraints.m23517k(j3));
                }
            }
            arrayList = new ArrayList(list.size());
            int size3 = list.size();
            while (i3 < size3) {
                Measurable measurable = (Measurable) list.get(i3);
                int iMo19636c0 = measurable.mo19636c0(Constraints.m23519m(j3));
                if (i5 < iMo19636c0) {
                    iH = RangesKt.m151907h(iMo19636c0, i4);
                    intRef.f175967b -= (iH - i5) / 2;
                } else {
                    iH = i5;
                }
                arrayList.add(measurable.mo19637f0(ConstraintsKt.m23536g(j3, Constraints.INSTANCE.m23527c(iH, iM23519m))));
                i3++;
            }
        } else {
            arrayList = new ArrayList(list.size());
            int size4 = list.size();
            while (i3 < size4) {
                arrayList.add(((Measurable) list.get(i3)).mo19637f0(ConstraintsKt.m23536g(j3, Constraints.INSTANCE.m23528d(iM23519m))));
                i3++;
            }
        }
        return AbstractC1627e.m19872b(measureScope, iM23518l, iM23519m, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.CenteredContentMeasurePolicy$measure$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m11029b(Placeable.PlacementScope placementScope) {
                int width = intRef.f175967b;
                List list2 = arrayList;
                int size5 = list2.size();
                for (int i7 = 0; i7 < size5; i7++) {
                    Placeable placeable = (Placeable) list2.get(i7);
                    Placeable.PlacementScope.m19800m(placementScope, placeable, width, 0, 0.0f, 4, null);
                    width += placeable.getWidth();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11029b((Placeable.PlacementScope) obj);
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
