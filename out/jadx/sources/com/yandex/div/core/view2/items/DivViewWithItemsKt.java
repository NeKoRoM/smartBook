package com.yandex.div.core.view2.items;

import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div2.DivSizeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u001a%\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001d\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0011\u001a\u00020\u0010\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0014\u001a%\u0010\u0016\u001a\u00020\u0010\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\u0004*\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001c\u001a\u00020\u0004*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014\"$\u0010\u001f\u001a\u0004\u0018\u00010\u0018\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Landroidx/recyclerview/widget/RecyclerView;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/core/view2/items/Direction;", "direction", "", "i", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/yandex/div/core/view2/items/Direction;)I", "h", "", "g", "(Landroidx/recyclerview/widget/RecyclerView;)Z", "value", "Lcom/yandex/div2/DivSizeUnit;", "sizeUnit", "Landroid/util/DisplayMetrics;", "metrics", "", C13832nb.f102296q, "(Landroidx/recyclerview/widget/RecyclerView;ILcom/yandex/div2/DivSizeUnit;Landroid/util/DisplayMetrics;)V", "m", "(Landroidx/recyclerview/widget/RecyclerView;)I", "l", "o", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/util/DisplayMetrics;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", TtmlNode.TAG_P, "(Landroidx/recyclerview/widget/LinearLayoutManager;Lcom/yandex/div/core/view2/items/Direction;)I", "j", "itemCount", CampaignEx.JSON_KEY_AD_K, "(Landroidx/recyclerview/widget/RecyclerView;)Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivViewWithItemsKt {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f134107a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f134108b;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.PREVIOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.NEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f134107a = iArr;
            int[] iArr2 = new int[DivSizeUnit.values().length];
            try {
                iArr2[DivSizeUnit.PX.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DivSizeUnit.SP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DivSizeUnit.DP.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f134108b = iArr2;
        }
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m122467g(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManagerM122471k = m122471k(recyclerView);
        Integer numValueOf = linearLayoutManagerM122471k != null ? Integer.valueOf(linearLayoutManagerM122471k.getOrientation()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return recyclerView.canScrollHorizontally(1);
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return recyclerView.canScrollVertically(1);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static final int m122468h(RecyclerView recyclerView, Direction direction) {
        LinearLayoutManager linearLayoutManagerM122471k = m122471k(recyclerView);
        if (linearLayoutManagerM122471k == null) {
            return -1;
        }
        int i3 = WhenMappings.f134107a[direction.ordinal()];
        if (i3 == 1) {
            return linearLayoutManagerM122471k.findFirstCompletelyVisibleItemPosition();
        }
        if (i3 == 2) {
            return m122467g(recyclerView) ? linearLayoutManagerM122471k.findFirstCompletelyVisibleItemPosition() : linearLayoutManagerM122471k.findLastCompletelyVisibleItemPosition();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final int m122469i(RecyclerView recyclerView, Direction direction) {
        Integer numValueOf = Integer.valueOf(m122468h(recyclerView, direction));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        LinearLayoutManager linearLayoutManagerM122471k = m122471k(recyclerView);
        return linearLayoutManagerM122471k != null ? m122476p(linearLayoutManagerM122471k, direction) : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final int m122470j(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            return layoutManager.getItemCount();
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private static final LinearLayoutManager m122471k(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return (LinearLayoutManager) layoutManager;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final int m122472l(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManagerM122471k = m122471k(recyclerView);
        Integer numValueOf = linearLayoutManagerM122471k != null ? Integer.valueOf(linearLayoutManagerM122471k.getOrientation()) : null;
        return (numValueOf != null && numValueOf.intValue() == 0) ? recyclerView.computeHorizontalScrollOffset() : recyclerView.computeVerticalScrollOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final int m122473m(RecyclerView recyclerView) {
        int iComputeVerticalScrollRange;
        int paddingBottom;
        LinearLayoutManager linearLayoutManagerM122471k = m122471k(recyclerView);
        Integer numValueOf = linearLayoutManagerM122471k != null ? Integer.valueOf(linearLayoutManagerM122471k.getOrientation()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            iComputeVerticalScrollRange = (recyclerView.computeHorizontalScrollRange() - recyclerView.getWidth()) + recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            iComputeVerticalScrollRange = (recyclerView.computeVerticalScrollRange() - recyclerView.getHeight()) + recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return iComputeVerticalScrollRange + paddingBottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m122474n(RecyclerView recyclerView, int i3, DivSizeUnit divSizeUnit, DisplayMetrics displayMetrics) {
        int i4 = WhenMappings.f134108b[divSizeUnit.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                i3 = BaseDivViewExtensionsKt.m121385q0(Integer.valueOf(i3), displayMetrics);
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = BaseDivViewExtensionsKt.m121327I(Integer.valueOf(i3), displayMetrics);
            }
        }
        LinearLayoutManager linearLayoutManagerM122471k = m122471k(recyclerView);
        if (linearLayoutManagerM122471k == null) {
            return;
        }
        int orientation = linearLayoutManagerM122471k.getOrientation();
        if (orientation == 0) {
            recyclerView.smoothScrollBy(i3 - recyclerView.computeHorizontalScrollOffset(), 0);
        } else {
            if (orientation != 1) {
                return;
            }
            recyclerView.smoothScrollBy(0, i3 - recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m122475o(RecyclerView recyclerView, DisplayMetrics displayMetrics) {
        m122474n(recyclerView, m122473m(recyclerView), DivSizeUnit.PX, displayMetrics);
    }

    /* JADX INFO: renamed from: p */
    private static final int m122476p(LinearLayoutManager linearLayoutManager, Direction direction) {
        int i3 = WhenMappings.f134107a[direction.ordinal()];
        if (i3 == 1) {
            return linearLayoutManager.findLastVisibleItemPosition();
        }
        if (i3 == 2) {
            return linearLayoutManager.findFirstVisibleItemPosition();
        }
        throw new NoWhenBranchMatchedException();
    }
}
