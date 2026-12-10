package androidx.compose.foundation.text;

import androidx.compose.p005ui.geometry.Rect;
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
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import com.json.C13633jo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ,\u0010\u0010\u001a\u00020\u000f*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R$\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/foundation/text/TextMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "", "Landroidx/compose/ui/geometry/Rect;", C13633jo.f100854c, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class TextMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 shouldMeasureLinks;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 placements;

    public TextMeasurePolicy(Function0 function0, Function0 function1) {
        this.shouldMeasureLinks = function0;
        this.placements = function1;
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (!(((Measurable) obj).getParentData() instanceof TextRangeLayoutModifier)) {
                arrayList.add(obj);
            }
        }
        List list2 = (List) this.placements.invoke();
        final ArrayList arrayList2 = null;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                Rect rect = (Rect) list2.get(i4);
                Pair pair = rect != null ? new Pair(((Measurable) arrayList.get(i4)).mo19637f0(ConstraintsKt.m23531b(0, (int) Math.floor(rect.m17503v()), 0, (int) Math.floor(rect.m17495n()), 5, null)), IntOffset.m23595b(IntOffsetKt.m23610a(Math.round(rect.m17496o()), Math.round(rect.m17499r())))) : null;
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list.size();
        for (int i5 = 0; i5 < size3; i5++) {
            Object obj2 = list.get(i5);
            if (((Measurable) obj2).getParentData() instanceof TextRangeLayoutModifier) {
                arrayList4.add(obj2);
            }
        }
        final List listM6972m = BasicTextKt.m6972m(arrayList4, this.shouldMeasureLinks);
        return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), Constraints.m23517k(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.TextMeasurePolicy$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7384b(Placeable.PlacementScope placementScope) {
                List list3 = arrayList2;
                if (list3 != null) {
                    int size4 = list3.size();
                    for (int i6 = 0; i6 < size4; i6++) {
                        Pair pair2 = (Pair) list3.get(i6);
                        Placeable.PlacementScope.m19799k(placementScope, (Placeable) pair2.getFirst(), ((IntOffset) pair2.getSecond()).getPackedValue(), 0.0f, 2, null);
                    }
                }
                List list4 = listM6972m;
                if (list4 != null) {
                    int size5 = list4.size();
                    for (int i7 = 0; i7 < size5; i7++) {
                        Pair pair3 = (Pair) list4.get(i7);
                        Placeable placeable = (Placeable) pair3.getFirst();
                        Function0 function0 = (Function0) pair3.getSecond();
                        Placeable.PlacementScope.m19799k(placementScope, placeable, function0 != null ? ((IntOffset) function0.invoke()).getPackedValue() : IntOffset.INSTANCE.m23609a(), 0.0f, 2, null);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                m7384b((Placeable.PlacementScope) obj3);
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
