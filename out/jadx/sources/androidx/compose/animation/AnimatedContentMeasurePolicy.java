package androidx.compose.animation;

import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/animation/AnimatedContentMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "rootScope", "<init>", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "c", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "e", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class AnimatedContentMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnimatedContentTransitionScopeImpl rootScope;

    public AnimatedContentMeasurePolicy(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
        this.rootScope = animatedContentTransitionScopeImpl;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00d9 A[SYNTHETIC] */
    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
        Placeable placeable;
        Placeable placeable2;
        final int i3;
        int width;
        final int i4;
        int height;
        int iW0;
        int height2;
        IntIterator it;
        Placeable placeable3;
        int height3;
        int size = list.size();
        final Placeable[] placeableArr = new Placeable[size];
        long jM23641a = IntSize.INSTANCE.m23641a();
        int size2 = list.size();
        int i5 = 0;
        while (true) {
            placeable = null;
            if (i5 >= size2) {
                break;
            }
            Measurable measurable = (Measurable) list.get(i5);
            Object parentData = measurable.getParentData();
            AnimatedContentTransitionScopeImpl.ChildData childData = parentData instanceof AnimatedContentTransitionScopeImpl.ChildData ? (AnimatedContentTransitionScopeImpl.ChildData) parentData : null;
            if (childData != null && childData.m2729a()) {
                Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                long jM23642a = IntSizeKt.m23642a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight());
                Unit unit = Unit.f175455a;
                placeableArr[i5] = placeableMo19637f0;
                jM23641a = jM23642a;
            }
            i5++;
        }
        int size3 = list.size();
        for (int i6 = 0; i6 < size3; i6++) {
            Measurable measurable2 = (Measurable) list.get(i6);
            if (placeableArr[i6] == null) {
                placeableArr[i6] = measurable2.mo19637f0(j3);
            }
        }
        if (!measureScope.mo6277V0()) {
            if (size == 0) {
                placeable2 = null;
            } else {
                placeable2 = placeableArr[0];
                int iW1 = ArraysKt.m151008w0(placeableArr);
                if (iW1 != 0) {
                    int width2 = placeable2 != null ? placeable2.getWidth() : 0;
                    IntIterator it2 = new IntRange(1, iW1).iterator();
                    while (it2.hasNext()) {
                        Placeable placeable4 = placeableArr[it2.mo2657a()];
                        int width3 = placeable4 != null ? placeable4.getWidth() : 0;
                        if (width2 < width3) {
                            placeable2 = placeable4;
                            width2 = width3;
                        }
                    }
                }
            }
            if (placeable2 != null) {
                width = placeable2.getWidth();
            } else {
                i3 = 0;
            }
            if (measureScope.mo6277V0()) {
                if (size != 0) {
                    placeable = placeableArr[0];
                    iW0 = ArraysKt.m151008w0(placeableArr);
                    if (iW0 != 0) {
                        if (placeable != null) {
                            height2 = placeable.getHeight();
                        } else {
                            height2 = 0;
                        }
                        it = new IntRange(1, iW0).iterator();
                        while (it.hasNext()) {
                            placeable3 = placeableArr[it.mo2657a()];
                            if (placeable3 != null) {
                                height3 = placeable3.getHeight();
                            } else {
                                height3 = 0;
                            }
                            if (height2 < height3) {
                                placeable = placeable3;
                                height2 = height3;
                            }
                        }
                    }
                }
                if (placeable != null) {
                    height = placeable.getHeight();
                } else {
                    i4 = 0;
                }
                if (!measureScope.mo6277V0()) {
                    this.rootScope.m2727s(IntSizeKt.m23642a(i3, i4));
                }
                return AbstractC1627e.m19872b(measureScope, i3, i4, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2699b(Placeable.PlacementScope placementScope) {
                        Placeable[] placeableArr2 = placeableArr;
                        AnimatedContentMeasurePolicy animatedContentMeasurePolicy = this;
                        int i7 = i3;
                        int i8 = i4;
                        for (Placeable placeable5 : placeableArr2) {
                            if (placeable5 != null) {
                                long jMo16908a = animatedContentMeasurePolicy.getRootScope().getContentAlignment().mo16908a(IntSizeKt.m23642a(placeable5.getWidth(), placeable5.getHeight()), IntSizeKt.m23642a(i7, i8), LayoutDirection.Ltr);
                                Placeable.PlacementScope.m19798i(placementScope, placeable5, IntOffset.m23601h(jMo16908a), IntOffset.m23602i(jMo16908a), 0.0f, 4, null);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m2699b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }
            height = IntSize.m23636f(jM23641a);
            i4 = height;
            if (!measureScope.mo6277V0()) {
                this.rootScope.m2727s(IntSizeKt.m23642a(i3, i4));
            }
            return AbstractC1627e.m19872b(measureScope, i3, i4, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m2699b(Placeable.PlacementScope placementScope) {
                    Placeable[] placeableArr2 = placeableArr;
                    AnimatedContentMeasurePolicy animatedContentMeasurePolicy = this;
                    int i7 = i3;
                    int i8 = i4;
                    for (Placeable placeable5 : placeableArr2) {
                        if (placeable5 != null) {
                            long jMo16908a = animatedContentMeasurePolicy.getRootScope().getContentAlignment().mo16908a(IntSizeKt.m23642a(placeable5.getWidth(), placeable5.getHeight()), IntSizeKt.m23642a(i7, i8), LayoutDirection.Ltr);
                            Placeable.PlacementScope.m19798i(placementScope, placeable5, IntOffset.m23601h(jMo16908a), IntOffset.m23602i(jMo16908a), 0.0f, 4, null);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m2699b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        width = IntSize.m23637g(jM23641a);
        i3 = width;
        if (measureScope.mo6277V0()) {
            if (size != 0) {
                placeable = placeableArr[0];
                iW0 = ArraysKt.m151008w0(placeableArr);
                if (iW0 != 0) {
                    if (placeable != null) {
                        height2 = placeable.getHeight();
                    } else {
                        height2 = 0;
                    }
                    it = new IntRange(1, iW0).iterator();
                    while (it.hasNext()) {
                        placeable3 = placeableArr[it.mo2657a()];
                        if (placeable3 != null) {
                            height3 = placeable3.getHeight();
                        } else {
                            height3 = 0;
                        }
                        if (height2 < height3) {
                            placeable = placeable3;
                            height2 = height3;
                        }
                    }
                }
            }
            if (placeable != null) {
                height = placeable.getHeight();
            } else {
                i4 = 0;
            }
            if (!measureScope.mo6277V0()) {
                this.rootScope.m2727s(IntSizeKt.m23642a(i3, i4));
            }
            return AbstractC1627e.m19872b(measureScope, i3, i4, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m2699b(Placeable.PlacementScope placementScope) {
                    Placeable[] placeableArr2 = placeableArr;
                    AnimatedContentMeasurePolicy animatedContentMeasurePolicy = this;
                    int i7 = i3;
                    int i8 = i4;
                    for (Placeable placeable5 : placeableArr2) {
                        if (placeable5 != null) {
                            long jMo16908a = animatedContentMeasurePolicy.getRootScope().getContentAlignment().mo16908a(IntSizeKt.m23642a(placeable5.getWidth(), placeable5.getHeight()), IntSizeKt.m23642a(i7, i8), LayoutDirection.Ltr);
                            Placeable.PlacementScope.m19798i(placementScope, placeable5, IntOffset.m23601h(jMo16908a), IntOffset.m23602i(jMo16908a), 0.0f, 4, null);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m2699b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        height = IntSize.m23636f(jM23641a);
        i4 = height;
        if (!measureScope.mo6277V0()) {
            this.rootScope.m2727s(IntSizeKt.m23642a(i3, i4));
        }
        return AbstractC1627e.m19872b(measureScope, i3, i4, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m2699b(Placeable.PlacementScope placementScope) {
                Placeable[] placeableArr2 = placeableArr;
                AnimatedContentMeasurePolicy animatedContentMeasurePolicy = this;
                int i7 = i3;
                int i8 = i4;
                for (Placeable placeable5 : placeableArr2) {
                    if (placeable5 != null) {
                        long jMo16908a = animatedContentMeasurePolicy.getRootScope().getContentAlignment().mo16908a(IntSizeKt.m23642a(placeable5.getWidth(), placeable5.getHeight()), IntSizeKt.m23642a(i7, i8), LayoutDirection.Ltr);
                        Placeable.PlacementScope.m19798i(placementScope, placeable5, IntOffset.m23601h(jMo16908a), IntOffset.m23602i(jMo16908a), 0.0f, 4, null);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m2699b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: b */
    public int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((IntrinsicMeasurable) list.get(0)).mo19634W(i3));
            int iP = CollectionsKt.m151044p(list);
            int i4 = 1;
            if (1 <= iP) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((IntrinsicMeasurable) list.get(i4)).mo19634W(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iP) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: c */
    public int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((IntrinsicMeasurable) list.get(0)).mo19635a0(i3));
            int iP = CollectionsKt.m151044p(list);
            int i4 = 1;
            if (1 <= iP) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((IntrinsicMeasurable) list.get(i4)).mo19635a0(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iP) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: d */
    public int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((IntrinsicMeasurable) list.get(0)).mo19633I(i3));
            int iP = CollectionsKt.m151044p(list);
            int i4 = 1;
            if (1 <= iP) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((IntrinsicMeasurable) list.get(i4)).mo19633I(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iP) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final AnimatedContentTransitionScopeImpl getRootScope() {
        return this.rootScope;
    }

    @Override // androidx.compose.p005ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: g */
    public int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((IntrinsicMeasurable) list.get(0)).mo19636c0(i3));
            int iP = CollectionsKt.m151044p(list);
            int i4 = 1;
            if (1 <= iP) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((IntrinsicMeasurable) list.get(i4)).mo19636c0(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iP) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
