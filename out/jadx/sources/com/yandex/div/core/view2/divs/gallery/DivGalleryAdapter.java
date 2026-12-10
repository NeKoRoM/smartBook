package com.yandex.div.core.view2.divs.gallery;

import android.view.ViewGroup;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.divs.DivCollectionAdapter;
import com.yandex.div.core.widget.DivViewWrapper;
import com.yandex.div.internal.core.DivItemBuilderResult;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bm\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00126\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-RD\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00103R\u0016\u00106\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00105¨\u00067"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/DivGalleryAdapter;", "Lcom/yandex/div/core/view2/divs/DivCollectionAdapter;", "Lcom/yandex/div/core/view2/divs/gallery/DivGalleryViewHolder;", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "items", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "itemView", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "", "itemStateBinder", "Lcom/yandex/div/core/state/DivStatePath;", "path", "<init>", "(Ljava/util/List;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/DivBinder;Lcom/yandex/div/core/view2/DivViewCreator;Lkotlin/jvm/functions/Function2;Lcom/yandex/div/core/state/DivStatePath;)V", "holder", "w", "(Lcom/yandex/div/core/view2/divs/gallery/DivGalleryViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "v", "(Landroid/view/ViewGroup;I)Lcom/yandex/div/core/view2/divs/gallery/DivGalleryViewHolder;", C14170v8.h.f104147L, "", "getItemId", "(I)J", "u", "(Lcom/yandex/div/core/view2/divs/gallery/DivGalleryViewHolder;I)V", TtmlNode.TAG_P, "Lcom/yandex/div/core/view2/BindingContext;", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div/core/view2/DivBinder;", "r", "Lcom/yandex/div/core/view2/DivViewCreator;", "s", "Lkotlin/jvm/functions/Function2;", "t", "Lcom/yandex/div/core/state/DivStatePath;", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "ids", "J", "lastItemId", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivGalleryAdapter extends DivCollectionAdapter<DivGalleryViewHolder> {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final BindingContext bindingContext;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DivBinder divBinder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Function2 itemStateBinder;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final DivStatePath path;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final WeakHashMap ids;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private long lastItemId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivGalleryAdapter(List items, BindingContext bindingContext, DivBinder divBinder, DivViewCreator viewCreator, Function2 itemStateBinder, DivStatePath path) {
        super(items);
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(bindingContext, "bindingContext");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(itemStateBinder, "itemStateBinder");
        Intrinsics.m151744j(path, "path");
        this.bindingContext = bindingContext;
        this.divBinder = divBinder;
        this.viewCreator = viewCreator;
        this.itemStateBinder = itemStateBinder;
        this.path = path;
        this.ids = new WeakHashMap();
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) getVisibleItems().get(position);
        Long l2 = (Long) this.ids.get(divItemBuilderResult);
        if (l2 != null) {
            return l2.longValue();
        }
        long j3 = this.lastItemId;
        this.lastItemId = 1 + j3;
        this.ids.put(divItemBuilderResult, Long.valueOf(j3));
        return j3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(DivGalleryViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) getVisibleItems().get(position);
        holder.m122078f(this.bindingContext.m120944c(divItemBuilderResult.m123282d()), divItemBuilderResult.m123281c(), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public DivGalleryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new DivGalleryViewHolder(new DivViewWrapper(this.bindingContext.getDivView().getContext(), null, 0, 6, null), this.divBinder, this.viewCreator, this.itemStateBinder, this.path);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(DivGalleryViewHolder holder) {
        Intrinsics.m151744j(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.m122079h();
    }
}
