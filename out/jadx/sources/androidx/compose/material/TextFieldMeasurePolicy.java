package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0011\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0015\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001c\u001a\u00020\u001b*\u00020\u00172\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ)\u0010!\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u001fJ)\u0010\"\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m150671d2 = {"Landroidx/compose/material/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/PaddingValues;", "paddingValues", "<init>", "(ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "j", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "width", "i", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "c", "Z", "F", "Landroidx/compose/foundation/layout/PaddingValues;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class TextFieldMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float animationProgress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PaddingValues paddingValues;

    public TextFieldMeasurePolicy(boolean z2, float f3, PaddingValues paddingValues) {
        this.singleLine = z2;
        this.animationProgress = f3;
        this.paddingValues = paddingValues;
    }

    /* JADX INFO: renamed from: i */
    private final int m10447i(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3, Function2 function2) {
        Object obj;
        Object obj2;
        int iM10435s;
        int iIntValue;
        Object obj3;
        int iIntValue2;
        Object obj4;
        int size = list.size();
        int i4 = 0;
        while (true) {
            obj = null;
            if (i4 >= size) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj2), "Leading")) {
                break;
            }
            i4++;
        }
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj2;
        if (intrinsicMeasurable != null) {
            iM10435s = TextFieldKt.m10435s(i3, intrinsicMeasurable.mo19636c0(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i3))).intValue();
        } else {
            iM10435s = i3;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i5);
            if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj3), "Trailing")) {
                break;
            }
            i5++;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj3;
        if (intrinsicMeasurable2 != null) {
            iM10435s = TextFieldKt.m10435s(iM10435s, intrinsicMeasurable2.mo19636c0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i3))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i6);
            if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj4), "Label")) {
                break;
            }
            i6++;
        }
        Object obj5 = (IntrinsicMeasurable) obj4;
        int iIntValue3 = obj5 != null ? ((Number) function2.invoke(obj5, Integer.valueOf(iM10435s))).intValue() : 0;
        int size4 = list.size();
        for (int i7 = 0; i7 < size4; i7++) {
            Object obj6 = list.get(i7);
            if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj6), "TextField")) {
                int iIntValue4 = ((Number) function2.invoke(obj6, Integer.valueOf(iM10435s))).intValue();
                int size5 = list.size();
                for (int i8 = 0; i8 < size5; i8++) {
                    Object obj7 = list.get(i8);
                    if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj7), "Hint")) {
                        obj = obj7;
                        break;
                    }
                }
                Object obj8 = (IntrinsicMeasurable) obj;
                return TextFieldKt.m10427k(iIntValue4, iIntValue3 > 0, iIntValue3, iIntValue, iIntValue2, obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iM10435s))).intValue() : 0, TextFieldImplKt.m10401h(), intrinsicMeasureScope.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: j */
    private final int m10448j(List measurables, int height, Function2 intrinsicMeasurer) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int size = measurables.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj5 = measurables.get(i3);
            if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj5), "TextField")) {
                int iIntValue = ((Number) intrinsicMeasurer.invoke(obj5, Integer.valueOf(height))).intValue();
                int size2 = measurables.size();
                int i4 = 0;
                while (true) {
                    obj = null;
                    if (i4 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = measurables.get(i4);
                    if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj2), "Label")) {
                        break;
                    }
                    i4++;
                }
                IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj2;
                int iIntValue2 = intrinsicMeasurable != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable, Integer.valueOf(height))).intValue() : 0;
                int size3 = measurables.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = measurables.get(i5);
                    if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj3), "Trailing")) {
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj3;
                int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable2, Integer.valueOf(height))).intValue() : 0;
                int size4 = measurables.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = measurables.get(i6);
                    if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj4), "Leading")) {
                        break;
                    }
                    i6++;
                }
                IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable3, Integer.valueOf(height))).intValue() : 0;
                int size5 = measurables.size();
                for (int i7 = 0; i7 < size5; i7++) {
                    Object obj6 = measurables.get(i7);
                    if (Intrinsics.m151739e(TextFieldImplKt.m10399f((IntrinsicMeasurable) obj6), "Hint")) {
                        obj = obj6;
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj;
                return TextFieldKt.m10428l(iIntValue4, iIntValue3, iIntValue, iIntValue2, intrinsicMeasurable4 != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable4, Integer.valueOf(height))).intValue() : 0, TextFieldImplKt.m10401h());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo2693a(final MeasureScope measureScope, List list, long j3) {
        Object obj;
        Object obj2;
        Object obj3;
        int iMo19640g0;
        Object obj4;
        List list2 = list;
        final int iMo4391b1 = measureScope.mo4391b1(this.paddingValues.getTop());
        int iMo4391b2 = measureScope.mo4391b1(this.paddingValues.getBottom());
        final int iMo4391b3 = measureScope.mo4391b1(TextFieldKt.m10432p());
        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i3);
            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj), "Leading")) {
                break;
            }
            i3++;
        }
        Measurable measurable = (Measurable) obj;
        Placeable placeableMo19637f0 = measurable != null ? measurable.mo19637f0(jM23510d) : null;
        int iM10403j = TextFieldImplKt.m10403j(placeableMo19637f0);
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i4);
            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj2), "Trailing")) {
                break;
            }
            i4++;
        }
        Measurable measurable2 = (Measurable) obj2;
        Placeable placeableMo19637f1 = measurable2 != null ? measurable2.mo19637f0(ConstraintsKt.m23545p(jM23510d, -iM10403j, 0, 2, null)) : null;
        int i5 = -iMo4391b2;
        int i6 = -(iM10403j + TextFieldImplKt.m10403j(placeableMo19637f1));
        long jM23544o = ConstraintsKt.m23544o(jM23510d, i6, i5);
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i7);
            int i8 = size3;
            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj3), "Label")) {
                break;
            }
            i7++;
            size3 = i8;
        }
        Measurable measurable3 = (Measurable) obj3;
        Placeable placeableMo19637f2 = measurable3 != null ? measurable3.mo19637f0(jM23544o) : null;
        if (placeableMo19637f2 != null) {
            iMo19640g0 = placeableMo19637f2.mo19640g0(AlignmentLineKt.m19573b());
            if (iMo19640g0 == Integer.MIN_VALUE) {
                iMo19640g0 = placeableMo19637f2.getHeight();
            }
        } else {
            iMo19640g0 = 0;
        }
        final int iMax = Math.max(iMo19640g0, iMo4391b1);
        long jM23544o2 = ConstraintsKt.m23544o(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null), i6, placeableMo19637f2 != null ? (i5 - iMo4391b3) - iMax : (-iMo4391b1) - iMo4391b2);
        int size4 = list.size();
        int i9 = 0;
        while (i9 < size4) {
            Measurable measurable4 = (Measurable) list2.get(i9);
            int i10 = size4;
            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable4), "TextField")) {
                final Placeable placeableMo19637f3 = measurable4.mo19637f0(jM23544o2);
                long jM23510d2 = Constraints.m23510d(jM23544o2, 0, 0, 0, 0, 14, null);
                int size5 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size5) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list2.get(i11);
                    int i12 = size5;
                    if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj4), "Hint")) {
                        break;
                    }
                    i11++;
                    list2 = list;
                    size5 = i12;
                }
                Measurable measurable5 = (Measurable) obj4;
                Placeable placeableMo19637f4 = measurable5 != null ? measurable5.mo19637f0(jM23510d2) : null;
                final int iM10428l = TextFieldKt.m10428l(TextFieldImplKt.m10403j(placeableMo19637f0), TextFieldImplKt.m10403j(placeableMo19637f1), placeableMo19637f3.getWidth(), TextFieldImplKt.m10403j(placeableMo19637f2), TextFieldImplKt.m10403j(placeableMo19637f4), j3);
                final int iM10427k = TextFieldKt.m10427k(placeableMo19637f3.getHeight(), placeableMo19637f2 != null, iMax, TextFieldImplKt.m10402i(placeableMo19637f0), TextFieldImplKt.m10402i(placeableMo19637f1), TextFieldImplKt.m10402i(placeableMo19637f4), j3, measureScope.getDensity(), this.paddingValues);
                final Placeable placeable = placeableMo19637f2;
                final int i13 = iMo19640g0;
                final Placeable placeable2 = placeableMo19637f4;
                final Placeable placeable3 = placeableMo19637f0;
                final Placeable placeable4 = placeableMo19637f1;
                return AbstractC1627e.m19872b(measureScope, iM10428l, iM10427k, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$measure$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10451b(Placeable.PlacementScope placementScope) {
                        if (placeable == null) {
                            TextFieldKt.m10434r(placementScope, iM10428l, iM10427k, placeableMo19637f3, placeable2, placeable3, placeable4, this.singleLine, measureScope.getDensity(), this.paddingValues);
                        } else {
                            TextFieldKt.m10433q(placementScope, iM10428l, iM10427k, placeableMo19637f3, placeable, placeable2, placeable3, placeable4, this.singleLine, RangesKt.m151903d(iMo4391b1 - i13, 0), iMax + iMo4391b3, this.animationProgress, measureScope.getDensity());
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                        m10451b((Placeable.PlacementScope) obj5);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }
            i9++;
            list2 = list;
            size4 = i10;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: b */
    public int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m10447i(intrinsicMeasureScope, list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$minIntrinsicHeight$1
            /* JADX INFO: renamed from: b */
            public final Integer m10452b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19634W(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m10452b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: c */
    public int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m10448j(list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$minIntrinsicWidth$1
            /* JADX INFO: renamed from: b */
            public final Integer m10453b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19635a0(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m10453b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: d */
    public int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m10447i(intrinsicMeasureScope, list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$maxIntrinsicHeight$1
            /* JADX INFO: renamed from: b */
            public final Integer m10449b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19633I(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m10449b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: g */
    public int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m10448j(list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$maxIntrinsicWidth$1
            /* JADX INFO: renamed from: b */
            public final Integer m10450b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19636c0(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m10450b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }
}
