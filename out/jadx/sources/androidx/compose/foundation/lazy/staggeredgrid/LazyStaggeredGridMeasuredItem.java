package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13588if;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"J/\u0010'\u001a\u00020 2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010-\u001a\u00020 2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020 2\u0006\u00101\u001a\u00020\u0003¢\u0006\u0004\b2\u00100J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\r\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u00109R\u001a\u0010\u000e\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bF\u00109R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00107R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00107R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\bG\u0010=R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR \u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\b@\u0010LR\"\u0010P\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010A\u001a\u0004\bM\u0010C\"\u0004\bN\u0010OR\u0017\u0010R\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u00107\u001a\u0004\bQ\u00109R\u001a\u0010S\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bJ\u00109R\u0017\u0010V\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bU\u00109R\u0016\u0010\u001f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00107R\u0016\u0010X\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00107R\u0016\u0010Y\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00107R\"\u0010Z\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010A\u001a\u0004\bW\u0010C\"\u0004\bD\u0010OR \u0010\\\u001a\u00020[8\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bN\u0010K\u001a\u0004\b6\u0010LR*\u0010^\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020\u001a8\u0016@RX\u0096\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b/\u0010K\u001a\u0004\b>\u0010LR\u0018\u0010\u001d\u001a\u00020\u0003*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010_R\u0014\u0010`\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00109R\u0011\u0010#\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bT\u00109\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006a"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "", "index", "", C14170v8.h.f104159W, "", "Landroidx/compose/ui/layout/Placeable;", "placeables", "", "isVertical", "spacing", "lane", TtmlNode.TAG_SPAN, "beforeContentPadding", "afterContentPadding", "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Landroidx/compose/ui/unit/Constraints;", "constraints", "<init>", "(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "l", "(I)Ljava/lang/Object;", "Landroidx/compose/ui/unit/IntOffset;", "m", "(I)J", "mainAxis", "crossAxis", "mainAxisLayoutSize", "", "s", "(III)V", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "h", "(IIII)V", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "scope", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "context", "r", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;)V", "u", "(I)V", "delta", "g", "", "toString", "()Ljava/lang/String;", "a", "I", "getIndex", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "c", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "f", "()Z", "e", C13832nb.f102296q, "i", "getContentType", "j", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", CampaignEx.JSON_KEY_AD_K, "J", "()J", CampaignEx.JSON_KEY_AD_Q, "t", "(Z)V", C13588if.f100689k, "getMainAxisSize", "mainAxisSize", "mainAxisSizeWithSpacings", "o", "getCrossAxisSize", "crossAxisSize", TtmlNode.TAG_P, "minMainAxisOffset", "maxMainAxisOffset", "nonScrollableItem", "Landroidx/compose/ui/unit/IntSize;", "size", "<set-?>", "offset", "(J)I", "placeablesCount", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridMeasuredItem implements LazyStaggeredGridItemInfo, LazyLayoutMeasuredItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List placeables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int lane;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int span;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Object contentType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LazyLayoutItemAnimator animator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean isVisible;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int mainAxisSize;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int mainAxisLayoutSize;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int minMainAxisOffset;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int maxMainAxisOffset;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean nonScrollableItem;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long offset;

    private LazyStaggeredGridMeasuredItem(int i3, Object obj, List list, boolean z2, int i4, int i5, int i6, int i7, int i8, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j3) {
        Integer numValueOf;
        this.index = i3;
        this.key = obj;
        this.placeables = list;
        this.isVertical = z2;
        this.lane = i5;
        this.span = i6;
        this.beforeContentPadding = i7;
        this.afterContentPadding = i8;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j3;
        int i9 = 1;
        this.isVisible = true;
        Integer num = null;
        if (!list.isEmpty()) {
            Placeable placeable = (Placeable) list.get(0);
            numValueOf = Integer.valueOf(getIsVertical() ? placeable.getHeight() : placeable.getWidth());
            int iP = CollectionsKt.m151044p(list);
            if (1 <= iP) {
                int i10 = 1;
                while (true) {
                    Placeable placeable2 = (Placeable) list.get(i10);
                    Integer numValueOf2 = Integer.valueOf(getIsVertical() ? placeable2.getHeight() : placeable2.getWidth());
                    numValueOf = numValueOf2.compareTo(numValueOf) > 0 ? numValueOf2 : numValueOf;
                    if (i10 == iP) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        this.mainAxisSize = iIntValue;
        this.mainAxisSizeWithSpacings = RangesKt.m151903d(iIntValue + i4, 0);
        List list2 = this.placeables;
        if (!list2.isEmpty()) {
            Placeable placeable3 = (Placeable) list2.get(0);
            Integer numValueOf3 = Integer.valueOf(getIsVertical() ? placeable3.getWidth() : placeable3.getHeight());
            int iP2 = CollectionsKt.m151044p(list2);
            if (1 <= iP2) {
                while (true) {
                    Placeable placeable4 = (Placeable) list2.get(i9);
                    Integer numValueOf4 = Integer.valueOf(getIsVertical() ? placeable4.getWidth() : placeable4.getHeight());
                    numValueOf3 = numValueOf4.compareTo(numValueOf3) > 0 ? numValueOf4 : numValueOf3;
                    if (i9 == iP2) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            num = numValueOf3;
        }
        int iIntValue2 = num != null ? num.intValue() : 0;
        this.crossAxisSize = iIntValue2;
        this.mainAxisLayoutSize = -1;
        this.size = getIsVertical() ? IntSizeKt.m23642a(iIntValue2, this.mainAxisSize) : IntSizeKt.m23642a(this.mainAxisSize, iIntValue2);
        this.offset = IntOffset.INSTANCE.m23609a();
    }

    public /* synthetic */ LazyStaggeredGridMeasuredItem(int i3, Object obj, List list, boolean z2, int i4, int i5, int i6, int i7, int i8, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, obj, list, z2, i4, i5, i6, i7, i8, obj2, lazyLayoutItemAnimator, j3);
    }

    /* JADX INFO: renamed from: j */
    private final int m6538j(long j3) {
        return getIsVertical() ? IntOffset.m23602i(j3) : IntOffset.m23601h(j3);
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: b */
    public int mo5806b() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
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

    /* JADX INFO: renamed from: g */
    public final void m6539g(int delta) {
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

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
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
        if (getIsVertical()) {
            layoutWidth = layoutHeight;
        }
        m6544s(mainAxisOffset, crossAxisOffset, layoutWidth);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getSpan() {
        return this.span;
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
    public final int m6540o() {
        return !getIsVertical() ? IntOffset.m23601h(getOffset()) : IntOffset.m23602i(getOffset());
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: r */
    public final void m6543r(Placeable.PlacementScope scope, LazyStaggeredGridMeasureContext context) {
        GraphicsLayer layer;
        if (this.mainAxisLayoutSize == -1) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list = this.placeables;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Placeable placeable = (Placeable) list.get(i3);
            int height = this.minMainAxisOffset - (getIsVertical() ? placeable.getHeight() : placeable.getWidth());
            int i4 = this.maxMainAxisOffset;
            long offset = getOffset();
            LazyLayoutItemAnimation lazyLayoutItemAnimationM6221e = this.animator.m6221e(getKey(), i3);
            if (lazyLayoutItemAnimationM6221e != null) {
                long jM23605l = IntOffset.m23605l(offset, lazyLayoutItemAnimationM6221e.m6195r());
                if ((m6538j(offset) <= height && m6538j(jM23605l) <= height) || (m6538j(offset) >= i4 && m6538j(jM23605l) >= i4)) {
                    lazyLayoutItemAnimationM6221e.m6191n();
                }
                layer = lazyLayoutItemAnimationM6221e.getLayer();
                offset = jM23605l;
            } else {
                layer = null;
            }
            if (context.getReverseLayout()) {
                offset = IntOffsetKt.m23610a(getIsVertical() ? IntOffset.m23601h(offset) : (this.mainAxisLayoutSize - IntOffset.m23601h(offset)) - (getIsVertical() ? placeable.getHeight() : placeable.getWidth()), getIsVertical() ? (this.mainAxisLayoutSize - IntOffset.m23602i(offset)) - (getIsVertical() ? placeable.getHeight() : placeable.getWidth()) : IntOffset.m23602i(offset));
            }
            long jM23605l2 = IntOffset.m23605l(offset, context.getContentOffset());
            if (lazyLayoutItemAnimationM6221e != null) {
                lazyLayoutItemAnimationM6221e.m6184E(jM23605l2);
            }
            if (layer != null) {
                Placeable.PlacementScope.m19804u(scope, placeable, jM23605l2, layer, 0.0f, 4, null);
            } else {
                Placeable.PlacementScope.m19803t(scope, placeable, jM23605l2, 0.0f, null, 6, null);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m6544s(int mainAxis, int crossAxis, int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
        this.offset = getIsVertical() ? IntOffsetKt.m23610a(crossAxis, mainAxis) : IntOffsetKt.m23610a(mainAxis, crossAxis);
    }

    /* JADX INFO: renamed from: t */
    public final void m6545t(boolean z2) {
        this.isVisible = z2;
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m6546u(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }
}
