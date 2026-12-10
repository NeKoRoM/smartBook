package com.kursx.smartbook.store;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.view.LayoutViewHolder;
import com.kursx.smartbook.store.holder.DividerHolder;
import com.kursx.smartbook.store.holder.StoreProductHolder;
import com.kursx.smartbook.store.holder.StoreSubListHolder;
import com.kursx.smartbook.store.holder.StoreTranslatorHolder;
import com.kursx.smartbook.store.holder.SubscriptionTypeViewHolder;
import com.kursx.smartbook.store.holder.TextTranslatorsHolder;
import com.kursx.smartbook.store.p223vm.StoreViewModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", "viewModel", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lkotlin/Function1;", "Lcom/kursx/smartbook/store/StoreItem$PageItem;", "", "onClick", "Lkotlin/Function0;", "showRestrictedAccess", "<init>", "(Lcom/kursx/smartbook/store/vm/StoreViewModel;Lcom/kursx/smartbook/prefs/Preferences;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "Lcom/kursx/smartbook/store/StoreItem;", "items", TtmlNode.TAG_P, "(Ljava/util/List;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lkotlin/jvm/functions/Function1;", "m", "Lkotlin/jvm/functions/Function0;", C13832nb.f102296q, "Ljava/util/List;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class StoreAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StoreViewModel viewModel;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 onClick;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function0 showRestrictedAccess;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private List items;

    public StoreAdapter(StoreViewModel viewModel, Preferences prefs, Function1 onClick, Function0 showRestrictedAccess) {
        Intrinsics.m151744j(viewModel, "viewModel");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(onClick, "onClick");
        Intrinsics.m151744j(showRestrictedAccess, "showRestrictedAccess");
        this.viewModel = viewModel;
        this.prefs = prefs;
        this.onClick = onClick;
        this.showRestrictedAccess = showRestrictedAccess;
        this.items = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m109388l(StoreAdapter storeAdapter, StoreProductHolder storeProductHolder, View view) {
        Function1 function1 = storeAdapter.onClick;
        List list = storeAdapter.items;
        Integer numM108801v = ViewExtensionsKt.m108801v(storeProductHolder);
        if (numM108801v != null) {
            Object obj = list.get(numM108801v.intValue());
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.store.StoreItem.PageItem");
            function1.invoke((StoreItem.PageItem) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m109389m(StoreAdapter storeAdapter, TextTranslatorsHolder textTranslatorsHolder, View view) {
        Function1 function1 = storeAdapter.onClick;
        List list = storeAdapter.items;
        Integer numM108801v = ViewExtensionsKt.m108801v(textTranslatorsHolder);
        if (numM108801v != null) {
            Object obj = list.get(numM108801v.intValue());
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.store.StoreItem.PageItem");
            function1.invoke((StoreItem.PageItem) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m109390n(StoreAdapter storeAdapter, StoreTranslatorHolder storeTranslatorHolder, View view) {
        Function1 function1 = storeAdapter.onClick;
        List list = storeAdapter.items;
        Integer numM108801v = ViewExtensionsKt.m108801v(storeTranslatorHolder);
        if (numM108801v != null) {
            Object obj = list.get(numM108801v.intValue());
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.store.StoreItem.PageItem");
            function1.invoke((StoreItem.PageItem) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m109391o(StoreAdapter storeAdapter, View view) {
        storeAdapter.showRestrictedAccess.invoke();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        StoreItem storeItem = (StoreItem) this.items.get(position);
        if (storeItem instanceof StoreItem.ProductItem) {
            return 0;
        }
        if (storeItem instanceof StoreItem.SubTitle) {
            return 1;
        }
        if (storeItem instanceof StoreItem.TextTranslators) {
            return 2;
        }
        if (storeItem instanceof StoreItem.Translator) {
            return 3;
        }
        if (storeItem instanceof StoreItem.Divider) {
            return 4;
        }
        if (storeItem instanceof StoreItem.SubscriptionType) {
            return 5;
        }
        if (storeItem instanceof StoreItem.RestrictedAccessType) {
            return 6;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof StoreProductHolder) {
            Object obj = this.items.get(position);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.store.StoreItem.ProductItem");
            ((StoreProductHolder) holder).m109564f((StoreItem.ProductItem) obj);
        } else if (holder instanceof StoreSubListHolder) {
            Object obj2 = this.items.get(position);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.store.StoreItem.SubTitle");
            ((StoreSubListHolder) holder).m109565f((StoreItem.SubTitle) obj2);
        } else if (holder instanceof StoreTranslatorHolder) {
            Object obj3 = this.items.get(position);
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type com.kursx.smartbook.store.StoreItem.Translator");
            ((StoreTranslatorHolder) holder).m109566f((StoreItem.Translator) obj3);
        } else if (holder instanceof TextTranslatorsHolder) {
            Object obj4 = this.items.get(position);
            Intrinsics.m151742h(obj4, "null cannot be cast to non-null type com.kursx.smartbook.store.StoreItem.TextTranslators");
            ((TextTranslatorsHolder) holder).m109580f((StoreItem.TextTranslators) obj4);
        } else if (holder instanceof SubscriptionTypeViewHolder) {
            ((SubscriptionTypeViewHolder) holder).m109576n(this.viewModel.getPurchasesChecker());
        }
        Object obj5 = this.items.get(position);
        StoreItem.PageItem pageItem = obj5 instanceof StoreItem.PageItem ? (StoreItem.PageItem) obj5 : null;
        if (pageItem != null) {
            holder.itemView.setBackgroundColor(ContextCompat.getColor(ViewExtensionsKt.m108792m(holder), pageItem.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String()));
            if (pageItem.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String() == com.kursx.smartbook.res.R.color.f114176A) {
                View viewFindViewById = holder.itemView.findViewById(R.id.f119061v);
                Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
                ViewExtensionsKt.m108797r(viewFindViewById);
            } else {
                View viewFindViewById2 = holder.itemView.findViewById(R.id.f119061v);
                Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
                ViewExtensionsKt.m108795p(viewFindViewById2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        switch (viewType) {
            case 0:
                final StoreProductHolder storeProductHolder = new StoreProductHolder(parent);
                storeProductHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        StoreAdapter.m109388l(this.f119417b, storeProductHolder, view);
                    }
                });
                return storeProductHolder;
            case 1:
                return new StoreSubListHolder(parent);
            case 2:
                final TextTranslatorsHolder textTranslatorsHolder = new TextTranslatorsHolder(parent, this.prefs);
                textTranslatorsHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        StoreAdapter.m109389m(this.f119419b, textTranslatorsHolder, view);
                    }
                });
                return textTranslatorsHolder;
            case 3:
                final StoreTranslatorHolder storeTranslatorHolder = new StoreTranslatorHolder(parent);
                storeTranslatorHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        StoreAdapter.m109390n(this.f119421b, storeTranslatorHolder, view);
                    }
                });
                return storeTranslatorHolder;
            case 4:
                return new DividerHolder(parent);
            case 5:
                return new SubscriptionTypeViewHolder(parent, this.viewModel);
            case 6:
                LayoutViewHolder layoutViewHolder = new LayoutViewHolder(parent, R.layout.f119070e);
                layoutViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        StoreAdapter.m109391o(this.f119423b, view);
                    }
                });
                return layoutViewHolder;
            default:
                throw new IllegalArgumentException("Unknown viewType: " + viewType);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m109392p(List items) {
        Intrinsics.m151744j(items, "items");
        this.items = items;
        notifyDataSetChanged();
    }
}
