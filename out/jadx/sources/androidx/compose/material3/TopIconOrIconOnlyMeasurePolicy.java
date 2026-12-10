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
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0015\u001a\u00020\u0014*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\t\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b(\u0010'R\u001d\u0010\n\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u001d\u0010\u000b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, m150671d2 = {"Landroidx/compose/material3/TopIconOrIconOnlyMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "hasLabel", "Lkotlin/Function0;", "", "animationProgress", "Landroidx/compose/ui/unit/Dp;", "indicatorHorizontalPadding", "indicatorVerticalPadding", "indicatorToLabelVerticalPadding", "topIconItemVerticalPadding", "<init>", "(ZLkotlin/jvm/functions/Function0;FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "Z", "getHasLabel", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getAnimationProgress", "()Lkotlin/jvm/functions/Function0;", "c", "F", "getIndicatorHorizontalPadding-D9Ej5fM", "()F", "getIndicatorVerticalPadding-D9Ej5fM", "e", "getIndicatorToLabelVerticalPadding-D9Ej5fM", "f", "getTopIconItemVerticalPadding-D9Ej5fM", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class TopIconOrIconOnlyMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean hasLabel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 animationProgress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float indicatorHorizontalPadding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float indicatorVerticalPadding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float indicatorToLabelVerticalPadding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float topIconItemVerticalPadding;

    private TopIconOrIconOnlyMeasurePolicy(boolean z2, Function0 function0, float f3, float f4, float f5, float f6) {
        this.hasLabel = z2;
        this.animationProgress = function0;
        this.indicatorHorizontalPadding = f3;
        this.indicatorVerticalPadding = f4;
        this.indicatorToLabelVerticalPadding = f5;
        this.topIconItemVerticalPadding = f6;
    }

    public /* synthetic */ TopIconOrIconOnlyMeasurePolicy(boolean z2, Function0 function0, float f3, float f4, float f5, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, function0, f3, f4, f5, f6);
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
        float fFloatValue = ((Number) this.animationProgress.invoke()).floatValue();
        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Measurable measurable = (Measurable) list.get(i3);
            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "icon")) {
                float f3 = 2;
                Placeable placeableMo19637f0 = measurable.mo19637f0(ConstraintsKt.m23544o(jM23510d, -measureScope.mo4391b1(C1840Dp.m23553h(this.indicatorHorizontalPadding * f3)), -measureScope.mo4391b1(C1840Dp.m23553h(this.indicatorVerticalPadding * f3))));
                int width = placeableMo19637f0.getWidth() + measureScope.mo4391b1(C1840Dp.m23553h(this.indicatorHorizontalPadding * f3));
                int height = placeableMo19637f0.getHeight() + measureScope.mo4391b1(C1840Dp.m23553h(this.indicatorVerticalPadding * f3));
                int iD = MathKt.m151831d(width * fFloatValue);
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Measurable measurable2 = (Measurable) list.get(i4);
                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), "indicatorRipple")) {
                        Placeable placeableMo19637f1 = measurable2.mo19637f0(ConstraintsKt.m23536g(jM23510d, Constraints.INSTANCE.m23527c(width, height)));
                        int size3 = list.size();
                        for (int i5 = 0; i5 < size3; i5++) {
                            Measurable measurable3 = (Measurable) list.get(i5);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable3), "indicator")) {
                                Placeable placeableMo19637f2 = measurable3.mo19637f0(ConstraintsKt.m23536g(jM23510d, Constraints.INSTANCE.m23527c(iD, height)));
                                if (!this.hasLabel) {
                                    return NavigationItemKt.m12280j(measureScope, placeableMo19637f0, placeableMo19637f1, placeableMo19637f2, j3);
                                }
                                int size4 = list.size();
                                for (int i6 = 0; i6 < size4; i6++) {
                                    Measurable measurable4 = (Measurable) list.get(i6);
                                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable4), "label")) {
                                        return NavigationItemKt.m12282l(measureScope, measurable4.mo19637f0(ConstraintsKt.m23545p(jM23510d, 0, -(placeableMo19637f2.getHeight() + measureScope.mo4391b1(this.indicatorToLabelVerticalPadding)), 1, null)), placeableMo19637f0, placeableMo19637f1, placeableMo19637f2, j3, this.indicatorToLabelVerticalPadding, this.indicatorVerticalPadding, this.topIconItemVerticalPadding);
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
        Object obj;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) list.get(i4);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l(intrinsicMeasurable), "icon")) {
                int iMo19633I = intrinsicMeasurable.mo19633I(i3);
                int size2 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i5);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj), "label")) {
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj;
                int iMo19633I2 = intrinsicMeasurable2 != null ? intrinsicMeasurable2.mo19633I(i3) : 0;
                float f3 = 2;
                return iMo19633I + iMo19633I2 + intrinsicMeasureScope.mo4391b1(C1840Dp.m23553h(C1840Dp.m23553h(C1840Dp.m23553h(this.topIconItemVerticalPadding * f3) + C1840Dp.m23553h(this.indicatorVerticalPadding * f3)) + this.indicatorToLabelVerticalPadding));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: g */
    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i3);
    }
}
