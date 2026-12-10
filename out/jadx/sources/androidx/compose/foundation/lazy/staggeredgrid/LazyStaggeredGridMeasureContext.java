package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\"*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\f\u001a\u00020\u000b8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b-\u00107R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010\u0013\u001a\u00020\u00128\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\b1\u00107R\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bA\u0010@\u001a\u0004\b)\u0010BR\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\b%\u0010BR\u0017\u0010\u0016\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\bE\u0010;R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bF\u0010@\u001a\u0004\bD\u0010BR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b+\u0010G\u001a\u0004\b5\u0010HR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b3\u0010I\u001a\u0004\b8\u0010JR\u0017\u0010N\u001a\u00020K8\u0006¢\u0006\f\n\u0004\bE\u0010L\u001a\u0004\bF\u0010MR\u0017\u0010R\u001a\u00020O8\u0006¢\u0006\f\n\u0004\b#\u0010P\u001a\u0004\bC\u0010QR\u0017\u0010S\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010@\u001a\u0004\b?\u0010B\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006T"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "", "", "pinnedItems", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "resolvedSlots", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "measureScope", "mainAxisAvailableSize", "Landroidx/compose/ui/unit/IntOffset;", "contentOffset", "beforeContentPadding", "afterContentPadding", "reverseLayout", "mainAxisSpacing", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZLandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJIIZILkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "itemIndex", "s", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;I)Z", "lane", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;II)J", "a", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "r", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", C13832nb.f102296q, "()Ljava/util/List;", "c", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "g", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "o", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "e", "J", "()J", "f", "Z", "t", "()Z", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "l", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "h", "I", "j", "()I", "i", CampaignEx.JSON_KEY_AD_K, TtmlNode.TAG_P, "m", "Lkotlinx/coroutines/CoroutineScope;", "()Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/graphics/GraphicsContext;", "()Landroidx/compose/ui/graphics/GraphicsContext;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "laneInfo", "laneCount", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridMeasureContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LazyStaggeredGridState state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List pinnedItems;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LazyStaggeredGridItemProvider itemProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LazyStaggeredGridSlots resolvedSlots;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final LazyLayoutMeasureScope measureScope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int mainAxisAvailableSize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long contentOffset;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int mainAxisSpacing;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final GraphicsContext graphicsContext;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LazyStaggeredGridMeasureProvider measuredItemProvider;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LazyStaggeredGridLaneInfo laneInfo;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final int laneCount;

    private LazyStaggeredGridMeasureContext(LazyStaggeredGridState lazyStaggeredGridState, List list, final LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, final LazyStaggeredGridSlots lazyStaggeredGridSlots, long j3, final boolean z2, final LazyLayoutMeasureScope lazyLayoutMeasureScope, int i3, long j4, int i4, int i5, boolean z3, int i6, CoroutineScope coroutineScope, GraphicsContext graphicsContext) {
        this.state = lazyStaggeredGridState;
        this.pinnedItems = list;
        this.itemProvider = lazyStaggeredGridItemProvider;
        this.resolvedSlots = lazyStaggeredGridSlots;
        this.constraints = j3;
        this.isVertical = z2;
        this.measureScope = lazyLayoutMeasureScope;
        this.mainAxisAvailableSize = i3;
        this.contentOffset = j4;
        this.beforeContentPadding = i4;
        this.afterContentPadding = i5;
        this.reverseLayout = z3;
        this.mainAxisSpacing = i6;
        this.coroutineScope = coroutineScope;
        this.graphicsContext = graphicsContext;
        this.measuredItemProvider = new LazyStaggeredGridMeasureProvider(z2, lazyStaggeredGridItemProvider, lazyLayoutMeasureScope, lazyStaggeredGridSlots) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext$measuredItemProvider$1
            @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider
            /* JADX INFO: renamed from: c */
            public LazyStaggeredGridMeasuredItem mo6498c(int index, int lane, int span, Object key, Object contentType, List placeables, long constraints) {
                return new LazyStaggeredGridMeasuredItem(index, key, placeables, this.f8967e.getIsVertical(), this.f8967e.getMainAxisSpacing(), lane, span, this.f8967e.getBeforeContentPadding(), this.f8967e.getAfterContentPadding(), contentType, this.f8967e.getState().getItemAnimator(), constraints, null);
            }
        };
        this.laneInfo = lazyStaggeredGridState.getLaneInfo();
        this.laneCount = lazyStaggeredGridSlots.getSizes().length;
    }

    public /* synthetic */ LazyStaggeredGridMeasureContext(LazyStaggeredGridState lazyStaggeredGridState, List list, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyStaggeredGridSlots lazyStaggeredGridSlots, long j3, boolean z2, LazyLayoutMeasureScope lazyLayoutMeasureScope, int i3, long j4, int i4, int i5, boolean z3, int i6, CoroutineScope coroutineScope, GraphicsContext graphicsContext, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j3, z2, lazyLayoutMeasureScope, i3, j4, i4, i5, z3, i6, coroutineScope, graphicsContext);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBeforeContentPadding() {
        return this.beforeContentPadding;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getConstraints() {
        return this.constraints;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getContentOffset() {
        return this.contentOffset;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final GraphicsContext getGraphicsContext() {
        return this.graphicsContext;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final LazyStaggeredGridItemProvider getItemProvider() {
        return this.itemProvider;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getLaneCount() {
        return this.laneCount;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final LazyStaggeredGridLaneInfo getLaneInfo() {
        return this.laneInfo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMainAxisAvailableSize() {
        return this.mainAxisAvailableSize;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getMainAxisSpacing() {
        return this.mainAxisSpacing;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final LazyLayoutMeasureScope getMeasureScope() {
        return this.measureScope;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final LazyStaggeredGridMeasureProvider getMeasuredItemProvider() {
        return this.measuredItemProvider;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final List getPinnedItems() {
        return this.pinnedItems;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final LazyStaggeredGridSlots getResolvedSlots() {
        return this.resolvedSlots;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getReverseLayout() {
        return this.reverseLayout;
    }

    /* JADX INFO: renamed from: q */
    public final long m6494q(LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, int i3, int i4) {
        boolean zM6565a = lazyStaggeredGridItemProvider.mo6445d().m6565a(i3);
        int i5 = zM6565a ? this.laneCount : 1;
        if (zM6565a) {
            i4 = 0;
        }
        return SpanRange.m6610a(i4, i5);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final LazyStaggeredGridState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m6496s(LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, int i3) {
        return lazyStaggeredGridItemProvider.mo6445d().m6565a(i3);
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }
}
