package com.yandex.div.core.view2.divs.pager;

import android.util.SparseArray;
import android.view.ViewGroup;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.divs.DivCollectionAdapter;
import com.yandex.div.internal.core.DivItemBuilderResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001HBK\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0015H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0015H\u0014¢\u0006\u0004\b(\u0010\u0019J\u0017\u0010)\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0015H\u0014¢\u0006\u0004\b)\u0010\u0019J\u001f\u0010,\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0015H\u0014¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010=R\"\u0010B\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b?\u0010#\"\u0004\bA\u0010\u0019R*\u0010G\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00109\u001a\u0004\b8\u0010D\"\u0004\bE\u0010F¨\u0006I"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/DivPagerAdapter;", "Lcom/yandex/div/core/view2/divs/DivCollectionAdapter;", "Lcom/yandex/div/core/view2/divs/pager/DivPagerViewHolder;", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "items", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Landroid/util/SparseArray;", "", "pageTranslations", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Lcom/yandex/div/core/state/DivStatePath;", "path", "", "accessibilityEnabled", "<init>", "(Ljava/util/List;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/DivBinder;Landroid/util/SparseArray;Lcom/yandex/div/core/view2/DivViewCreator;Lcom/yandex/div/core/state/DivStatePath;Z)V", "", "originalPosition", "", "y", "(I)V", "visibleItemIndex", "x", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "A", "(Landroid/view/ViewGroup;I)Lcom/yandex/div/core/view2/divs/pager/DivPagerViewHolder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "z", "(Lcom/yandex/div/core/view2/divs/pager/DivPagerViewHolder;I)V", "o", "m", "positionStart", "itemCount", C13832nb.f102296q, "(II)V", TtmlNode.TAG_P, "Lcom/yandex/div/core/view2/BindingContext;", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div/core/view2/DivBinder;", "r", "Landroid/util/SparseArray;", "s", "Lcom/yandex/div/core/view2/DivViewCreator;", "t", "Lcom/yandex/div/core/state/DivStatePath;", "u", "Z", "Lkotlin/collections/AbstractList;", "v", "Lkotlin/collections/AbstractList;", "()Lkotlin/collections/AbstractList;", "itemsToShow", "w", "I", "C", "orientation", "value", "()Z", "B", "(Z)V", "infiniteScrollEnabled", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivPagerAdapter extends DivCollectionAdapter<DivPagerViewHolder> {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final BindingContext bindingContext;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DivBinder divBinder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final SparseArray pageTranslations;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final DivStatePath path;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final boolean accessibilityEnabled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final AbstractList itemsToShow;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private int orientation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean infiniteScrollEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivPagerAdapter(List items, BindingContext bindingContext, DivBinder divBinder, SparseArray pageTranslations, DivViewCreator viewCreator, DivStatePath path, boolean z2) {
        super(items);
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(bindingContext, "bindingContext");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(pageTranslations, "pageTranslations");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(path, "path");
        this.bindingContext = bindingContext;
        this.divBinder = divBinder;
        this.pageTranslations = pageTranslations;
        this.viewCreator = viewCreator;
        this.path = path;
        this.accessibilityEnabled = z2;
        this.itemsToShow = new AbstractList<DivItemBuilderResult>() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerAdapter$itemsToShow$1
            /* JADX INFO: renamed from: a */
            public /* bridge */ boolean m122110a(DivItemBuilderResult divItemBuilderResult) {
                return super.contains(divItemBuilderResult);
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public DivItemBuilderResult get(int index) {
                if (!this.f133727b.getInfiniteScrollEnabled()) {
                    return (DivItemBuilderResult) this.f133727b.getVisibleItems().get(index);
                }
                int size = (this.f133727b.getVisibleItems().size() + index) - 2;
                int size2 = this.f133727b.getVisibleItems().size();
                int i3 = size % size2;
                return (DivItemBuilderResult) this.f133727b.getVisibleItems().get(i3 + (size2 & (((i3 ^ size2) & ((-i3) | i3)) >> 31)));
            }

            @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                if (obj instanceof DivItemBuilderResult) {
                    return m122110a((DivItemBuilderResult) obj);
                }
                return false;
            }

            /* JADX INFO: renamed from: d */
            public /* bridge */ int m122112d(DivItemBuilderResult divItemBuilderResult) {
                return super.indexOf(divItemBuilderResult);
            }

            /* JADX INFO: renamed from: f */
            public /* bridge */ int m122113f(DivItemBuilderResult divItemBuilderResult) {
                return super.lastIndexOf(divItemBuilderResult);
            }

            @Override // kotlin.collections.AbstractCollection
            public int getSize() {
                return this.f133727b.getVisibleItems().size() + (this.f133727b.getInfiniteScrollEnabled() ? 4 : 0);
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (obj instanceof DivItemBuilderResult) {
                    return m122112d((DivItemBuilderResult) obj);
                }
                return -1;
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (obj instanceof DivItemBuilderResult) {
                    return m122113f((DivItemBuilderResult) obj);
                }
                return -1;
            }
        };
    }

    /* JADX INFO: renamed from: y */
    private final void m122101y(int originalPosition) {
        if (originalPosition >= 0 && originalPosition < 2) {
            notifyItemRangeChanged(getVisibleItems().size() + originalPosition, 2 - originalPosition);
            return;
        }
        int size = getVisibleItems().size() - 2;
        if (originalPosition >= getVisibleItems().size() || size > originalPosition) {
            return;
        }
        notifyItemRangeChanged((originalPosition - getVisibleItems().size()) + 2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public DivPagerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        DivPagerPageLayout divPagerPageLayout = new DivPagerPageLayout(this.bindingContext.getDivView().getContext(), new Function0<Integer>() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerAdapter$onCreateViewHolder$view$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(this.f133728g.getOrientation());
            }
        });
        divPagerPageLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new DivPagerViewHolder(this.bindingContext, divPagerPageLayout, this.divBinder, this.viewCreator, this.path, this.accessibilityEnabled);
    }

    /* JADX INFO: renamed from: B */
    public final void m122103B(boolean z2) {
        if (this.infiniteScrollEnabled == z2) {
            return;
        }
        this.infiniteScrollEnabled = z2;
        notifyItemRangeChanged(0, getItemCount());
    }

    /* JADX INFO: renamed from: C */
    public final void m122104C(int i3) {
        this.orientation = i3;
    }

    @Override // com.yandex.div.core.view2.divs.VisibilityAwareAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemsToShow.size();
    }

    @Override // com.yandex.div.core.view2.divs.VisibilityAwareAdapter
    /* JADX INFO: renamed from: m */
    protected void mo122027m(int position) {
        if (!this.infiniteScrollEnabled) {
            notifyItemInserted(position);
        } else {
            notifyItemInserted(position + 2);
            m122101y(position);
        }
    }

    @Override // com.yandex.div.core.view2.divs.VisibilityAwareAdapter
    /* JADX INFO: renamed from: n */
    protected void mo122028n(int positionStart, int itemCount) {
        if (!this.infiniteScrollEnabled) {
            notifyItemRangeInserted(positionStart, itemCount);
        } else {
            notifyItemRangeInserted(positionStart + 2, itemCount);
            m122101y(positionStart);
        }
    }

    @Override // com.yandex.div.core.view2.divs.VisibilityAwareAdapter
    /* JADX INFO: renamed from: o */
    protected void mo122029o(int position) {
        if (!this.infiniteScrollEnabled) {
            notifyItemRemoved(position);
        } else {
            notifyItemRemoved(position + 2);
            m122101y(position);
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getInfiniteScrollEnabled() {
        return this.infiniteScrollEnabled;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final AbstractList getItemsToShow() {
        return this.itemsToShow;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: x */
    public final int m122108x(int visibleItemIndex) {
        return visibleItemIndex + (this.infiniteScrollEnabled ? 2 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(DivPagerViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) this.itemsToShow.get(position);
        holder.m122151g(this.bindingContext.m120944c(divItemBuilderResult.m123282d()), divItemBuilderResult.m123281c(), position);
        Float f3 = (Float) this.pageTranslations.get(position);
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            if (this.orientation == 0) {
                holder.itemView.setTranslationX(fFloatValue);
            } else {
                holder.itemView.setTranslationY(fFloatValue);
            }
        }
    }
}
