package com.kursx.smartbook.search;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.search.databinding.ItemSearchChapterBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/search/SearchChapterHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "textPreferences", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/search/SearchItem;", "searchItem", "", "f", "(Lcom/kursx/smartbook/search/SearchItem;)V", "Lcom/kursx/smartbook/search/databinding/ItemSearchChapterBinding;", "l", "Lcom/kursx/smartbook/search/databinding/ItemSearchChapterBinding;", "binding", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SearchChapterHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemSearchChapterBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchChapterHolder(TextPreferences textPreferences, ViewGroup parent) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f114293b));
        Intrinsics.m151744j(textPreferences, "textPreferences");
        Intrinsics.m151744j(parent, "parent");
        ItemSearchChapterBinding itemSearchChapterBindingM105982a = ItemSearchChapterBinding.m105982a(this.itemView);
        Intrinsics.m151743i(itemSearchChapterBindingM105982a, "bind(...)");
        this.binding = itemSearchChapterBindingM105982a;
        TextView chapter = itemSearchChapterBindingM105982a.f114368b;
        Intrinsics.m151743i(chapter, "chapter");
        TextPreferencesKt.m108915a(chapter, textPreferences);
        itemSearchChapterBindingM105982a.f114368b.setTypeface(textPreferences.getTypeface(), 1);
        TextView textView = itemSearchChapterBindingM105982a.f114368b;
        textView.setTextSize(0, textView.getTextSize() * 1.1f);
    }

    /* JADX INFO: renamed from: f */
    public final void m105940f(SearchItem searchItem) {
        Intrinsics.m151744j(searchItem, "searchItem");
        this.binding.f114368b.setText(searchItem.getText());
    }
}
