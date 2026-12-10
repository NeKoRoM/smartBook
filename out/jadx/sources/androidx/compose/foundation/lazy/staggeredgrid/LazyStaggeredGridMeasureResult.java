package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B¥\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0013\u0012\u0006\u0010\u001c\u001a\u00020\u0013\u0012\u0006\u0010\u001d\u001a\u00020\u0013\u0012\u0006\u0010\u001e\u001a\u00020\u0013\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,\"\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\b\u000b\u0010>R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b=\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b3\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b+\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010M\u001a\u0004\b7\u0010NR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010O\u001a\u0004\bB\u0010PR \u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bH\u0010Q\u001a\u0004\b)\u0010RR\u001a\u0010\u001a\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010M\u001a\u0004\bT\u0010NR\u001a\u0010\u001b\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010M\u001a\u0004\bV\u0010NR\u001a\u0010\u001c\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010M\u001a\u0004\b1\u0010NR\u001a\u0010\u001d\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010M\u001a\u0004\b-\u0010NR\u001a\u0010\u001e\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010M\u001a\u0004\b;\u0010NR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b'\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010_\u001a\u00020Z8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R \u0010c\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00130`8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bS\u0010bR\u0014\u0010e\u001a\u00020\u00138\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bd\u0010NR'\u0010j\u001a\u0015\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020#\u0018\u00010f¢\u0006\u0002\bh8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010iR\u0014\u0010l\u001a\u00020\u00138\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bk\u0010NR\u0011\u0010m\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bA\u0010>\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006n"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "", "firstVisibleItemIndices", "firstVisibleItemScrollOffsets", "", "consumedScroll", "measureResult", "", "canScrollForward", "isVertical", "remeasureNeeded", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "spanProvider", "Landroidx/compose/ui/unit/Density;", "density", "", "totalItemsCount", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "visibleItemsInfo", "Landroidx/compose/ui/unit/IntSize;", "viewportSize", "viewportStartOffset", "viewportEndOffset", "beforeContentPadding", "afterContentPadding", "mainAxisItemSpacing", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "([I[IFLandroidx/compose/ui/layout/MeasureResult;ZZZLandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;Landroidx/compose/ui/unit/Density;ILjava/util/List;JIIIIILkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", TtmlNode.TAG_P, "()V", "delta", "s", "(I)Z", "a", "[I", "j", "()[I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_K, "setFirstVisibleItemScrollOffsets", "([I)V", "c", "F", "i", "()F", "setConsumedScroll", "(F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/layout/MeasureResult;", "getMeasureResult", "()Landroidx/compose/ui/layout/MeasureResult;", "e", "Z", "h", "()Z", "setCanScrollForward", "(Z)V", "f", "g", "getRemeasureNeeded", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "l", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "m", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "I", "()I", "Ljava/util/List;", "()Ljava/util/List;", "J", "()J", C13832nb.f102296q, "r", "o", CampaignEx.JSON_KEY_AD_Q, "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/foundation/gestures/Orientation;", "t", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "Landroidx/compose/ui/layout/AlignmentLine;", "()Ljava/util/Map;", "alignmentLines", "getHeight", "height", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "Lkotlin/ExtensionFunctionType;", "()Lkotlin/jvm/functions/Function1;", "rulers", "getWidth", "width", "canScrollBackward", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridMeasureResult implements LazyStaggeredGridLayoutInfo, MeasureResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int[] firstVisibleItemIndices;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] firstVisibleItemScrollOffsets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float consumedScroll;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MeasureResult measureResult;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean canScrollForward;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean remeasureNeeded;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LazyStaggeredGridSlots slots;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LazyStaggeredGridSpanProvider spanProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Density density;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int totalItemsCount;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final List visibleItemsInfo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long viewportSize;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int viewportStartOffset;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int viewportEndOffset;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final int mainAxisItemSpacing;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Orientation orientation;

    private LazyStaggeredGridMeasureResult(int[] iArr, int[] iArr2, float f3, MeasureResult measureResult, boolean z2, boolean z3, boolean z4, LazyStaggeredGridSlots lazyStaggeredGridSlots, LazyStaggeredGridSpanProvider lazyStaggeredGridSpanProvider, Density density, int i3, List list, long j3, int i4, int i5, int i6, int i7, int i8, CoroutineScope coroutineScope) {
        this.firstVisibleItemIndices = iArr;
        this.firstVisibleItemScrollOffsets = iArr2;
        this.consumedScroll = f3;
        this.measureResult = measureResult;
        this.canScrollForward = z2;
        this.isVertical = z3;
        this.remeasureNeeded = z4;
        this.slots = lazyStaggeredGridSlots;
        this.spanProvider = lazyStaggeredGridSpanProvider;
        this.density = density;
        this.totalItemsCount = i3;
        this.visibleItemsInfo = list;
        this.viewportSize = j3;
        this.viewportStartOffset = i4;
        this.viewportEndOffset = i5;
        this.beforeContentPadding = i6;
        this.afterContentPadding = i7;
        this.mainAxisItemSpacing = i8;
        this.coroutineScope = coroutineScope;
        this.orientation = z3 ? Orientation.Vertical : Orientation.Horizontal;
    }

    public /* synthetic */ LazyStaggeredGridMeasureResult(int[] iArr, int[] iArr2, float f3, MeasureResult measureResult, boolean z2, boolean z3, boolean z4, LazyStaggeredGridSlots lazyStaggeredGridSlots, LazyStaggeredGridSpanProvider lazyStaggeredGridSpanProvider, Density density, int i3, List list, long j3, int i4, int i5, int i6, int i7, int i8, CoroutineScope coroutineScope, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, iArr2, f3, measureResult, z2, z3, z4, lazyStaggeredGridSlots, lazyStaggeredGridSpanProvider, density, i3, list, j3, i4, i5, i6, i7, i8, coroutineScope);
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getViewportSize() {
        return this.viewportSize;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getBeforeContentPadding() {
        return this.beforeContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getTotalItemsCount() {
        return this.totalItemsCount;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getMainAxisItemSpacing() {
        return this.mainAxisItemSpacing;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6525f() {
        return this.firstVisibleItemIndices[0] != 0 || this.firstVisibleItemScrollOffsets[0] > 0;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    /* JADX INFO: renamed from: g, reason: from getter */
    public List getVisibleItemsInfo() {
        return this.visibleItemsInfo;
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: getHeight */
    public int getF28503b() {
        return this.measureResult.getF28503b();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
    public Orientation getOrientation() {
        return this.orientation;
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: getWidth */
    public int getF28502a() {
        return this.measureResult.getF28502a();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final float getConsumedScroll() {
        return this.consumedScroll;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int[] getFirstVisibleItemIndices() {
        return this.firstVisibleItemIndices;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int[] getFirstVisibleItemScrollOffsets() {
        return this.firstVisibleItemScrollOffsets;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final LazyStaggeredGridSlots getSlots() {
        return this.slots;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final LazyStaggeredGridSpanProvider getSpanProvider() {
        return this.spanProvider;
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: n */
    public Map getF28504c() {
        return this.measureResult.getF28504c();
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: o */
    public Function1 getF28505d() {
        return this.measureResult.getF28505d();
    }

    @Override // androidx.compose.p005ui.layout.MeasureResult
    /* JADX INFO: renamed from: p */
    public void mo5798p() {
        this.measureResult.mo5798p();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m6534s(int delta) {
        if (this.remeasureNeeded || getVisibleItemsInfo().isEmpty() || this.firstVisibleItemIndices.length == 0 || this.firstVisibleItemScrollOffsets.length == 0) {
            return false;
        }
        int viewportEndOffset = getViewportEndOffset() - getAfterContentPadding();
        List visibleItemsInfo = getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i3 = 0;
        while (true) {
            if (i3 < size) {
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) visibleItemsInfo.get(i3);
                if (!lazyStaggeredGridMeasuredItem.getNonScrollableItem()) {
                    if ((lazyStaggeredGridMeasuredItem.m6540o() <= 0) == (lazyStaggeredGridMeasuredItem.m6540o() + delta <= 0)) {
                        if (lazyStaggeredGridMeasuredItem.m6540o() <= getViewportStartOffset()) {
                            if (delta < 0) {
                                if ((lazyStaggeredGridMeasuredItem.m6540o() + lazyStaggeredGridMeasuredItem.getMainAxisSizeWithSpacings()) - getViewportStartOffset() <= (-delta)) {
                                    return false;
                                }
                            } else if (getViewportStartOffset() - lazyStaggeredGridMeasuredItem.m6540o() <= delta) {
                                return false;
                            }
                        }
                        if (lazyStaggeredGridMeasuredItem.m6540o() + lazyStaggeredGridMeasuredItem.getMainAxisSizeWithSpacings() >= viewportEndOffset) {
                            if (delta < 0) {
                                if ((lazyStaggeredGridMeasuredItem.m6540o() + lazyStaggeredGridMeasuredItem.getMainAxisSizeWithSpacings()) - getViewportEndOffset() <= (-delta)) {
                                    return false;
                                }
                            } else if (getViewportEndOffset() - lazyStaggeredGridMeasuredItem.m6540o() <= delta) {
                                return false;
                            }
                        }
                        i3++;
                    }
                }
                return false;
            }
            int length = this.firstVisibleItemScrollOffsets.length;
            int[] iArr = new int[length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = this.firstVisibleItemScrollOffsets[i4] - delta;
            }
            this.firstVisibleItemScrollOffsets = iArr;
            List visibleItemsInfo2 = getVisibleItemsInfo();
            int size2 = visibleItemsInfo2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ((LazyStaggeredGridMeasuredItem) visibleItemsInfo2.get(i5)).m6539g(delta);
            }
            this.consumedScroll = delta;
            if (!this.canScrollForward && delta > 0) {
                this.canScrollForward = true;
            }
            return true;
        }
    }
}
