package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001:\u0002)*B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017JZ\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, m150671d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks;", "", "", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflow", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "constraints", "maxLines", "mainAxisSpacing", "crossAxisSpacing", "<init>", "(ILandroidx/compose/foundation/layout/FlowLayoutOverflowState;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "wrapInfo", "", "hasNext", "lastContentLineIndex", "totalCrossAxisSize", "leftOverMainAxis", "nextIndexInLine", "Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "a", "(Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;ZIIII)Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "nextItemHasNext", "Landroidx/collection/IntIntPair;", "leftOver", "nextSize", "lineIndex", "currentLineCrossAxisSize", "isWrappingRound", "isEllipsisWrap", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZIJLandroidx/collection/IntIntPair;IIIZZ)Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "I", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "c", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "WrapEllipsisInfo", "WrapInfo", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowLayoutBuildingBlocks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int maxItemsInMainAxis;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FlowLayoutOverflowState overflow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int mainAxisSpacing;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int crossAxisSpacing;

    /* JADX INFO: loaded from: classes.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapEllipsisInfo;", "", "Landroidx/compose/ui/layout/Measurable;", "ellipsis", "Landroidx/compose/ui/layout/Placeable;", "placeable", "Landroidx/collection/IntIntPair;", "ellipsisSize", "", "placeEllipsisOnLastContentLine", "<init>", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/ui/layout/Placeable;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/layout/Measurable;", "()Landroidx/compose/ui/layout/Measurable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/layout/Placeable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/layout/Placeable;", "c", "J", "()J", "Z", "()Z", "e", "(Z)V", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class WrapEllipsisInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Measurable ellipsis;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Placeable placeable;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final long ellipsisSize;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean placeEllipsisOnLastContentLine;

        private WrapEllipsisInfo(Measurable measurable, Placeable placeable, long j3, boolean z2) {
            this.ellipsis = measurable;
            this.placeable = placeable;
            this.ellipsisSize = j3;
            this.placeEllipsisOnLastContentLine = z2;
        }

        public /* synthetic */ WrapEllipsisInfo(Measurable measurable, Placeable placeable, long j3, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(measurable, placeable, j3, (i3 & 8) != 0 ? true : z2, null);
        }

        public /* synthetic */ WrapEllipsisInfo(Measurable measurable, Placeable placeable, long j3, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
            this(measurable, placeable, j3, z2);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Measurable getEllipsis() {
            return this.ellipsis;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getEllipsisSize() {
            return this.ellipsisSize;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getPlaceEllipsisOnLastContentLine() {
            return this.placeEllipsisOnLastContentLine;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Placeable getPlaceable() {
            return this.placeable;
        }

        /* JADX INFO: renamed from: e */
        public final void m5183e(boolean z2) {
            this.placeEllipsisOnLastContentLine = z2;
        }
    }

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/foundation/layout/FlowLayoutBuildingBlocks$WrapInfo;", "", "", "isLastItemInLine", "isLastItemInContainer", "<init>", "(ZZ)V", "a", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class WrapInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean isLastItemInLine;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean isLastItemInContainer;

        public WrapInfo(boolean z2, boolean z3) {
            this.isLastItemInLine = z2;
            this.isLastItemInContainer = z3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsLastItemInContainer() {
            return this.isLastItemInContainer;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsLastItemInLine() {
            return this.isLastItemInLine;
        }
    }

    private FlowLayoutBuildingBlocks(int i3, FlowLayoutOverflowState flowLayoutOverflowState, long j3, int i4, int i5, int i6) {
        this.maxItemsInMainAxis = i3;
        this.overflow = flowLayoutOverflowState;
        this.constraints = j3;
        this.maxLines = i4;
        this.mainAxisSpacing = i5;
        this.crossAxisSpacing = i6;
    }

    public /* synthetic */ FlowLayoutBuildingBlocks(int i3, FlowLayoutOverflowState flowLayoutOverflowState, long j3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, flowLayoutOverflowState, j3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: a */
    public final WrapEllipsisInfo m5177a(WrapInfo wrapInfo, boolean hasNext, int lastContentLineIndex, int totalCrossAxisSize, int leftOverMainAxis, int nextIndexInLine) {
        WrapEllipsisInfo wrapEllipsisInfoM5223e;
        if (!wrapInfo.getIsLastItemInContainer() || (wrapEllipsisInfoM5223e = this.overflow.m5223e(hasNext, lastContentLineIndex, totalCrossAxisSize)) == null) {
            return null;
        }
        wrapEllipsisInfoM5223e.m5183e(lastContentLineIndex >= 0 && (nextIndexInLine == 0 || (leftOverMainAxis - IntIntPair.m2257e(wrapEllipsisInfoM5223e.getEllipsisSize()) >= 0 && nextIndexInLine < this.maxItemsInMainAxis)));
        return wrapEllipsisInfoM5223e;
    }

    /* JADX INFO: renamed from: b */
    public final WrapInfo m5178b(boolean nextItemHasNext, int nextIndexInLine, long leftOver, IntIntPair nextSize, int lineIndex, int totalCrossAxisSize, int currentLineCrossAxisSize, boolean isWrappingRound, boolean isEllipsisWrap) {
        int i3 = totalCrossAxisSize + currentLineCrossAxisSize;
        if (nextSize == null) {
            return new WrapInfo(true, true);
        }
        if (this.overflow.getType() != FlowLayoutOverflow.OverflowType.Visible && (lineIndex >= this.maxLines || IntIntPair.m2258f(leftOver) - IntIntPair.m2258f(nextSize.getPackedValue()) < 0)) {
            return new WrapInfo(true, true);
        }
        if (nextIndexInLine != 0 && (nextIndexInLine >= this.maxItemsInMainAxis || IntIntPair.m2257e(leftOver) - IntIntPair.m2257e(nextSize.getPackedValue()) < 0)) {
            return isWrappingRound ? new WrapInfo(true, true) : new WrapInfo(true, m5178b(nextItemHasNext, 0, IntIntPair.m2254b(Constraints.m23518l(this.constraints), (IntIntPair.m2258f(leftOver) - this.crossAxisSpacing) - currentLineCrossAxisSize), IntIntPair.m2253a(IntIntPair.m2254b(IntIntPair.m2257e(nextSize.getPackedValue()) - this.mainAxisSpacing, IntIntPair.m2258f(nextSize.getPackedValue()))), lineIndex + 1, i3, 0, true, false).getIsLastItemInContainer());
        }
        int iMax = totalCrossAxisSize + Math.max(currentLineCrossAxisSize, IntIntPair.m2258f(nextSize.getPackedValue()));
        IntIntPair intIntPairM5224f = isEllipsisWrap ? null : this.overflow.m5224f(nextItemHasNext, lineIndex, iMax);
        if (intIntPairM5224f != null) {
            intIntPairM5224f.getPackedValue();
            if (nextIndexInLine + 1 >= this.maxItemsInMainAxis || ((IntIntPair.m2257e(leftOver) - IntIntPair.m2257e(nextSize.getPackedValue())) - this.mainAxisSpacing) - IntIntPair.m2257e(intIntPairM5224f.getPackedValue()) < 0) {
                if (isEllipsisWrap) {
                    return new WrapInfo(true, true);
                }
                WrapInfo wrapInfoM5178b = m5178b(false, 0, IntIntPair.m2254b(Constraints.m23518l(this.constraints), (IntIntPair.m2258f(leftOver) - this.crossAxisSpacing) - Math.max(currentLineCrossAxisSize, IntIntPair.m2258f(nextSize.getPackedValue()))), intIntPairM5224f, lineIndex + 1, iMax, 0, true, true);
                return new WrapInfo(wrapInfoM5178b.getIsLastItemInContainer(), wrapInfoM5178b.getIsLastItemInContainer());
            }
        }
        return new WrapInfo(false, false);
    }
}
