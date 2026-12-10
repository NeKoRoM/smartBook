package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010!J/\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J=\u0010+\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0003¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020&2\u0006\u00100\u001a\u00020\u0003¢\u0006\u0004\b1\u0010/J\u0015\u00104\u001a\u00020&2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bC\u00109R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010ER\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u00107R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00107R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010;\u001a\u0004\bL\u0010=R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010MR \u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b \u0010J\u001a\u0004\bB\u0010NR\u001a\u0010\u001a\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u00107\u001a\u0004\bO\u00109R\u001a\u0010\u001b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00107\u001a\u0004\bG\u00109R\u0017\u0010R\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bP\u00107\u001a\u0004\bQ\u00109R\u001a\u0010S\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u00107\u001a\u0004\bK\u00109R\u0016\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u00107R\u0016\u0010V\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00107R\u0016\u0010W\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00107R \u0010Y\u001a\u00020X8\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b+\u0010J\u001a\u0004\b6\u0010NR*\u0010[\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u00138\u0016@RX\u0096\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b.\u0010J\u001a\u0004\b>\u0010NR$\u0010)\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\\\u00107\u001a\u0004\bI\u00109R$\u0010*\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b]\u00107\u001a\u0004\bF\u00109R\"\u0010`\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010?\u001a\u0004\bU\u0010A\"\u0004\bD\u0010_R\u0018\u0010b\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010aR\u0018\u0010R\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010cR\u0014\u0010d\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00109\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006e"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "", "index", "", C14170v8.h.f104159W, "", "isVertical", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "beforeContentPadding", "afterContentPadding", "", "Landroidx/compose/ui/layout/Placeable;", "placeables", "Landroidx/compose/ui/unit/IntOffset;", "visualOffset", "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Landroidx/compose/ui/unit/Constraints;", "constraints", "lane", TtmlNode.TAG_SPAN, "<init>", "(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/LayoutDirection;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "l", "(I)Ljava/lang/Object;", "m", "(I)J", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "h", "(IIII)V", "row", "column", "u", "(IIIIII)V", "mainAxisLayoutSize", "v", "(I)V", "delta", "o", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "scope", "t", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;)V", "a", "I", "getIndex", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "c", "Z", "f", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCrossAxisSize", "e", "Landroidx/compose/ui/unit/LayoutDirection;", "g", "i", "Ljava/util/List;", "j", "J", CampaignEx.JSON_KEY_AD_K, "getContentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "()J", C13832nb.f102296q, TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "mainAxisSize", "mainAxisSizeWithSpacings", "r", "s", "minMainAxisOffset", "maxMainAxisOffset", "Landroidx/compose/ui/unit/IntSize;", "size", "<set-?>", "offset", "w", "x", "y", "(Z)V", "nonScrollableItem", "(J)I", "mainAxis", "(Landroidx/compose/ui/layout/Placeable;)I", "placeablesCount", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridMeasuredItem implements LazyGridItemInfo, LazyLayoutMeasuredItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LayoutDirection layoutDirection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List placeables;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Object contentType;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final LazyLayoutItemAnimator animator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int lane;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int span;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final int mainAxisSize;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int mainAxisLayoutSize;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int minMainAxisOffset;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int maxMainAxisOffset;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private long offset;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private int row;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private int column;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean nonScrollableItem;

    private LazyGridMeasuredItem(int i3, Object obj, boolean z2, int i4, int i5, boolean z3, LayoutDirection layoutDirection, int i6, int i7, List list, long j3, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j4, int i8, int i9) {
        this.index = i3;
        this.key = obj;
        this.isVertical = z2;
        this.crossAxisSize = i4;
        this.reverseLayout = z3;
        this.layoutDirection = layoutDirection;
        this.beforeContentPadding = i6;
        this.afterContentPadding = i7;
        this.placeables = list;
        this.visualOffset = j3;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j4;
        this.lane = i8;
        this.span = i9;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Placeable placeable = (Placeable) list.get(i10);
            iMax = Math.max(iMax, getIsVertical() ? placeable.getHeight() : placeable.getWidth());
        }
        this.mainAxisSize = iMax;
        this.mainAxisSizeWithSpacings = RangesKt.m151903d(iMax + i5, 0);
        this.size = getIsVertical() ? IntSizeKt.m23642a(this.crossAxisSize, iMax) : IntSizeKt.m23642a(iMax, this.crossAxisSize);
        this.offset = IntOffset.INSTANCE.m23609a();
        this.row = -1;
        this.column = -1;
    }

    public /* synthetic */ LazyGridMeasuredItem(int i3, Object obj, boolean z2, int i4, int i5, boolean z3, LayoutDirection layoutDirection, int i6, int i7, List list, long j3, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j4, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, obj, z2, i4, i5, z3, layoutDirection, i6, i7, list, j3, obj2, lazyLayoutItemAnimator, j4, i8, i9);
    }

    /* JADX INFO: renamed from: p */
    private final int m6006p(long j3) {
        return getIsVertical() ? IntOffset.m23602i(j3) : IntOffset.m23601h(j3);
    }

    /* JADX INFO: renamed from: r */
    private final int m6007r(Placeable placeable) {
        return getIsVertical() ? placeable.getHeight() : placeable.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: b */
    public int mo5806b() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: c, reason: from getter */
    public long getOffset() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getConstraints() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: e */
    public void mo5809e(boolean z2) {
        this.nonScrollableItem = z2;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getIsVertical() {
        return this.isVertical;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getColumn() {
        return this.column;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: h */
    public void mo5812h(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        m6012u(mainAxisOffset, crossAxisOffset, layoutWidth, layoutHeight, -1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getSpan() {
        return this.span;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getRow() {
        return this.row;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: k, reason: from getter */
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: l */
    public Object mo5815l(int index) {
        return ((Placeable) this.placeables.get(index)).mo19638v();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: m */
    public long mo5816m(int index) {
        return getOffset();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: n, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    /* JADX INFO: renamed from: o */
    public final void m6008o(int delta) {
        if (getNonScrollableItem()) {
            return;
        }
        long offset = getOffset();
        int iM23601h = getIsVertical() ? IntOffset.m23601h(offset) : IntOffset.m23601h(offset) + delta;
        boolean isVertical = getIsVertical();
        int iM23602i = IntOffset.m23602i(offset);
        if (isVertical) {
            iM23602i += delta;
        }
        this.offset = IntOffsetKt.m23610a(iM23601h, iM23602i);
        int iMo5806b = mo5806b();
        for (int i3 = 0; i3 < iMo5806b; i3++) {
            LazyLayoutItemAnimation lazyLayoutItemAnimationM6221e = this.animator.m6221e(getKey(), i3);
            if (lazyLayoutItemAnimationM6221e != null) {
                long rawOffset = lazyLayoutItemAnimationM6221e.getRawOffset();
                int iM23601h2 = getIsVertical() ? IntOffset.m23601h(rawOffset) : Integer.valueOf(IntOffset.m23601h(rawOffset) + delta).intValue();
                boolean isVertical2 = getIsVertical();
                int iM23602i2 = IntOffset.m23602i(rawOffset);
                if (isVertical2) {
                    iM23602i2 += delta;
                }
                lazyLayoutItemAnimationM6221e.m6187J(IntOffsetKt.m23610a(iM23601h2, iM23602i2));
            }
        }
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    /* JADX INFO: renamed from: t */
    public final void m6011t(Placeable.PlacementScope scope) {
        GraphicsLayer layer;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int iMo5806b = mo5806b();
        for (int i3 = 0; i3 < iMo5806b; i3++) {
            Placeable placeable = (Placeable) this.placeables.get(i3);
            int iM6007r = this.minMainAxisOffset - m6007r(placeable);
            int i4 = this.maxMainAxisOffset;
            long offset = getOffset();
            LazyLayoutItemAnimation lazyLayoutItemAnimationM6221e = this.animator.m6221e(getKey(), i3);
            if (lazyLayoutItemAnimationM6221e != null) {
                long jM23605l = IntOffset.m23605l(offset, lazyLayoutItemAnimationM6221e.m6195r());
                if ((m6006p(offset) <= iM6007r && m6006p(jM23605l) <= iM6007r) || (m6006p(offset) >= i4 && m6006p(jM23605l) >= i4)) {
                    lazyLayoutItemAnimationM6221e.m6191n();
                }
                layer = lazyLayoutItemAnimationM6221e.getLayer();
                offset = jM23605l;
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                offset = IntOffsetKt.m23610a(getIsVertical() ? IntOffset.m23601h(offset) : (this.mainAxisLayoutSize - IntOffset.m23601h(offset)) - m6007r(placeable), getIsVertical() ? (this.mainAxisLayoutSize - IntOffset.m23602i(offset)) - m6007r(placeable) : IntOffset.m23602i(offset));
            }
            long jM23605l2 = IntOffset.m23605l(offset, this.visualOffset);
            if (lazyLayoutItemAnimationM6221e != null) {
                lazyLayoutItemAnimationM6221e.m6184E(jM23605l2);
            }
            if (getIsVertical()) {
                if (layer != null) {
                    Placeable.PlacementScope.m19793A(scope, placeable, jM23605l2, layer, 0.0f, 4, null);
                } else {
                    Placeable.PlacementScope.m19806z(scope, placeable, jM23605l2, 0.0f, null, 6, null);
                }
            } else if (layer != null) {
                Placeable.PlacementScope.m19804u(scope, placeable, jM23605l2, layer, 0.0f, 4, null);
            } else {
                Placeable.PlacementScope.m19803t(scope, placeable, jM23605l2, 0.0f, null, 6, null);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m6012u(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight, int row, int column) {
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        if (!getIsVertical()) {
            layoutWidth = layoutHeight;
        }
        if (getIsVertical() && this.layoutDirection == LayoutDirection.Rtl) {
            crossAxisOffset = (layoutWidth - crossAxisOffset) - this.crossAxisSize;
        }
        this.offset = getIsVertical() ? IntOffsetKt.m23610a(crossAxisOffset, mainAxisOffset) : IntOffsetKt.m23610a(mainAxisOffset, crossAxisOffset);
        this.row = row;
        this.column = column;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX INFO: renamed from: v */
    public final void m6013v(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }
}
