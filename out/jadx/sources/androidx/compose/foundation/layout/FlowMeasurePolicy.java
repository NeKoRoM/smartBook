package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.layout.AbstractC1627e;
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
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u001c\u001a\u00020\u001b*\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010$\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\"J/\u0010%\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\"J/\u0010&\u001a\u00020\u000e*\u00020\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00160\u00162\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\"JK\u0010)\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J+\u0010,\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-JK\u0010/\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b/\u0010*J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010BR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b:\u0010BR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010GR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010GR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010IR4\u0010P\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0J¢\u0006\u0002\bK8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR4\u0010S\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0J¢\u0006\u0002\bK8\u0006¢\u0006\f\n\u0004\bQ\u0010M\u001a\u0004\bR\u0010OR4\u0010U\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0J¢\u0006\u0002\bK8\u0006¢\u0006\f\n\u0004\b@\u0010M\u001a\u0004\bT\u0010OR4\u0010X\u001a\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0J¢\u0006\u0002\bK8\u0006¢\u0006\f\n\u0004\bV\u0010M\u001a\u0004\bW\u0010O\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Y"}, m150671d2 = {"Landroidx/compose/foundation/layout/FlowMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "", "isHorizontal", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/ui/unit/Dp;", "mainAxisSpacing", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "crossAxisAlignment", "crossAxisArrangementSpacing", "", "maxItemsInMainAxis", "maxLines", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflow", "<init>", "(ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/CrossAxisAlignment;FIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "c", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "crossAxisAvailable", "crossAxisSpacing", "r", "(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)I", "arrangementSpacing", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/List;II)I", "mainAxisAvailable", TtmlNode.TAG_P, "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "f", "()Z", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "o", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "l", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "F", "e", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "i", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "I", "h", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "Lkotlin/Function3;", "Lkotlin/ExtensionFunctionType;", "j", "Lkotlin/jvm/functions/Function3;", "getMaxMainAxisIntrinsicItemSize", "()Lkotlin/jvm/functions/Function3;", "maxMainAxisIntrinsicItemSize", CampaignEx.JSON_KEY_AD_K, "getMaxCrossAxisIntrinsicItemSize", "maxCrossAxisIntrinsicItemSize", "getMinCrossAxisIntrinsicItemSize", "minCrossAxisIntrinsicItemSize", "m", "getMinMainAxisIntrinsicItemSize", "minMainAxisIntrinsicItemSize", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final /* data */ class FlowMeasurePolicy implements MultiContentMeasurePolicy, FlowLineMeasurePolicy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isHorizontal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Arrangement.Horizontal horizontalArrangement;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Arrangement.Vertical verticalArrangement;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float mainAxisSpacing;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final CrossAxisAlignment crossAxisAlignment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final float crossAxisArrangementSpacing;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final int maxItemsInMainAxis;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final int maxLines;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final FlowLayoutOverflowState overflow;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Function3 maxMainAxisIntrinsicItemSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Function3 maxCrossAxisIntrinsicItemSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function3 minCrossAxisIntrinsicItemSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function3 minMainAxisIntrinsicItemSize;

    private FlowMeasurePolicy(boolean z2, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f3, CrossAxisAlignment crossAxisAlignment, float f4, int i3, int i4, FlowLayoutOverflowState flowLayoutOverflowState) {
        this.isHorizontal = z2;
        this.horizontalArrangement = horizontal;
        this.verticalArrangement = vertical;
        this.mainAxisSpacing = f3;
        this.crossAxisAlignment = crossAxisAlignment;
        this.crossAxisArrangementSpacing = f4;
        this.maxItemsInMainAxis = i3;
        this.maxLines = i4;
        this.overflow = flowLayoutOverflowState;
        this.maxMainAxisIntrinsicItemSize = getIsHorizontal() ? new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1
            /* JADX INFO: renamed from: b */
            public final Integer m5273b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19636c0(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5273b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        } : new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$2
            /* JADX INFO: renamed from: b */
            public final Integer m5274b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19633I(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5274b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        };
        this.maxCrossAxisIntrinsicItemSize = getIsHorizontal() ? new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$1
            /* JADX INFO: renamed from: b */
            public final Integer m5271b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19633I(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5271b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        } : new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$2
            /* JADX INFO: renamed from: b */
            public final Integer m5272b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19636c0(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5272b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        };
        this.minCrossAxisIntrinsicItemSize = getIsHorizontal() ? new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$minCrossAxisIntrinsicItemSize$1
            /* JADX INFO: renamed from: b */
            public final Integer m5277b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19634W(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5277b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        } : new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$minCrossAxisIntrinsicItemSize$2
            /* JADX INFO: renamed from: b */
            public final Integer m5278b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19635a0(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5278b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        };
        this.minMainAxisIntrinsicItemSize = getIsHorizontal() ? new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$minMainAxisIntrinsicItemSize$1
            /* JADX INFO: renamed from: b */
            public final Integer m5279b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19635a0(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5279b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        } : new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$minMainAxisIntrinsicItemSize$2
            /* JADX INFO: renamed from: b */
            public final Integer m5280b(IntrinsicMeasurable intrinsicMeasurable, int i5, int i6) {
                return Integer.valueOf(intrinsicMeasurable.mo19634W(i6));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m5280b((IntrinsicMeasurable) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        };
    }

    public /* synthetic */ FlowMeasurePolicy(boolean z2, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f3, CrossAxisAlignment crossAxisAlignment, float f4, int i3, int i4, FlowLayoutOverflowState flowLayoutOverflowState, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, horizontal, vertical, f3, crossAxisAlignment, f4, i3, i4, flowLayoutOverflowState);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: a */
    public MeasureResult mo5263a(MeasureScope measureScope, List list, long j3) {
        if (this.maxLines == 0 || this.maxItemsInMainAxis == 0 || list.isEmpty() || (Constraints.m23517k(j3) == 0 && this.overflow.getType() != FlowLayoutOverflow.OverflowType.Visible)) {
            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$measure$1
                /* JADX INFO: renamed from: b */
                public final void m5275b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5275b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        List list2 = (List) CollectionsKt.m151148u0(list);
        if (list2.isEmpty()) {
            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$measure$2
                /* JADX INFO: renamed from: b */
                public final void m5276b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5276b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        List list3 = (List) CollectionsKt.m151154x0(list, 1);
        Measurable measurable = list3 != null ? (Measurable) CollectionsKt.m151152w0(list3) : null;
        List list4 = (List) CollectionsKt.m151154x0(list, 2);
        Measurable measurable2 = list4 != null ? (Measurable) CollectionsKt.m151152w0(list4) : null;
        this.overflow.m5228j(list2.size());
        this.overflow.m5230l(this, measurable, measurable2, j3);
        return FlowLayoutKt.m5193f(measureScope, this, list2.iterator(), this.mainAxisSpacing, this.crossAxisArrangementSpacing, OrientationIndependentConstraints.m5373c(j3, getIsHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: b */
    public int mo5264b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m151154x0(list, 1);
        IntrinsicMeasurable intrinsicMeasurable = list2 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list2) : null;
        List list3 = (List) CollectionsKt.m151154x0(list, 2);
        flowLayoutOverflowState.m5231m(intrinsicMeasurable, list3 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list3) : null, getIsHorizontal(), ConstraintsKt.m23531b(0, i3, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List listN = (List) CollectionsKt.m151152w0(list);
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            return m5268p(listN, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing), intrinsicMeasureScope.mo4391b1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List listN2 = (List) CollectionsKt.m151152w0(list);
        if (listN2 == null) {
            listN2 = CollectionsKt.m151042n();
        }
        return m5270r(listN2, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing), intrinsicMeasureScope.mo4391b1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: c */
    public int mo5265c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m151154x0(list, 1);
        IntrinsicMeasurable intrinsicMeasurable = list2 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list2) : null;
        List list3 = (List) CollectionsKt.m151154x0(list, 2);
        flowLayoutOverflowState.m5231m(intrinsicMeasurable, list3 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list3) : null, getIsHorizontal(), ConstraintsKt.m23531b(0, 0, 0, i3, 7, null));
        if (getIsHorizontal()) {
            List listN = (List) CollectionsKt.m151152w0(list);
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            return m5270r(listN, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing), intrinsicMeasureScope.mo4391b1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List listN2 = (List) CollectionsKt.m151152w0(list);
        if (listN2 == null) {
            listN2 = CollectionsKt.m151042n();
        }
        return m5268p(listN2, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing), intrinsicMeasureScope.mo4391b1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: d */
    public int mo5266d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m151154x0(list, 1);
        IntrinsicMeasurable intrinsicMeasurable = list2 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list2) : null;
        List list3 = (List) CollectionsKt.m151154x0(list, 2);
        flowLayoutOverflowState.m5231m(intrinsicMeasurable, list3 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list3) : null, getIsHorizontal(), ConstraintsKt.m23531b(0, i3, 0, 0, 13, null));
        if (getIsHorizontal()) {
            List listN = (List) CollectionsKt.m151152w0(list);
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            return m5268p(listN, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing), intrinsicMeasureScope.mo4391b1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
        }
        List listN2 = (List) CollectionsKt.m151152w0(list);
        if (listN2 == null) {
            listN2 = CollectionsKt.m151042n();
        }
        return m5269q(listN2, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing));
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy, androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: e */
    public /* synthetic */ int mo5102e(Placeable placeable) {
        return FlowLineMeasurePolicy.CC.m5246b(this, placeable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) other;
        return this.isHorizontal == flowMeasurePolicy.isHorizontal && Intrinsics.m151739e(this.horizontalArrangement, flowMeasurePolicy.horizontalArrangement) && Intrinsics.m151739e(this.verticalArrangement, flowMeasurePolicy.verticalArrangement) && C1840Dp.m23555j(this.mainAxisSpacing, flowMeasurePolicy.mainAxisSpacing) && Intrinsics.m151739e(this.crossAxisAlignment, flowMeasurePolicy.crossAxisAlignment) && C1840Dp.m23555j(this.crossAxisArrangementSpacing, flowMeasurePolicy.crossAxisArrangementSpacing) && this.maxItemsInMainAxis == flowMeasurePolicy.maxItemsInMainAxis && this.maxLines == flowMeasurePolicy.maxLines && Intrinsics.m151739e(this.overflow, flowMeasurePolicy.overflow);
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getIsHorizontal() {
        return this.isHorizontal;
    }

    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: g */
    public int mo5267g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
        FlowLayoutOverflowState flowLayoutOverflowState = this.overflow;
        List list2 = (List) CollectionsKt.m151154x0(list, 1);
        IntrinsicMeasurable intrinsicMeasurable = list2 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list2) : null;
        List list3 = (List) CollectionsKt.m151154x0(list, 2);
        flowLayoutOverflowState.m5231m(intrinsicMeasurable, list3 != null ? (IntrinsicMeasurable) CollectionsKt.m151152w0(list3) : null, getIsHorizontal(), ConstraintsKt.m23531b(0, 0, 0, i3, 7, null));
        if (getIsHorizontal()) {
            List listN = (List) CollectionsKt.m151152w0(list);
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            return m5269q(listN, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing));
        }
        List listN2 = (List) CollectionsKt.m151152w0(list);
        if (listN2 == null) {
            listN2 = CollectionsKt.m151042n();
        }
        return m5268p(listN2, i3, intrinsicMeasureScope.mo4391b1(this.mainAxisSpacing), intrinsicMeasureScope.mo4391b1(this.crossAxisArrangementSpacing), this.maxItemsInMainAxis, this.maxLines, this.overflow);
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy, androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: h */
    public /* synthetic */ int mo5103h(Placeable placeable) {
        return FlowLineMeasurePolicy.CC.m5248d(this, placeable);
    }

    public int hashCode() {
        return (((((((((((((((AbstractC0536a.m3176a(this.isHorizontal) * 31) + this.horizontalArrangement.hashCode()) * 31) + this.verticalArrangement.hashCode()) * 31) + C1840Dp.m23556k(this.mainAxisSpacing)) * 31) + this.crossAxisAlignment.hashCode()) * 31) + C1840Dp.m23556k(this.crossAxisArrangementSpacing)) * 31) + this.maxItemsInMainAxis) * 31) + this.maxLines) * 31) + this.overflow.hashCode();
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    /* JADX INFO: renamed from: i, reason: from getter */
    public CrossAxisAlignment getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: j */
    public /* synthetic */ long mo5104j(int i3, int i4, int i5, int i6, boolean z2) {
        return FlowLineMeasurePolicy.CC.m5245a(this, i3, i4, i5, i6, z2);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo5105k(int i3, int[] iArr, int[] iArr2, MeasureScope measureScope) {
        FlowLineMeasurePolicy.CC.m5250f(this, i3, iArr, iArr2, measureScope);
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    /* JADX INFO: renamed from: l, reason: from getter */
    public Arrangement.Vertical getVerticalArrangement() {
        return this.verticalArrangement;
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* JADX INFO: renamed from: m */
    public /* synthetic */ MeasureResult mo5106m(Placeable[] placeableArr, MeasureScope measureScope, int i3, int[] iArr, int i4, int i5, int[] iArr2, int i6, int i7, int i8) {
        return FlowLineMeasurePolicy.CC.m5249e(this, placeableArr, measureScope, i3, iArr, i4, i5, iArr2, i6, i7, i8);
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    /* JADX INFO: renamed from: n */
    public /* synthetic */ int mo5243n(Placeable placeable, RowColumnParentData rowColumnParentData, int i3, LayoutDirection layoutDirection, int i4) {
        return FlowLineMeasurePolicy.CC.m5247c(this, placeable, rowColumnParentData, i3, layoutDirection, i4);
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    /* JADX INFO: renamed from: o, reason: from getter */
    public Arrangement.Horizontal getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    /* JADX INFO: renamed from: p */
    public final int m5268p(List measurables, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        return IntIntPair.m2257e(FlowLayoutKt.m5198k(measurables, this.minMainAxisIntrinsicItemSize, this.minCrossAxisIntrinsicItemSize, mainAxisAvailable, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow));
    }

    /* JADX INFO: renamed from: q */
    public final int m5269q(List measurables, int height, int arrangementSpacing) {
        return FlowLayoutKt.m5201n(measurables, this.maxMainAxisIntrinsicItemSize, height, arrangementSpacing, this.maxItemsInMainAxis);
    }

    /* JADX INFO: renamed from: r */
    public final int m5270r(List measurables, int crossAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        return FlowLayoutKt.m5203p(measurables, this.minMainAxisIntrinsicItemSize, this.minCrossAxisIntrinsicItemSize, crossAxisAvailable, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow);
    }

    public String toString() {
        return "FlowMeasurePolicy(isHorizontal=" + this.isHorizontal + ", horizontalArrangement=" + this.horizontalArrangement + ", verticalArrangement=" + this.verticalArrangement + ", mainAxisSpacing=" + ((Object) C1840Dp.m23557l(this.mainAxisSpacing)) + ", crossAxisAlignment=" + this.crossAxisAlignment + ", crossAxisArrangementSpacing=" + ((Object) C1840Dp.m23557l(this.crossAxisArrangementSpacing)) + ", maxItemsInMainAxis=" + this.maxItemsInMainAxis + ", maxLines=" + this.maxLines + ", overflow=" + this.overflow + ')';
    }
}
