package androidx.compose.foundation.layout;

import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J9\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "Landroidx/compose/ui/layout/Placeable;", "", "h", "(Landroidx/compose/ui/layout/Placeable;)I", "e", "placeable", "Landroidx/compose/foundation/layout/RowColumnParentData;", "rowColumnParentData", "crossAxisLayoutSize", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "beforeCrossAxisAlignmentLine", C13832nb.f102296q, "(Landroidx/compose/ui/layout/Placeable;Landroidx/compose/foundation/layout/RowColumnParentData;ILandroidx/compose/ui/unit/LayoutDirection;I)I", "", "f", "()Z", "isHorizontal", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "o", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "l", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "i", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "crossAxisAlignment", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface FlowLineMeasurePolicy extends RowColumnMeasurePolicy {

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.FlowLineMeasurePolicy$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    public abstract /* synthetic */ class CC {
        /* JADX INFO: renamed from: a */
        public static long m5245a(FlowLineMeasurePolicy flowLineMeasurePolicy, int i3, int i4, int i5, int i6, boolean z2) {
            return flowLineMeasurePolicy.getIsHorizontal() ? RowKt.m5431a(z2, i3, i4, i5, i6) : ColumnKt.m5099b(z2, i3, i4, i5, i6);
        }

        /* JADX INFO: renamed from: b */
        public static int m5246b(FlowLineMeasurePolicy flowLineMeasurePolicy, Placeable placeable) {
            return flowLineMeasurePolicy.getIsHorizontal() ? placeable.mo19789u0() : placeable.mo19791x0();
        }

        /* JADX INFO: renamed from: c */
        public static int m5247c(FlowLineMeasurePolicy flowLineMeasurePolicy, Placeable placeable, RowColumnParentData rowColumnParentData, int i3, LayoutDirection layoutDirection, int i4) {
            CrossAxisAlignment crossAxisAlignmentMo5241i;
            if (rowColumnParentData == null || (crossAxisAlignmentMo5241i = rowColumnParentData.getCrossAxisAlignment()) == null) {
                crossAxisAlignmentMo5241i = flowLineMeasurePolicy.getCrossAxisAlignment();
            }
            int iMo5102e = i3 - flowLineMeasurePolicy.mo5102e(placeable);
            if (flowLineMeasurePolicy.getIsHorizontal()) {
                layoutDirection = LayoutDirection.Ltr;
            }
            return crossAxisAlignmentMo5241i.mo5141a(iMo5102e, layoutDirection, placeable, i4);
        }

        /* JADX INFO: renamed from: d */
        public static int m5248d(FlowLineMeasurePolicy flowLineMeasurePolicy, Placeable placeable) {
            return flowLineMeasurePolicy.getIsHorizontal() ? placeable.mo19791x0() : placeable.mo19789u0();
        }

        /* JADX INFO: renamed from: e */
        public static MeasureResult m5249e(final FlowLineMeasurePolicy flowLineMeasurePolicy, final Placeable[] placeableArr, final MeasureScope measureScope, final int i3, final int[] iArr, int i4, final int i5, final int[] iArr2, final int i6, final int i7, final int i8) {
            int i9;
            int i10;
            if (flowLineMeasurePolicy.getIsHorizontal()) {
                i10 = i4;
                i9 = i5;
            } else {
                i9 = i4;
                i10 = i5;
            }
            return AbstractC1627e.m19872b(measureScope, i10, i9, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowLineMeasurePolicy$placeHelper$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m5251b(Placeable.PlacementScope placementScope) {
                    int[] iArr3 = iArr2;
                    int i11 = iArr3 != null ? iArr3[i6] : 0;
                    for (int i12 = i7; i12 < i8; i12++) {
                        Placeable placeable = placeableArr[i12];
                        Intrinsics.m151741g(placeable);
                        int iMo5243n = flowLineMeasurePolicy.mo5243n(placeable, RowColumnImplKt.m5418d(placeable), i5, measureScope.getLayoutDirection(), i3) + i11;
                        if (flowLineMeasurePolicy.getIsHorizontal()) {
                            Placeable.PlacementScope.m19798i(placementScope, placeable, iArr[i12 - i7], iMo5243n, 0.0f, 4, null);
                        } else {
                            Placeable.PlacementScope.m19798i(placementScope, placeable, iMo5243n, iArr[i12 - i7], 0.0f, 4, null);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5251b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }

        /* JADX INFO: renamed from: f */
        public static void m5250f(FlowLineMeasurePolicy flowLineMeasurePolicy, int i3, int[] iArr, int[] iArr2, MeasureScope measureScope) {
            if (flowLineMeasurePolicy.getIsHorizontal()) {
                flowLineMeasurePolicy.getHorizontalArrangement().mo5040b(measureScope, i3, iArr, measureScope.getLayoutDirection(), iArr2);
            } else {
                flowLineMeasurePolicy.getVerticalArrangement().mo5044c(measureScope, i3, iArr, iArr2);
            }
        }
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: e */
    int mo5102e(Placeable placeable);

    /* JADX INFO: renamed from: f */
    boolean getIsHorizontal();

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: h */
    int mo5103h(Placeable placeable);

    /* JADX INFO: renamed from: i */
    CrossAxisAlignment getCrossAxisAlignment();

    /* JADX INFO: renamed from: l */
    Arrangement.Vertical getVerticalArrangement();

    /* JADX INFO: renamed from: n */
    int mo5243n(Placeable placeable, RowColumnParentData rowColumnParentData, int crossAxisLayoutSize, LayoutDirection layoutDirection, int beforeCrossAxisAlignmentLine);

    /* JADX INFO: renamed from: o */
    Arrangement.Horizontal getHorizontalArrangement();
}
