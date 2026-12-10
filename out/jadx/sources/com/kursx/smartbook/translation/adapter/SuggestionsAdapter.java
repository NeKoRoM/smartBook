package com.kursx.smartbook.translation.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.server.reverso.ReversoResponse;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.view.RecyclerViewHolder;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.adapter.SuggestionsAdapter;
import com.kursx.smartbook.translation.databinding.ItemClickableWordBinding;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\n2\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter$SuggestionHolder;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "Lcom/kursx/smartbook/server/reverso/ReversoResponse$Suggestion;", "suggestions", "Lkotlin/Function1;", "", "", "translateWordCallback", "<init>", "(Lcom/kursx/smartbook/shared/preferences/Colors;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter$SuggestionHolder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter$SuggestionHolder;I)V", "j", "Lcom/kursx/smartbook/shared/preferences/Colors;", "Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "SuggestionHolder", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SuggestionsAdapter extends RecyclerView.Adapter<SuggestionHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List suggestions;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 translateWordCallback;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter$SuggestionHolder;", "Lcom/kursx/smartbook/shared/view/RecyclerViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/translation/adapter/SuggestionsAdapter;Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/translation/databinding/ItemClickableWordBinding;", "m", "Lcom/kursx/smartbook/translation/databinding/ItemClickableWordBinding;", "h", "()Lcom/kursx/smartbook/translation/databinding/ItemClickableWordBinding;", "binding", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public final class SuggestionHolder extends RecyclerViewHolder {

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final ItemClickableWordBinding binding;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ SuggestionsAdapter f120146n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuggestionHolder(final SuggestionsAdapter suggestionsAdapter, ViewGroup parent) {
            super(parent, R.layout.f119850g);
            Intrinsics.m151744j(parent, "parent");
            this.f120146n = suggestionsAdapter;
            ItemClickableWordBinding itemClickableWordBindingM110236a = ItemClickableWordBinding.m110236a(this.itemView);
            Intrinsics.m151743i(itemClickableWordBindingM110236a, "bind(...)");
            this.binding = itemClickableWordBindingM110236a;
            itemClickableWordBindingM110236a.f120231c.setTextColor(suggestionsAdapter.colors.m108899c(ViewExtensionsKt.m108792m(this)));
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: b1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SuggestionsAdapter.SuggestionHolder.m110197g(this.f49663b, suggestionsAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final void m110197g(SuggestionHolder suggestionHolder, SuggestionsAdapter suggestionsAdapter, View view) {
            Integer numM108801v = ViewExtensionsKt.m108801v(suggestionHolder);
            if (numM108801v != null) {
                int iIntValue = numM108801v.intValue();
                ProgressBar progress = suggestionHolder.binding.f120230b;
                Intrinsics.m151743i(progress, "progress");
                ViewExtensionsKt.m108797r(progress);
                suggestionsAdapter.translateWordCallback.invoke(((ReversoResponse.Suggestion) suggestionsAdapter.suggestions.get(iIntValue)).getSuggestion());
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final ItemClickableWordBinding getBinding() {
            return this.binding;
        }
    }

    public SuggestionsAdapter(Colors colors, List suggestions, Function1 translateWordCallback) {
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(suggestions, "suggestions");
        Intrinsics.m151744j(translateWordCallback, "translateWordCallback");
        this.colors = colors;
        this.suggestions = suggestions;
        this.translateWordCallback = translateWordCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.suggestions.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SuggestionHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.getBinding().f120231c.setText(((ReversoResponse.Suggestion) this.suggestions.get(position)).getSuggestion());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public SuggestionHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new SuggestionHolder(this, parent);
    }
}
