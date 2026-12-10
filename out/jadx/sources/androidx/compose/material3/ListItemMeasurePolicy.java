package androidx.compose.material3;

import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.MultiContentMeasurePolicy;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u000f\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\t\u001a\u00020\b2,\u0010\u000e\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J]\u0010\u0012\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0011\u001a\u00020\b2,\u0010\u000e\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J2\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00050\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001c\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ/\u0010\u001d\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ/\u0010\u001e\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/material3/ListItemMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "<init>", "()V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "measurables", "", "height", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "intrinsicMeasure", "f", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "width", "e", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class ListItemMeasurePolicy implements MultiContentMeasurePolicy {
    /* JADX INFO: renamed from: e */
    private final int m11985e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3, Function2 function2) {
        int iIntValue;
        int iIntValue2;
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        List list4 = (List) list.get(2);
        List list5 = (List) list.get(3);
        List list6 = (List) list.get(4);
        int iM11972t = ListItemKt.m11972t(i3, intrinsicMeasureScope.mo4391b1(C1840Dp.m23553h(ListItemKt.m11968p() + ListItemKt.m11967o())));
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt.m151152w0(list5);
        if (intrinsicMeasurable != null) {
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(iM11972t))).intValue();
            iM11972t = ListItemKt.m11972t(iM11972t, intrinsicMeasurable.mo19636c0(Integer.MAX_VALUE));
        } else {
            iIntValue = 0;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt.m151152w0(list6);
        if (intrinsicMeasurable2 != null) {
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(iM11972t))).intValue();
            iM11972t = ListItemKt.m11972t(iM11972t, intrinsicMeasurable2.mo19636c0(Integer.MAX_VALUE));
        } else {
            iIntValue2 = 0;
        }
        Object obj = (IntrinsicMeasurable) CollectionsKt.m151152w0(list3);
        int iIntValue3 = obj != null ? ((Number) function2.invoke(obj, Integer.valueOf(iM11972t))).intValue() : 0;
        Object obj2 = (IntrinsicMeasurable) CollectionsKt.m151152w0(list4);
        int iIntValue4 = obj2 != null ? ((Number) function2.invoke(obj2, Integer.valueOf(iM11972t))).intValue() : 0;
        int iM12005d = ListItemType.INSTANCE.m12005d(iIntValue3 > 0, iIntValue4 > 0, ListItemKt.m11970r(intrinsicMeasureScope, iIntValue4));
        Object obj3 = (IntrinsicMeasurable) CollectionsKt.m151152w0(list2);
        return ListItemKt.m11964l(intrinsicMeasureScope, iIntValue, iIntValue2, obj3 != null ? ((Number) function2.invoke(obj3, Integer.valueOf(i3))).intValue() : 0, iIntValue3, iIntValue4, iM12005d, intrinsicMeasureScope.mo4391b1(C1840Dp.m23553h(ListItemKt.m11973u(iM12005d) * 2)), ConstraintsKt.m23531b(0, 0, 0, 0, 15, null));
    }

    /* JADX INFO: renamed from: f */
    private final int m11986f(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3, Function2 function2) {
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        List list4 = (List) list.get(2);
        List list5 = (List) list.get(3);
        List list6 = (List) list.get(4);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt.m151152w0(list5);
        int iIntValue = intrinsicMeasurable != null ? ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i3))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt.m151152w0(list6);
        int iIntValue2 = intrinsicMeasurable2 != null ? ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i3))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) CollectionsKt.m151152w0(list2);
        int iIntValue3 = intrinsicMeasurable3 != null ? ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(i3))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) CollectionsKt.m151152w0(list3);
        int iIntValue4 = intrinsicMeasurable4 != null ? ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(i3))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) CollectionsKt.m151152w0(list4);
        return ListItemKt.m11965m(intrinsicMeasureScope, iIntValue, iIntValue2, iIntValue3, iIntValue4, intrinsicMeasurable5 != null ? ((Number) function2.invoke(intrinsicMeasurable5, Integer.valueOf(i3))).intValue() : 0, intrinsicMeasureScope.mo4391b1(C1840Dp.m23553h(ListItemKt.m11968p() + ListItemKt.m11967o())), ConstraintsKt.m23531b(0, 0, 0, 0, 15, null));
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo5263a(MeasureScope measureScope, List list, long j3) {
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        List list4 = (List) list.get(2);
        List list5 = (List) list.get(3);
        List list6 = (List) list.get(4);
        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
        float fM11968p = ListItemKt.m11968p();
        float fM11967o = ListItemKt.m11967o();
        int iMo4391b1 = measureScope.mo4391b1(C1840Dp.m23553h(fM11968p + fM11967o));
        Measurable measurable = (Measurable) CollectionsKt.m151152w0(list5);
        int iMo19635a0 = measurable != null ? measurable.mo19635a0(Constraints.m23517k(j3)) : 0;
        Measurable measurable2 = (Measurable) CollectionsKt.m151152w0(list6);
        int iM11972t = ListItemKt.m11972t(Constraints.m23518l(jM23510d), iMo19635a0 + (measurable2 != null ? measurable2.mo19635a0(Constraints.m23517k(j3)) : 0) + iMo4391b1);
        Measurable measurable3 = (Measurable) CollectionsKt.m151152w0(list4);
        boolean zM11970r = ListItemKt.m11970r(measureScope, measurable3 != null ? measurable3.mo19634W(iM11972t) : 0);
        ListItemType.Companion companion = ListItemType.INSTANCE;
        float f3 = 2;
        long jM23544o = ConstraintsKt.m23544o(jM23510d, -iMo4391b1, -measureScope.mo4391b1(C1840Dp.m23553h(ListItemKt.m11973u(companion.m12005d(CollectionsKt.m151152w0(list3) != null, CollectionsKt.m151152w0(list4) != null, zM11970r)) * f3)));
        Measurable measurable4 = (Measurable) CollectionsKt.m151152w0(list5);
        Placeable placeableMo19637f0 = measurable4 != null ? measurable4.mo19637f0(jM23544o) : null;
        int iM13879v = TextFieldImplKt.m13879v(placeableMo19637f0);
        Measurable measurable5 = (Measurable) CollectionsKt.m151152w0(list6);
        Placeable placeableMo19637f1 = measurable5 != null ? measurable5.mo19637f0(ConstraintsKt.m23545p(jM23544o, -iM13879v, 0, 2, null)) : null;
        int iM13879v2 = iM13879v + TextFieldImplKt.m13879v(placeableMo19637f1);
        Measurable measurable6 = (Measurable) CollectionsKt.m151152w0(list2);
        Placeable placeableMo19637f2 = measurable6 != null ? measurable6.mo19637f0(ConstraintsKt.m23545p(jM23544o, -iM13879v2, 0, 2, null)) : null;
        int iM13877t = TextFieldImplKt.m13877t(placeableMo19637f2);
        Measurable measurable7 = (Measurable) CollectionsKt.m151152w0(list4);
        Placeable placeableMo19637f3 = measurable7 != null ? measurable7.mo19637f0(ConstraintsKt.m23544o(jM23544o, -iM13879v2, -iM13877t)) : null;
        int iM13877t2 = iM13877t + TextFieldImplKt.m13877t(placeableMo19637f3);
        boolean z2 = (placeableMo19637f3 == null || placeableMo19637f3.mo19640g0(AlignmentLineKt.m19572a()) == placeableMo19637f3.mo19640g0(AlignmentLineKt.m19573b())) ? false : true;
        Measurable measurable8 = (Measurable) CollectionsKt.m151152w0(list3);
        Placeable placeableMo19637f4 = measurable8 != null ? measurable8.mo19637f0(ConstraintsKt.m23544o(jM23544o, -iM13879v2, -iM13877t2)) : null;
        int iM12005d = companion.m12005d(placeableMo19637f4 != null, placeableMo19637f3 != null, z2);
        float fM11973u = ListItemKt.m11973u(iM12005d);
        Placeable placeable = placeableMo19637f3;
        return ListItemKt.m11971s(measureScope, ListItemKt.m11965m(measureScope, TextFieldImplKt.m13879v(placeableMo19637f0), TextFieldImplKt.m13879v(placeableMo19637f1), TextFieldImplKt.m13879v(placeableMo19637f2), TextFieldImplKt.m13879v(placeableMo19637f4), TextFieldImplKt.m13879v(placeableMo19637f3), iMo4391b1, j3), ListItemKt.m11964l(measureScope, TextFieldImplKt.m13877t(placeableMo19637f0), TextFieldImplKt.m13877t(placeableMo19637f1), TextFieldImplKt.m13877t(placeableMo19637f2), TextFieldImplKt.m13877t(placeableMo19637f4), TextFieldImplKt.m13877t(placeable), iM12005d, measureScope.mo4391b1(C1840Dp.m23553h(f3 * fM11973u)), j3), placeableMo19637f0, placeableMo19637f1, placeableMo19637f2, placeableMo19637f4, placeable, ListItemType.m11997i(iM12005d, companion.m12003b()), measureScope.mo4391b1(fM11968p), measureScope.mo4391b1(fM11967o), measureScope.mo4391b1(fM11973u));
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: b */
    public int mo5264b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m11985e(intrinsicMeasureScope, list, i3, ListItemMeasurePolicy$minIntrinsicHeight$1.f18400b);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: c */
    public int mo5265c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m11986f(intrinsicMeasureScope, list, i3, ListItemMeasurePolicy$minIntrinsicWidth$1.f18401b);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: d */
    public int mo5266d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m11985e(intrinsicMeasureScope, list, i3, ListItemMeasurePolicy$maxIntrinsicHeight$1.f18398b);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: g */
    public int mo5267g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return m11986f(intrinsicMeasureScope, list, i3, ListItemMeasurePolicy$maxIntrinsicWidth$1.f18399b);
    }
}
