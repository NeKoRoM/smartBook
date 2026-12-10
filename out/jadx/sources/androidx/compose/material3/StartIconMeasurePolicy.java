package androidx.compose.material3;

import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ,\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u0016*\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\u00020\u0016*\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u0007\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001d\u0010\b\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b%\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, m150671d2 = {"Landroidx/compose/material3/StartIconMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Lkotlin/Function0;", "", "animationProgress", "Landroidx/compose/ui/unit/Dp;", "indicatorHorizontalPadding", "indicatorVerticalPadding", "startIconToLabelHorizontalPadding", "<init>", "(Lkotlin/jvm/functions/Function0;FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "g", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getAnimationProgress", "()Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getIndicatorHorizontalPadding-D9Ej5fM", "()F", "c", "getIndicatorVerticalPadding-D9Ej5fM", "getStartIconToLabelHorizontalPadding-D9Ej5fM", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class StartIconMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 animationProgress;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float indicatorHorizontalPadding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float indicatorVerticalPadding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float startIconToLabelHorizontalPadding;

    private StartIconMeasurePolicy(Function0 function0, float f3, float f4, float f5) {
        this.animationProgress = function0;
        this.indicatorHorizontalPadding = f3;
        this.indicatorVerticalPadding = f4;
        this.startIconToLabelHorizontalPadding = f5;
    }

    public /* synthetic */ StartIconMeasurePolicy(Function0 function0, float f3, float f4, float f5, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, f3, f4, f5);
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
        float fFloatValue = ((Number) this.animationProgress.invoke()).floatValue();
        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
        float f3 = 2;
        long jM23544o = ConstraintsKt.m23544o(jM23510d, -measureScope.mo4391b1(C1840Dp.m23553h(this.indicatorHorizontalPadding * f3)), -measureScope.mo4391b1(C1840Dp.m23553h(this.indicatorVerticalPadding * f3)));
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Measurable measurable = (Measurable) list.get(i3);
            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "icon")) {
                Placeable placeableMo19637f0 = measurable.mo19637f0(jM23544o);
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Measurable measurable2 = (Measurable) list.get(i4);
                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), "label")) {
                        Placeable placeableMo19637f1 = measurable2.mo19637f0(ConstraintsKt.m23545p(jM23544o, -(placeableMo19637f0.getWidth() + measureScope.mo4391b1(this.startIconToLabelHorizontalPadding)), 0, 2, null));
                        int width = placeableMo19637f0.getWidth() + placeableMo19637f1.getWidth() + measureScope.mo4391b1(C1840Dp.m23553h(this.startIconToLabelHorizontalPadding + C1840Dp.m23553h(this.indicatorHorizontalPadding * f3)));
                        int iMax = Math.max(placeableMo19637f0.getHeight(), placeableMo19637f1.getHeight()) + measureScope.mo4391b1(C1840Dp.m23553h(this.indicatorVerticalPadding * f3));
                        int iD = MathKt.m151831d(width * fFloatValue);
                        int size3 = list.size();
                        for (int i5 = 0; i5 < size3; i5++) {
                            Measurable measurable3 = (Measurable) list.get(i5);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable3), "indicatorRipple")) {
                                Placeable placeableMo19637f2 = measurable3.mo19637f0(ConstraintsKt.m23536g(jM23510d, Constraints.INSTANCE.m23527c(width, iMax)));
                                int size4 = list.size();
                                for (int i6 = 0; i6 < size4; i6++) {
                                    Measurable measurable4 = (Measurable) list.get(i6);
                                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable4), "indicator")) {
                                        return NavigationItemKt.m12281k(measureScope, placeableMo19637f1, placeableMo19637f0, placeableMo19637f2, measurable4.mo19637f0(ConstraintsKt.m23536g(jM23510d, Constraints.INSTANCE.m23527c(iD, iMax))), j3, this.startIconToLabelHorizontalPadding);
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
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
    public int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) list.get(i4);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l(intrinsicMeasurable), "icon")) {
                int iMo19633I = intrinsicMeasurable.mo19633I(i3);
                int size2 = list.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) list.get(i5);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l(intrinsicMeasurable2), "label")) {
                        return Math.max(iMo19633I, intrinsicMeasurable2.mo19633I(i3)) + intrinsicMeasureScope.mo4391b1(C1840Dp.m23553h(this.indicatorVerticalPadding * 2));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: g */
    public int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) list.get(i4);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l(intrinsicMeasurable), "icon")) {
                int iMo19636c0 = intrinsicMeasurable.mo19636c0(i3);
                int size2 = list.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) list.get(i5);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l(intrinsicMeasurable2), "label")) {
                        return iMo19636c0 + intrinsicMeasurable2.mo19636c0(i3) + intrinsicMeasureScope.mo4391b1(C1840Dp.m23553h(C1840Dp.m23553h(this.indicatorHorizontalPadding * 2) + this.startIconToLabelHorizontalPadding));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
