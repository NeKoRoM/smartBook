package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J6\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ6\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\\\u0010'\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u001728\u0010&\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0006\u0012\u0004\u0018\u00010\u001e0!H\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010-R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010-R\"\u0010>\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u00106\u001a\u0004\b;\u0010-\"\u0004\b<\u0010=R\"\u0010A\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u00106\u001a\u0004\b?\u0010-\"\u0004\b@\u0010=R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010DR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010DR\u001e\u0010I\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b@\u0010HR\u001e\u0010J\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b<\u0010HRJ\u0010&\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(K\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010LR\u0014\u0010K\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010-\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006M"}, m150671d2 = {"Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "", "Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "type", "", "minLinesToShowCollapse", "minCrossAxisSizeToShowCollapse", "<init>", "(Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;II)V", "", "hasNext", "lineIndex", "totalCrossAxisSize", "Landroidx/collection/IntIntPair;", "f", "(ZII)Landroidx/collection/IntIntPair;", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "e", "(ZII)Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "seeMoreMeasurable", "collapseMeasurable", "isHorizontal", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "m", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/IntrinsicMeasurable;ZJ)V", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "measurePolicy", "Landroidx/compose/ui/layout/Measurable;", "l", "(Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;Landroidx/compose/ui/layout/Measurable;Landroidx/compose/ui/layout/Measurable;J)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isExpandable", "numberOfItemsShown", "getOverflowMeasurable", C13832nb.f102296q, "(Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;JLkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "i", "()Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "g", "c", "getMinCrossAxisSizeToShowCollapse$foundation_layout_release", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getItemShown$foundation_layout_release", CampaignEx.JSON_KEY_AD_K, "(I)V", "itemShown", "getItemCount$foundation_layout_release", "j", "itemCount", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Placeable;", "seeMorePlaceable", "h", "collapsePlaceable", "Landroidx/collection/IntIntPair;", "seeMoreSize", "collapseSize", "noOfItemsShown", "Lkotlin/jvm/functions/Function2;", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class FlowLayoutOverflowState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final FlowLayoutOverflow.OverflowType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int minLinesToShowCollapse;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int minCrossAxisSizeToShowCollapse;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int itemShown = -1;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int itemCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Measurable seeMoreMeasurable;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Placeable seeMorePlaceable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Measurable collapseMeasurable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Placeable collapsePlaceable;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private IntIntPair seeMoreSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private IntIntPair collapseSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Function2 getOverflowMeasurable;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7515a;

        static {
            int[] iArr = new int[FlowLayoutOverflow.OverflowType.values().length];
            try {
                iArr[FlowLayoutOverflow.OverflowType.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlowLayoutOverflow.OverflowType.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlowLayoutOverflow.OverflowType.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7515a = iArr;
        }
    }

    public FlowLayoutOverflowState(FlowLayoutOverflow.OverflowType overflowType, int i3, int i4) {
        this.type = overflowType;
        this.minLinesToShowCollapse = i3;
        this.minCrossAxisSizeToShowCollapse = i4;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[PHI: r12 r13
      0x0043: PHI (r12v10 androidx.compose.ui.layout.Measurable) = (r12v4 androidx.compose.ui.layout.Measurable), (r12v14 androidx.compose.ui.layout.Measurable) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r13v3 androidx.collection.IntIntPair) = (r13v1 androidx.collection.IntIntPair), (r13v6 androidx.collection.IntIntPair) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: e */
    public final FlowLayoutBuildingBlocks.WrapEllipsisInfo m5223e(boolean hasNext, int lineIndex, int totalCrossAxisSize) {
        Measurable measurable;
        IntIntPair intIntPair;
        Placeable placeable;
        Measurable measurable2;
        Placeable placeable2;
        int i3 = WhenMappings.f7515a[this.type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return null;
        }
        if (i3 != 3 && i3 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (hasNext) {
            Function2 function2 = this.getOverflowMeasurable;
            if (function2 == null || (measurable = (Measurable) function2.invoke(Boolean.TRUE, Integer.valueOf(m5226h()))) == null) {
                measurable = this.seeMoreMeasurable;
            }
            intIntPair = this.seeMoreSize;
            if (this.getOverflowMeasurable == null) {
                placeable = this.seeMorePlaceable;
                measurable2 = measurable;
                placeable2 = placeable;
            } else {
                measurable2 = measurable;
                placeable2 = null;
            }
        } else {
            if (lineIndex < this.minLinesToShowCollapse - 1 || totalCrossAxisSize < this.minCrossAxisSizeToShowCollapse) {
                measurable = null;
            } else {
                Function2 function3 = this.getOverflowMeasurable;
                if (function3 == null || (measurable = (Measurable) function3.invoke(Boolean.FALSE, Integer.valueOf(m5226h()))) == null) {
                    measurable = this.collapseMeasurable;
                }
            }
            intIntPair = this.collapseSize;
            if (this.getOverflowMeasurable == null) {
                placeable = this.collapsePlaceable;
                measurable2 = measurable;
                placeable2 = placeable;
            } else {
                measurable2 = measurable;
                placeable2 = null;
            }
        }
        if (measurable2 == null) {
            return null;
        }
        Intrinsics.m151741g(intIntPair);
        return new FlowLayoutBuildingBlocks.WrapEllipsisInfo(measurable2, placeable2, intIntPair.getPackedValue(), false, 8, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowLayoutOverflowState)) {
            return false;
        }
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) other;
        return this.type == flowLayoutOverflowState.type && this.minLinesToShowCollapse == flowLayoutOverflowState.minLinesToShowCollapse && this.minCrossAxisSizeToShowCollapse == flowLayoutOverflowState.minCrossAxisSizeToShowCollapse;
    }

    /* JADX INFO: renamed from: f */
    public final IntIntPair m5224f(boolean hasNext, int lineIndex, int totalCrossAxisSize) {
        int i3 = WhenMappings.f7515a[this.type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return null;
        }
        if (i3 == 3) {
            if (hasNext) {
                return this.seeMoreSize;
            }
            return null;
        }
        if (i3 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (hasNext) {
            return this.seeMoreSize;
        }
        if (lineIndex + 1 < this.minLinesToShowCollapse || totalCrossAxisSize < this.minCrossAxisSizeToShowCollapse) {
            return null;
        }
        return this.collapseSize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getMinLinesToShowCollapse() {
        return this.minLinesToShowCollapse;
    }

    /* JADX INFO: renamed from: h */
    public final int m5226h() {
        int i3 = this.itemShown;
        if (i3 != -1) {
            return i3;
        }
        throw new IllegalStateException("Accessing noOfItemsShown before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.");
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.minLinesToShowCollapse) * 31) + this.minCrossAxisSizeToShowCollapse;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final FlowLayoutOverflow.OverflowType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: j */
    public final void m5228j(int i3) {
        this.itemCount = i3;
    }

    /* JADX INFO: renamed from: k */
    public final void m5229k(int i3) {
        this.itemShown = i3;
    }

    /* JADX INFO: renamed from: l */
    public final void m5230l(final FlowLineMeasurePolicy measurePolicy, Measurable seeMoreMeasurable, Measurable collapseMeasurable, long constraints) {
        LayoutOrientation layoutOrientation = measurePolicy.mo5240f() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical;
        long jM5378h = OrientationIndependentConstraints.m5378h(OrientationIndependentConstraints.m5375e(OrientationIndependentConstraints.m5373c(constraints, layoutOrientation), 0, 0, 0, 0, 10, null), layoutOrientation);
        if (seeMoreMeasurable != null) {
            FlowLayoutKt.m5202o(seeMoreMeasurable, measurePolicy, jM5378h, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m5233b(Placeable placeable) {
                    int iMo5103h;
                    int iMo5102e;
                    if (placeable != null) {
                        FlowLineMeasurePolicy flowLineMeasurePolicy = measurePolicy;
                        iMo5103h = flowLineMeasurePolicy.mo5103h(placeable);
                        iMo5102e = flowLineMeasurePolicy.mo5102e(placeable);
                    } else {
                        iMo5103h = 0;
                        iMo5102e = 0;
                    }
                    this.f7516g.seeMoreSize = IntIntPair.m2253a(IntIntPair.m2254b(iMo5103h, iMo5102e));
                    this.f7516g.seeMorePlaceable = placeable;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5233b((Placeable) obj);
                    return Unit.f175455a;
                }
            });
            this.seeMoreMeasurable = seeMoreMeasurable;
        }
        if (collapseMeasurable != null) {
            FlowLayoutKt.m5202o(collapseMeasurable, measurePolicy, jM5378h, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutOverflowState$setOverflowMeasurables$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m5234b(Placeable placeable) {
                    int iMo5103h;
                    int iMo5102e;
                    if (placeable != null) {
                        FlowLineMeasurePolicy flowLineMeasurePolicy = measurePolicy;
                        iMo5103h = flowLineMeasurePolicy.mo5103h(placeable);
                        iMo5102e = flowLineMeasurePolicy.mo5102e(placeable);
                    } else {
                        iMo5103h = 0;
                        iMo5102e = 0;
                    }
                    this.f7518g.collapseSize = IntIntPair.m2253a(IntIntPair.m2254b(iMo5103h, iMo5102e));
                    this.f7518g.collapsePlaceable = placeable;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5234b((Placeable) obj);
                    return Unit.f175455a;
                }
            });
            this.collapseMeasurable = collapseMeasurable;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5231m(IntrinsicMeasurable seeMoreMeasurable, IntrinsicMeasurable collapseMeasurable, boolean isHorizontal, long constraints) {
        long jM5373c = OrientationIndependentConstraints.m5373c(constraints, isHorizontal ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical);
        if (seeMoreMeasurable != null) {
            int iM5200m = FlowLayoutKt.m5200m(seeMoreMeasurable, isHorizontal, Constraints.m23517k(jM5373c));
            this.seeMoreSize = IntIntPair.m2253a(IntIntPair.m2254b(iM5200m, FlowLayoutKt.m5195h(seeMoreMeasurable, isHorizontal, iM5200m)));
            this.seeMoreMeasurable = seeMoreMeasurable instanceof Measurable ? (Measurable) seeMoreMeasurable : null;
            this.seeMorePlaceable = null;
        }
        if (collapseMeasurable != null) {
            int iM5200m2 = FlowLayoutKt.m5200m(collapseMeasurable, isHorizontal, Constraints.m23517k(jM5373c));
            this.collapseSize = IntIntPair.m2253a(IntIntPair.m2254b(iM5200m2, FlowLayoutKt.m5195h(collapseMeasurable, isHorizontal, iM5200m2)));
            this.collapseMeasurable = collapseMeasurable instanceof Measurable ? (Measurable) collapseMeasurable : null;
            this.collapsePlaceable = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5232n(FlowLineMeasurePolicy measurePolicy, long constraints, Function2 getOverflowMeasurable) {
        this.itemShown = 0;
        this.getOverflowMeasurable = getOverflowMeasurable;
        m5230l(measurePolicy, (Measurable) getOverflowMeasurable.invoke(Boolean.TRUE, 0), (Measurable) getOverflowMeasurable.invoke(Boolean.FALSE, 0), constraints);
    }

    public String toString() {
        return "FlowLayoutOverflowState(type=" + this.type + ", minLinesToShowCollapse=" + this.minLinesToShowCollapse + ", minCrossAxisSizeToShowCollapse=" + this.minCrossAxisSizeToShowCollapse + ')';
    }
}
