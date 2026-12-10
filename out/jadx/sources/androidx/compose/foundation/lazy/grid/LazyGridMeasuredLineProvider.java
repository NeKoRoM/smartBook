package androidx.compose.foundation.lazy.grid;

import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\"\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006+"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "", "", "isVertical", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "slots", "", "gridItemsCount", "spaceBetweenLines", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "spanLayoutProvider", "<init>", "(ZLandroidx/compose/foundation/lazy/grid/LazyGridSlots;IILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;)V", "startSlot", TtmlNode.TAG_SPAN, "Landroidx/compose/ui/unit/Constraints;", "a", "(II)J", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "lineIndex", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "c", "(I)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "items", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "spans", "mainAxisSpacing", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;Ljava/util/List;I)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "Z", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "I", "e", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "f", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class LazyGridMeasuredLineProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LazyGridSlots slots;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int gridItemsCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int spaceBetweenLines;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LazyGridMeasuredItemProvider measuredItemProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LazyGridSpanLayoutProvider spanLayoutProvider;

    public LazyGridMeasuredLineProvider(boolean z2, LazyGridSlots lazyGridSlots, int i3, int i4, LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider) {
        this.isVertical = z2;
        this.slots = lazyGridSlots;
        this.gridItemsCount = i3;
        this.spaceBetweenLines = i4;
        this.measuredItemProvider = lazyGridMeasuredItemProvider;
        this.spanLayoutProvider = lazyGridSpanLayoutProvider;
    }

    /* JADX INFO: renamed from: a */
    public final long m6023a(int startSlot, int span) {
        int i3;
        if (span == 1) {
            i3 = this.slots.getSizes()[startSlot];
        } else {
            int i4 = (span + startSlot) - 1;
            i3 = (this.slots.getPositions()[i4] + this.slots.getSizes()[i4]) - this.slots.getPositions()[startSlot];
        }
        int iD = RangesKt.m151903d(i3, 0);
        return this.isVertical ? Constraints.INSTANCE.m23529e(iD) : Constraints.INSTANCE.m23528d(iD);
    }

    /* JADX INFO: renamed from: b */
    public abstract LazyGridMeasuredLine mo5981b(int index, LazyGridMeasuredItem[] items, List spans, int mainAxisSpacing);

    /* JADX INFO: renamed from: c */
    public final LazyGridMeasuredLine m6024c(int lineIndex) {
        LazyGridSpanLayoutProvider.LineConfiguration lineConfigurationM6047c = this.spanLayoutProvider.m6047c(lineIndex);
        int size = lineConfigurationM6047c.getSpans().size();
        int i3 = (size == 0 || lineConfigurationM6047c.getFirstItemIndex() + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = new LazyGridMeasuredItem[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            int iM5914d = GridItemSpan.m5914d(((GridItemSpan) lineConfigurationM6047c.getSpans().get(i5)).getPackedValue());
            LazyGridMeasuredItem lazyGridMeasuredItemM6015d = this.measuredItemProvider.m6015d(lineConfigurationM6047c.getFirstItemIndex() + i5, m6023a(i4, iM5914d), i4, iM5914d, i3);
            i4 += iM5914d;
            Unit unit = Unit.f175455a;
            lazyGridMeasuredItemArr[i5] = lazyGridMeasuredItemM6015d;
        }
        return mo5981b(lineIndex, lazyGridMeasuredItemArr, lineConfigurationM6047c.getSpans(), i3);
    }

    /* JADX INFO: renamed from: d */
    public final int m6025d(int index) {
        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider = this.spanLayoutProvider;
        return lazyGridSpanLayoutProvider.m6052i(index, lazyGridSpanLayoutProvider.getSlotsPerLine());
    }
}
