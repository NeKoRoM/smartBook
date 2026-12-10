package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class FlowRowKt$Flow$1$1 implements MeasurePolicy {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ LayoutOrientation f121281a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ float f121282b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ SizeMode f121283c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ float f121284d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ MainAxisAlignment f121285e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ MainAxisAlignment f121286f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ FlowCrossAxisAlignment f121287g;

    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f121288a;

        static {
            int[] iArr = new int[FlowCrossAxisAlignment.values().length];
            try {
                iArr[FlowCrossAxisAlignment.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlowCrossAxisAlignment.End.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlowCrossAxisAlignment.Center.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f121288a = iArr;
        }
    }

    FlowRowKt$Flow$1$1(LayoutOrientation layoutOrientation, float f3, SizeMode sizeMode, float f4, MainAxisAlignment mainAxisAlignment, MainAxisAlignment mainAxisAlignment2, FlowCrossAxisAlignment flowCrossAxisAlignment) {
        this.f121281a = layoutOrientation;
        this.f121282b = f3;
        this.f121283c = sizeMode;
        this.f121284d = f4;
        this.f121285e = mainAxisAlignment;
        this.f121286f = mainAxisAlignment2;
        this.f121287g = flowCrossAxisAlignment;
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m111071f(List list, Ref.IntRef intRef, MeasureScope measureScope, float f3, OrientationIndependentConstraints orientationIndependentConstraints, LayoutOrientation layoutOrientation, Placeable placeable) {
        return list.isEmpty() || (intRef.f175967b + measureScope.mo4391b1(f3)) + FlowRowKt.m111067h(placeable, layoutOrientation) <= orientationIndependentConstraints.getMainAxisMax();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m111072h(List list, MeasureScope measureScope, float f3, MainAxisAlignment mainAxisAlignment, MainAxisAlignment mainAxisAlignment2, LayoutOrientation layoutOrientation, int i3, FlowCrossAxisAlignment flowCrossAxisAlignment, List list2, List list3, Placeable.PlacementScope layout) {
        int iIntValue;
        Intrinsics.m151744j(layout, "$this$layout");
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            List list4 = (List) obj;
            int size = list4.size();
            int[] iArr = new int[size];
            int i6 = 0;
            while (i6 < size) {
                iArr[i6] = FlowRowKt.m111067h((Placeable) list4.get(i6), layoutOrientation) + (i6 < CollectionsKt.m151044p(list4) ? measureScope.mo4391b1(f3) : 0);
                i6++;
            }
            Arrangement.Vertical arrangement = i4 < CollectionsKt.m151044p(list) ? mainAxisAlignment.getArrangement() : mainAxisAlignment2.getArrangement();
            int[] iArr2 = new int[size];
            for (int i7 = 0; i7 < size; i7++) {
                iArr2[i7] = 0;
            }
            arrangement.mo5044c(measureScope, i3, iArr, iArr2);
            int i8 = 0;
            for (Object obj2 : list4) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt.m151052x();
                }
                Placeable placeable = (Placeable) obj2;
                int i10 = WhenMappings.f121288a[flowCrossAxisAlignment.ordinal()];
                if (i10 == 1) {
                    iIntValue = 0;
                } else if (i10 == 2) {
                    iIntValue = ((Number) list2.get(i4)).intValue() - FlowRowKt.m111065f(placeable, layoutOrientation);
                } else {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue = IntOffset.m23602i(Alignment.INSTANCE.m16913e().mo16908a(IntSize.INSTANCE.m23641a(), IntSizeKt.m23642a(0, ((Number) list2.get(i4)).intValue() - FlowRowKt.m111065f(placeable, layoutOrientation)), LayoutDirection.Ltr));
                }
                if (layoutOrientation == LayoutOrientation.Horizontal) {
                    Placeable.PlacementScope.m19798i(layout, placeable, iArr2[i8], ((Number) list3.get(i4)).intValue() + iIntValue, 0.0f, 4, null);
                } else {
                    Placeable.PlacementScope.m19798i(layout, placeable, iIntValue + ((Number) list3.get(i4)).intValue(), iArr2[i8], 0.0f, 4, null);
                }
                i8 = i9;
            }
            i4 = i5;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    private static final void m111073i(List list, Ref.IntRef intRef, MeasureScope measureScope, float f3, List list2, List list3, Ref.IntRef intRef2, List list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
        List list5 = list;
        if (!list5.isEmpty()) {
            intRef.f175967b += measureScope.mo4391b1(f3);
        }
        list5.add(CollectionsKt.m151137o1(list2));
        list3.add(Integer.valueOf(intRef2.f175967b));
        list4.add(Integer.valueOf(intRef.f175967b));
        intRef.f175967b += intRef2.f175967b;
        intRef3.f175967b = Math.max(intRef3.f175967b, intRef4.f175967b);
        list2.clear();
        intRef4.f175967b = 0;
        intRef2.f175967b = 0;
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public final MeasureResult mo2693a(final MeasureScope Layout, List measurables, long j3) {
        Ref.IntRef intRef;
        Intrinsics.m151744j(Layout, "$this$Layout");
        Intrinsics.m151744j(measurables, "measurables");
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.IntRef intRef3 = new Ref.IntRef();
        ArrayList arrayList4 = new ArrayList();
        Ref.IntRef intRef4 = new Ref.IntRef();
        Ref.IntRef intRef5 = new Ref.IntRef();
        OrientationIndependentConstraints orientationIndependentConstraints = new OrientationIndependentConstraints(j3, this.f121281a, null);
        long jM23531b = this.f121281a == LayoutOrientation.Horizontal ? ConstraintsKt.m23531b(0, orientationIndependentConstraints.getMainAxisMax(), 0, 0, 13, null) : ConstraintsKt.m23531b(0, 0, 0, orientationIndependentConstraints.getMainAxisMax(), 7, null);
        Iterator it = measurables.iterator();
        while (it.hasNext()) {
            Placeable placeableMo19637f0 = ((Measurable) it.next()).mo19637f0(jM23531b);
            long j4 = jM23531b;
            OrientationIndependentConstraints orientationIndependentConstraints2 = orientationIndependentConstraints;
            Ref.IntRef intRef6 = intRef5;
            if (m111071f(arrayList4, intRef4, Layout, this.f121282b, orientationIndependentConstraints, this.f121281a, placeableMo19637f0)) {
                intRef = intRef4;
            } else {
                intRef = intRef4;
                m111073i(arrayList, intRef3, Layout, this.f121284d, arrayList4, arrayList2, intRef6, arrayList3, intRef2, intRef);
            }
            Ref.IntRef intRef7 = intRef;
            if (!arrayList4.isEmpty()) {
                intRef7.f175967b += Layout.mo4391b1(this.f121282b);
            }
            ArrayList arrayList5 = arrayList4;
            arrayList5.add(placeableMo19637f0);
            intRef7.f175967b += FlowRowKt.m111067h(placeableMo19637f0, this.f121281a);
            intRef5 = intRef6;
            intRef5.f175967b = Math.max(intRef5.f175967b, FlowRowKt.m111065f(placeableMo19637f0, this.f121281a));
            arrayList4 = arrayList5;
            intRef4 = intRef7;
            orientationIndependentConstraints = orientationIndependentConstraints2;
            jM23531b = j4;
            intRef3 = intRef3;
        }
        OrientationIndependentConstraints orientationIndependentConstraints3 = orientationIndependentConstraints;
        ArrayList arrayList6 = arrayList4;
        Ref.IntRef intRef8 = intRef3;
        Ref.IntRef intRef9 = intRef4;
        if (!arrayList6.isEmpty()) {
            m111073i(arrayList, intRef8, Layout, this.f121284d, arrayList6, arrayList2, intRef5, arrayList3, intRef2, intRef9);
        }
        final int iMax = (orientationIndependentConstraints3.getMainAxisMax() == Integer.MAX_VALUE || this.f121283c != SizeMode.Expand) ? Math.max(intRef2.f175967b, orientationIndependentConstraints3.getMainAxisMin()) : orientationIndependentConstraints3.getMainAxisMax();
        int iMax2 = Math.max(intRef8.f175967b, orientationIndependentConstraints3.getCrossAxisMin());
        final LayoutOrientation layoutOrientation = this.f121281a;
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        int i3 = layoutOrientation == layoutOrientation2 ? iMax : iMax2;
        int i4 = layoutOrientation == layoutOrientation2 ? iMax2 : iMax;
        final float f3 = this.f121282b;
        final MainAxisAlignment mainAxisAlignment = this.f121285e;
        final MainAxisAlignment mainAxisAlignment2 = this.f121286f;
        final FlowCrossAxisAlignment flowCrossAxisAlignment = this.f121287g;
        return AbstractC1627e.m19872b(Layout, i3, i4, null, new Function1() { // from class: com.kursx.smartbook.ui.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlowRowKt$Flow$1$1.m111072h(arrayList, Layout, f3, mainAxisAlignment, mainAxisAlignment2, layoutOrientation, iMax, flowCrossAxisAlignment, arrayList2, arrayList3, (Placeable.PlacementScope) obj);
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
