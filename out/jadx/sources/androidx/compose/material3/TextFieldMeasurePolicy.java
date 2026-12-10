package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0011\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0015\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001c\u001a\u00020\u001b*\u00020\u00172\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ)\u0010!\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u001fJ)\u0010\"\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m150671d2 = {"Landroidx/compose/material3/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/PaddingValues;", "paddingValues", "<init>", "(ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "j", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "width", "i", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "c", "Z", "F", "Landroidx/compose/foundation/layout/PaddingValues;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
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
    private final int m13170i(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3, Function2 function2) {
        Object obj;
        int iM13158p;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i4;
        Object obj5;
        int iIntValue3;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj), "Leading")) {
                break;
            }
            i5++;
        }
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj;
        if (intrinsicMeasurable != null) {
            iM13158p = TextFieldKt.m13158p(i3, intrinsicMeasurable.mo19636c0(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i3))).intValue();
        } else {
            iM13158p = i3;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj2;
        if (intrinsicMeasurable2 != null) {
            iM13158p = TextFieldKt.m13158p(iM13158p, intrinsicMeasurable2.mo19636c0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i3))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (IntrinsicMeasurable) obj3;
        int iIntValue4 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iM13158p))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
        if (intrinsicMeasurable3 != null) {
            int iIntValue5 = ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(iM13158p))).intValue();
            iM13158p = TextFieldKt.m13158p(iM13158p, intrinsicMeasurable3.mo19636c0(Integer.MAX_VALUE));
            i4 = iIntValue5;
        } else {
            i4 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
        if (intrinsicMeasurable4 != null) {
            iIntValue3 = ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(iM13158p))).intValue();
            iM13158p = TextFieldKt.m13158p(iM13158p, intrinsicMeasurable4.mo19636c0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size6 = list.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iM13158p))).intValue();
                int size7 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (IntrinsicMeasurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iM13158p))).intValue() : 0;
                int size8 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i12);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj7), "Supporting")) {
                        break;
                    }
                    i12++;
                }
                Object obj11 = (IntrinsicMeasurable) obj7;
                return TextFieldKt.m13151i(iIntValue6, iIntValue4, iIntValue, iIntValue2, i4, iIntValue3, iIntValue7, obj11 != null ? ((Number) function2.invoke(obj11, Integer.valueOf(i3))).intValue() : 0, this.animationProgress, TextFieldImplKt.m13876s(), intrinsicMeasureScope.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: j */
    private final int m13171j(List measurables, int height, Function2 intrinsicMeasurer) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = measurables.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj7 = measurables.get(i3);
            if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj7), "TextField")) {
                int iIntValue = ((Number) intrinsicMeasurer.invoke(obj7, Integer.valueOf(height))).intValue();
                int size2 = measurables.size();
                int i4 = 0;
                while (true) {
                    obj = null;
                    if (i4 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = measurables.get(i4);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj2), "Label")) {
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
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj3), "Trailing")) {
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
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj4), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable3, Integer.valueOf(height))).intValue() : 0;
                int size5 = measurables.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = measurables.get(i7);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj5), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
                int iIntValue5 = intrinsicMeasurable4 != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable4, Integer.valueOf(height))).intValue() : 0;
                int size6 = measurables.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = measurables.get(i8);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj6), "Leading")) {
                        break;
                    }
                    i8++;
                }
                IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) obj6;
                int iIntValue6 = intrinsicMeasurable5 != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable5, Integer.valueOf(height))).intValue() : 0;
                int size7 = measurables.size();
                for (int i9 = 0; i9 < size7; i9++) {
                    Object obj8 = measurables.get(i9);
                    if (Intrinsics.m151739e(TextFieldImplKt.m13869l((IntrinsicMeasurable) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable6 = (IntrinsicMeasurable) obj;
                return TextFieldKt.m13152j(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, intrinsicMeasurable6 != null ? ((Number) intrinsicMeasurer.invoke(intrinsicMeasurable6, Integer.valueOf(height))).intValue() : 0, TextFieldImplKt.m13876s());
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
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        List list2 = list;
        final int iMo4391b1 = measureScope.mo4391b1(this.paddingValues.getTop());
        int iMo4391b2 = measureScope.mo4391b1(this.paddingValues.getBottom());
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
        final Placeable placeableMo19637f0 = measurable != null ? measurable.mo19637f0(jM23510d) : null;
        int iM13879v = TextFieldImplKt.m13879v(placeableMo19637f0);
        int iMax = Math.max(0, TextFieldImplKt.m13877t(placeableMo19637f0));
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
        Placeable placeableMo19637f1 = measurable2 != null ? measurable2.mo19637f0(ConstraintsKt.m23545p(jM23510d, -iM13879v, 0, 2, null)) : null;
        int iM13879v2 = iM13879v + TextFieldImplKt.m13879v(placeableMo19637f1);
        int iMax2 = Math.max(iMax, TextFieldImplKt.m13877t(placeableMo19637f1));
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i5);
            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj3), "Prefix")) {
                break;
            }
            i5++;
        }
        Measurable measurable3 = (Measurable) obj3;
        final Placeable placeableMo19637f2 = measurable3 != null ? measurable3.mo19637f0(ConstraintsKt.m23545p(jM23510d, -iM13879v2, 0, 2, null)) : null;
        int iM13879v3 = iM13879v2 + TextFieldImplKt.m13879v(placeableMo19637f2);
        int iMax3 = Math.max(iMax2, TextFieldImplKt.m13877t(placeableMo19637f2));
        int size4 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i6);
            int i7 = size4;
            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj4), "Suffix")) {
                break;
            }
            i6++;
            size4 = i7;
        }
        Measurable measurable4 = (Measurable) obj4;
        Placeable placeableMo19637f3 = measurable4 != null ? measurable4.mo19637f0(ConstraintsKt.m23545p(jM23510d, -iM13879v3, 0, 2, null)) : null;
        int iM13879v4 = iM13879v3 + TextFieldImplKt.m13879v(placeableMo19637f3);
        int iMax4 = Math.max(iMax3, TextFieldImplKt.m13877t(placeableMo19637f3));
        int i8 = -iM13879v4;
        long jM23544o = ConstraintsKt.m23544o(jM23510d, i8, -iMo4391b2);
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            Object obj8 = list2.get(i9);
            int i10 = size5;
            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj8), "Label")) {
                obj5 = obj8;
                break;
            }
            i9++;
            size5 = i10;
        }
        Measurable measurable5 = (Measurable) obj5;
        Placeable placeableMo19637f4 = measurable5 != null ? measurable5.mo19637f0(jM23544o) : null;
        int size6 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i11);
            int i12 = size6;
            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj6), "Supporting")) {
                break;
            }
            i11++;
            size6 = i12;
        }
        Measurable measurable6 = (Measurable) obj6;
        int iMo19634W = measurable6 != null ? measurable6.mo19634W(Constraints.m23520n(j3)) : 0;
        int iM13877t = TextFieldImplKt.m13877t(placeableMo19637f4) + iMo4391b1;
        long jM23544o2 = ConstraintsKt.m23544o(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null), i8, ((-iM13877t) - iMo4391b2) - iMo19634W);
        int size7 = list.size();
        int i13 = 0;
        while (i13 < size7) {
            int i14 = size7;
            Measurable measurable7 = (Measurable) list2.get(i13);
            int i15 = i13;
            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable7), "TextField")) {
                final Placeable placeableMo19637f5 = measurable7.mo19637f0(jM23544o2);
                long jM23510d2 = Constraints.m23510d(jM23544o2, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i16);
                    int i17 = size8;
                    if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj7), "Hint")) {
                        break;
                    }
                    i16++;
                    list2 = list;
                    size8 = i17;
                }
                Measurable measurable8 = (Measurable) obj7;
                Placeable placeableMo19637f6 = measurable8 != null ? measurable8.mo19637f0(jM23510d2) : null;
                int iMax5 = Math.max(iMax4, Math.max(TextFieldImplKt.m13877t(placeableMo19637f5), TextFieldImplKt.m13877t(placeableMo19637f6)) + iM13877t + iMo4391b2);
                final int iM13152j = TextFieldKt.m13152j(TextFieldImplKt.m13879v(placeableMo19637f0), TextFieldImplKt.m13879v(placeableMo19637f1), TextFieldImplKt.m13879v(placeableMo19637f2), TextFieldImplKt.m13879v(placeableMo19637f3), placeableMo19637f5.getWidth(), TextFieldImplKt.m13879v(placeableMo19637f4), TextFieldImplKt.m13879v(placeableMo19637f6), j3);
                Placeable placeableMo19637f7 = measurable6 != null ? measurable6.mo19637f0(Constraints.m23510d(ConstraintsKt.m23545p(jM23510d, 0, -iMax5, 1, null), 0, iM13152j, 0, 0, 9, null)) : null;
                int iM13877t2 = TextFieldImplKt.m13877t(placeableMo19637f7);
                final int iM13151i = TextFieldKt.m13151i(placeableMo19637f5.getHeight(), TextFieldImplKt.m13877t(placeableMo19637f4), TextFieldImplKt.m13877t(placeableMo19637f0), TextFieldImplKt.m13877t(placeableMo19637f1), TextFieldImplKt.m13877t(placeableMo19637f2), TextFieldImplKt.m13877t(placeableMo19637f3), TextFieldImplKt.m13877t(placeableMo19637f6), TextFieldImplKt.m13877t(placeableMo19637f7), this.animationProgress, j3, measureScope.getDensity(), this.paddingValues);
                int i18 = iM13151i - iM13877t2;
                int size9 = list.size();
                for (int i19 = 0; i19 < size9; i19++) {
                    Measurable measurable9 = (Measurable) list.get(i19);
                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable9), "Container")) {
                        final Placeable placeableMo19637f8 = measurable9.mo19637f0(ConstraintsKt.m23530a(iM13152j != Integer.MAX_VALUE ? iM13152j : 0, iM13152j, i18 != Integer.MAX_VALUE ? i18 : 0, i18));
                        final Placeable placeable = placeableMo19637f4;
                        final Placeable placeable2 = placeableMo19637f6;
                        final Placeable placeable3 = placeableMo19637f1;
                        final Placeable placeable4 = placeableMo19637f3;
                        final Placeable placeable5 = placeableMo19637f7;
                        return AbstractC1627e.m19872b(measureScope, iM13152j, iM13151i, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$measure$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13174b(Placeable.PlacementScope placementScope) {
                                Placeable placeable6 = placeable;
                                if (placeable6 == null) {
                                    TextFieldKt.m13156n(placementScope, iM13152j, iM13151i, placeableMo19637f5, placeable2, placeableMo19637f0, placeable3, placeableMo19637f2, placeable4, placeableMo19637f8, placeable5, this.singleLine, measureScope.getDensity(), this.paddingValues);
                                    return;
                                }
                                int i20 = iM13152j;
                                int i21 = iM13151i;
                                Placeable placeable7 = placeableMo19637f5;
                                Placeable placeable8 = placeable2;
                                Placeable placeable9 = placeableMo19637f0;
                                Placeable placeable10 = placeable3;
                                Placeable placeable11 = placeableMo19637f2;
                                Placeable placeable12 = placeable4;
                                Placeable placeable13 = placeableMo19637f8;
                                Placeable placeable14 = placeable5;
                                boolean z2 = this.singleLine;
                                int i22 = iMo4391b1;
                                TextFieldKt.m13155m(placementScope, i20, i21, placeable7, placeable6, placeable8, placeable9, placeable10, placeable11, placeable12, placeable13, placeable14, z2, i22, placeable.getHeight() + i22, this.animationProgress, measureScope.getDensity());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj9) {
                                m13174b((Placeable.PlacementScope) obj9);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i13 = i15 + 1;
            size7 = i14;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: b */
    public int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m13170i(intrinsicMeasureScope, list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicHeight$1
            /* JADX INFO: renamed from: b */
            public final Integer m13175b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19634W(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m13175b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: c */
    public int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m13171j(list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicWidth$1
            /* JADX INFO: renamed from: b */
            public final Integer m13176b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19635a0(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m13176b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: d */
    public int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m13170i(intrinsicMeasureScope, list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicHeight$1
            /* JADX INFO: renamed from: b */
            public final Integer m13172b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19633I(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m13172b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: g */
    public int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m13171j(list, i3, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicWidth$1
            /* JADX INFO: renamed from: b */
            public final Integer m13173b(IntrinsicMeasurable intrinsicMeasurable, int i4) {
                return Integer.valueOf(intrinsicMeasurable.mo19636c0(i4));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m13173b((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
            }
        });
    }
}
