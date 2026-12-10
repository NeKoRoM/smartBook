package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.AbstractC1629g;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.MultiContentMeasurePolicy;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\r\u001a\u00020\f*\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R0\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/material3/SegmentedButtonContentMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/Animatable;", "e", "()Landroidx/compose/animation/core/Animatable;", "setAnimatable", "(Landroidx/compose/animation/core/Animatable;)V", "animatable", "c", "Ljava/lang/Integer;", "initialOffset", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SegmentedButtonContentMeasurePolicy implements MultiContentMeasurePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Animatable animatable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Integer initialOffset;

    public SegmentedButtonContentMeasurePolicy(CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo5263a(final MeasureScope measureScope, List list, long j3) {
        Object obj;
        Object obj2;
        Object obj3;
        List list2 = (List) list.get(0);
        int i3 = 1;
        List list3 = (List) list.get(1);
        final ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((Measurable) list2.get(i4)).mo19637f0(j3));
        }
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int width = ((Placeable) obj).getWidth();
            int iP = CollectionsKt.m151044p(arrayList);
            if (1 <= iP) {
                int i5 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i5);
                    int width2 = ((Placeable) obj4).getWidth();
                    if (width < width2) {
                        obj = obj4;
                        width = width2;
                    }
                    if (i5 == iP) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            obj = null;
        }
        Placeable placeable = (Placeable) obj;
        int width3 = placeable != null ? placeable.getWidth() : 0;
        final ArrayList arrayList2 = new ArrayList(list3.size());
        int size2 = list3.size();
        for (int i6 = 0; i6 < size2; i6++) {
            arrayList2.add(((Measurable) list3.get(i6)).mo19637f0(j3));
        }
        if (!arrayList2.isEmpty()) {
            obj2 = arrayList2.get(0);
            int width4 = ((Placeable) obj2).getWidth();
            int iP2 = CollectionsKt.m151044p(arrayList2);
            if (1 <= iP2) {
                int i7 = 1;
                while (true) {
                    Object obj5 = arrayList2.get(i7);
                    int width5 = ((Placeable) obj5).getWidth();
                    if (width4 < width5) {
                        obj2 = obj5;
                        width4 = width5;
                    }
                    if (i7 == iP2) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            obj2 = null;
        }
        Placeable placeable2 = (Placeable) obj2;
        Integer numValueOf = placeable2 != null ? Integer.valueOf(placeable2.getWidth()) : null;
        if (!arrayList2.isEmpty()) {
            obj3 = arrayList2.get(0);
            int height = ((Placeable) obj3).getHeight();
            int iP3 = CollectionsKt.m151044p(arrayList2);
            if (1 <= iP3) {
                while (true) {
                    Object obj6 = arrayList2.get(i3);
                    int height2 = ((Placeable) obj6).getHeight();
                    if (height < height2) {
                        obj3 = obj6;
                        height = height2;
                    }
                    if (i3 == iP3) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            obj3 = null;
        }
        Placeable placeable3 = (Placeable) obj3;
        int height3 = placeable3 != null ? placeable3.getHeight() : 0;
        SegmentedButtonDefaults segmentedButtonDefaults = SegmentedButtonDefaults.f20049a;
        int iMax = Math.max(measureScope.mo4391b1(segmentedButtonDefaults.m12629h()), width3) + measureScope.mo4391b1(SegmentedButtonKt.f20063a) + (numValueOf != null ? numValueOf.intValue() : 0);
        final int i8 = width3 == 0 ? (-(measureScope.mo4391b1(segmentedButtonDefaults.m12629h()) + measureScope.mo4391b1(SegmentedButtonKt.f20063a))) / 2 : 0;
        if (this.initialOffset == null) {
            this.initialOffset = Integer.valueOf(i8);
        } else {
            Animatable animatable = this.animatable;
            if (animatable == null) {
                Integer num = this.initialOffset;
                Intrinsics.m151741g(num);
                animatable = new Animatable(num, VectorConvertersKt.m3697j(IntCompanionObject.f175958a), null, null, 12, null);
                this.animatable = animatable;
            }
            if (((Number) animatable.m3190k()).intValue() != i8) {
                BuildersKt__Builders_commonKt.m158294d(this.scope, null, null, new SegmentedButtonContentMeasurePolicy$measure$1(animatable, i8, null), 3, null);
            }
        }
        final int i9 = height3;
        return AbstractC1627e.m19872b(measureScope, iMax, height3, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12621b(Placeable.PlacementScope placementScope) {
                List list4 = arrayList;
                int i10 = i9;
                int size3 = list4.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    Placeable placeable4 = (Placeable) list4.get(i11);
                    Placeable.PlacementScope.m19798i(placementScope, placeable4, 0, (i10 - placeable4.getHeight()) / 2, 0.0f, 4, null);
                }
                int iMo4391b1 = measureScope.mo4391b1(SegmentedButtonDefaults.f20049a.m12629h()) + measureScope.mo4391b1(SegmentedButtonKt.f20063a);
                Animatable animatable2 = this.getAnimatable();
                int iIntValue = iMo4391b1 + (animatable2 != null ? ((Number) animatable2.m3192m()).intValue() : i8);
                List list5 = arrayList2;
                int i12 = i9;
                int size4 = list5.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    Placeable placeable5 = (Placeable) list5.get(i13);
                    Placeable.PlacementScope.m19798i(placementScope, placeable5, iIntValue, (i12 - placeable5.getHeight()) / 2, 0.0f, 4, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                m12621b((Placeable.PlacementScope) obj7);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: b */
    public /* synthetic */ int mo5264b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1629g.m19876c(this, intrinsicMeasureScope, list, i3);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: c */
    public /* synthetic */ int mo5265c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1629g.m19877d(this, intrinsicMeasureScope, list, i3);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: d */
    public /* synthetic */ int mo5266d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1629g.m19874a(this, intrinsicMeasureScope, list, i3);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Animatable getAnimatable() {
        return this.animatable;
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: g */
    public /* synthetic */ int mo5267g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        return AbstractC1629g.m19875b(this, intrinsicMeasureScope, list, i3);
    }
}
