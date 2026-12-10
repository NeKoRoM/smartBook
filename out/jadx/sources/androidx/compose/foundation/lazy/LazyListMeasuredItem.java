package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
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
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0015\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0016¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020%2\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020%2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\b¢\u0006\u0004\b1\u00102J\u001d\u00106\u001a\u00020%2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010ER\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010>R\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00109R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00109R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00109R\u001a\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010K\u001a\u0004\bN\u0010MR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR \u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bQ\u0010J\u001a\u0004\bA\u0010RR$\u0010U\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bT\u00109\u001a\u0004\b8\u0010;R\u001a\u0010W\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00109\u001a\u0004\bV\u0010;R\u001a\u0010X\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b(\u00109\u001a\u0004\bO\u0010;R\u001a\u0010Y\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b+\u00109\u001a\u0004\bG\u0010;R\u001a\u0010[\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u00109\u001a\u0004\bI\u0010;R\u0017\u0010]\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\\\u00109\u001a\u0004\bF\u0010;R\"\u0010`\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010>\u001a\u0004\bT\u0010@\"\u0004\bC\u0010_R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00109R\u0016\u0010c\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00109R\u0016\u0010e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u00109R\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010k\u001a\u00020\u0003*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010jR\u0018\u0010m\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010lR\u0014\u0010n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010;\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006o"}, m150671d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "", "index", "", "Landroidx/compose/ui/layout/Placeable;", "placeables", "", "isVertical", "Landroidx/compose/ui/Alignment$Horizontal;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "verticalAlignment", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "reverseLayout", "beforeContentPadding", "afterContentPadding", "spacing", "Landroidx/compose/ui/unit/IntOffset;", "visualOffset", "", C14170v8.h.f104159W, "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Landroidx/compose/ui/unit/Constraints;", "constraints", "<init>", "(ILjava/util/List;ZLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "l", "(I)Ljava/lang/Object;", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "h", "(IIII)V", "r", "(III)V", "mainAxisLayoutSize", "s", "(I)V", "m", "(I)J", "delta", "updateAnimations", "c", "(IZ)V", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "scope", "isLookingAhead", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Z)V", "a", "I", "getIndex", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "Z", "f", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/Alignment$Horizontal;", "e", "Landroidx/compose/ui/Alignment$Vertical;", "Landroidx/compose/ui/unit/LayoutDirection;", "g", "i", "j", CampaignEx.JSON_KEY_AD_K, "J", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "getContentType", C13832nb.f102296q, "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "o", "()J", "<set-?>", TtmlNode.TAG_P, "offset", "getSize", "size", "lane", TtmlNode.TAG_SPAN, "t", "mainAxisSizeWithSpacings", "u", "crossAxisSize", "v", "(Z)V", "nonScrollableItem", "w", "x", "minMainAxisOffset", "y", "maxMainAxisOffset", "", "z", "[I", "placeableOffsets", "(J)I", "mainAxis", "(Landroidx/compose/ui/layout/Placeable;)I", "mainAxisSize", "placeablesCount", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListMeasuredItem implements LazyListItemInfo, LazyLayoutMeasuredItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List placeables;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Alignment.Horizontal horizontalAlignment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Alignment.Vertical verticalAlignment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LayoutDirection layoutDirection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int spacing;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Object contentType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final LazyLayoutItemAnimator animator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int offset;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final int lane;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final int span;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private boolean nonScrollableItem;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private int mainAxisLayoutSize;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private int minMainAxisOffset;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private int maxMainAxisOffset;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final int[] placeableOffsets;

    private LazyListMeasuredItem(int i3, List list, boolean z2, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z3, int i4, int i5, int i6, long j3, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j4) {
        this.index = i3;
        this.placeables = list;
        this.isVertical = z2;
        this.horizontalAlignment = horizontal;
        this.verticalAlignment = vertical;
        this.layoutDirection = layoutDirection;
        this.reverseLayout = z3;
        this.beforeContentPadding = i4;
        this.afterContentPadding = i5;
        this.spacing = i6;
        this.visualOffset = j3;
        this.key = obj;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j4;
        this.span = 1;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int height = 0;
        int iMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Placeable placeable = (Placeable) list.get(i7);
            height += getIsVertical() ? placeable.getHeight() : placeable.getWidth();
            iMax = Math.max(iMax, !getIsVertical() ? placeable.getHeight() : placeable.getWidth());
        }
        this.size = height;
        this.mainAxisSizeWithSpacings = RangesKt.m151903d(getSize() + this.spacing, 0);
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
    }

    public /* synthetic */ LazyListMeasuredItem(int i3, List list, boolean z2, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z3, int i4, int i5, int i6, long j3, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, list, z2, horizontal, vertical, layoutDirection, z3, i4, i5, i6, j3, obj, obj2, lazyLayoutItemAnimator, j4);
    }

    /* JADX INFO: renamed from: j */
    private final int m5804j(long j3) {
        return getIsVertical() ? IntOffset.m23602i(j3) : IntOffset.m23601h(j3);
    }

    /* JADX INFO: renamed from: o */
    private final int m5805o(Placeable placeable) {
        return getIsVertical() ? placeable.getHeight() : placeable.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getOffset() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: b */
    public int mo5806b() {
        return this.placeables.size();
    }

    /* JADX INFO: renamed from: c */
    public final void m5807c(int delta, boolean updateAnimations) {
        if (getNonScrollableItem()) {
            return;
        }
        this.offset = getOffset() + delta;
        int length = this.placeableOffsets.length;
        for (int i3 = 0; i3 < length; i3++) {
            if ((getIsVertical() && i3 % 2 == 1) || (!getIsVertical() && i3 % 2 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i3] = iArr[i3] + delta;
            }
        }
        if (updateAnimations) {
            int iMo5806b = mo5806b();
            for (int i4 = 0; i4 < iMo5806b; i4++) {
                LazyLayoutItemAnimation lazyLayoutItemAnimationM6221e = this.animator.m6221e(getKey(), i4);
                if (lazyLayoutItemAnimationM6221e != null) {
                    long rawOffset = lazyLayoutItemAnimationM6221e.getRawOffset();
                    int iM23601h = getIsVertical() ? IntOffset.m23601h(rawOffset) : Integer.valueOf(IntOffset.m23601h(rawOffset) + delta).intValue();
                    boolean isVertical = getIsVertical();
                    int iM23602i = IntOffset.m23602i(rawOffset);
                    if (isVertical) {
                        iM23602i += delta;
                    }
                    lazyLayoutItemAnimationM6221e.m6187J(IntOffsetKt.m23610a(iM23601h, iM23602i));
                }
            }
        }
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

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    public int getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: h */
    public void mo5812h(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        m5820r(mainAxisOffset, layoutWidth, layoutHeight);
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
        int[] iArr = this.placeableOffsets;
        int i3 = index * 2;
        return IntOffsetKt.m23610a(iArr[i3], iArr[i3 + 1]);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: n, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    /* JADX INFO: renamed from: q */
    public final void m5819q(Placeable.PlacementScope scope, boolean isLookingAhead) {
        GraphicsLayer layer;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int iMo5806b = mo5806b();
        for (int i3 = 0; i3 < iMo5806b; i3++) {
            Placeable placeable = (Placeable) this.placeables.get(i3);
            int iM5805o = this.minMainAxisOffset - m5805o(placeable);
            int i4 = this.maxMainAxisOffset;
            long jMo5816m = mo5816m(i3);
            LazyLayoutItemAnimation lazyLayoutItemAnimationM6221e = this.animator.m6221e(getKey(), i3);
            if (lazyLayoutItemAnimationM6221e != null) {
                if (isLookingAhead) {
                    lazyLayoutItemAnimationM6221e.m6185F(jMo5816m);
                } else {
                    if (!IntOffset.m23600g(lazyLayoutItemAnimationM6221e.getLookaheadOffset(), LazyLayoutItemAnimation.INSTANCE.m6203a())) {
                        jMo5816m = lazyLayoutItemAnimationM6221e.getLookaheadOffset();
                    }
                    long jM23605l = IntOffset.m23605l(jMo5816m, lazyLayoutItemAnimationM6221e.m6195r());
                    if ((m5804j(jMo5816m) <= iM5805o && m5804j(jM23605l) <= iM5805o) || (m5804j(jMo5816m) >= i4 && m5804j(jM23605l) >= i4)) {
                        lazyLayoutItemAnimationM6221e.m6191n();
                    }
                    jMo5816m = jM23605l;
                }
                layer = lazyLayoutItemAnimationM6221e.getLayer();
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                jMo5816m = IntOffsetKt.m23610a(getIsVertical() ? IntOffset.m23601h(jMo5816m) : (this.mainAxisLayoutSize - IntOffset.m23601h(jMo5816m)) - m5805o(placeable), getIsVertical() ? (this.mainAxisLayoutSize - IntOffset.m23602i(jMo5816m)) - m5805o(placeable) : IntOffset.m23602i(jMo5816m));
            }
            long jM23605l2 = IntOffset.m23605l(jMo5816m, this.visualOffset);
            if (!isLookingAhead && lazyLayoutItemAnimationM6221e != null) {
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

    /* JADX INFO: renamed from: r */
    public final void m5820r(int mainAxisOffset, int layoutWidth, int layoutHeight) {
        int width;
        this.offset = mainAxisOffset;
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        List list = this.placeables;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Placeable placeable = (Placeable) list.get(i3);
            int i4 = i3 * 2;
            if (getIsVertical()) {
                int[] iArr = this.placeableOffsets;
                Alignment.Horizontal horizontal = this.horizontalAlignment;
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i4] = horizontal.mo16924a(placeable.getWidth(), layoutWidth, this.layoutDirection);
                this.placeableOffsets[i4 + 1] = mainAxisOffset;
                width = placeable.getHeight();
            } else {
                int[] iArr2 = this.placeableOffsets;
                iArr2[i4] = mainAxisOffset;
                int i5 = i4 + 1;
                Alignment.Vertical vertical = this.verticalAlignment;
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr2[i5] = vertical.mo16925a(placeable.getHeight(), layoutHeight);
                width = placeable.getWidth();
            }
            mainAxisOffset += width;
        }
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX INFO: renamed from: s */
    public final void m5821s(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }
}
