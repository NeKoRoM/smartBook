package com.kursx.smartbook.search;

import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.search.databinding.ItemSearchTextBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/search/SearchTextHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "textPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/Colors;Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/search/SearchItem;", "searchItem", "", "f", "(Lcom/kursx/smartbook/search/SearchItem;)V", "l", "Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/search/databinding/ItemSearchTextBinding;", "m", "Lcom/kursx/smartbook/search/databinding/ItemSearchTextBinding;", "binding", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SearchTextHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemSearchTextBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTextHolder(TextPreferences textPreferences, Colors colors, ViewGroup parent) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f114294c));
        Intrinsics.m151744j(textPreferences, "textPreferences");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(parent, "parent");
        this.colors = colors;
        ItemSearchTextBinding itemSearchTextBindingM105984a = ItemSearchTextBinding.m105984a(this.itemView);
        Intrinsics.m151743i(itemSearchTextBindingM105984a, "bind(...)");
        this.binding = itemSearchTextBindingM105984a;
        TextView text = itemSearchTextBindingM105984a.f114370b;
        Intrinsics.m151743i(text, "text");
        TextPreferencesKt.m108915a(text, textPreferences);
    }

    /* JADX INFO: renamed from: f */
    public final void m105979f(SearchItem searchItem) {
        Intrinsics.m151744j(searchItem, "searchItem");
        String query = searchItem.getQuery();
        String text = searchItem.getText();
        SpannableString spannableString = new SpannableString(searchItem.getText());
        int iK0 = StringsKt.m158035k0(text, query, 0, true, 2, null);
        do {
            spannableString.setSpan(new BackgroundColorSpan(this.colors.m108901e(ViewExtensionsKt.m108792m(this))), iK0, query.length() + iK0, 33);
            iK0 = StringsKt.m158027g0(text, query, iK0 + 1, true);
        } while (iK0 != -1);
        this.binding.f114370b.setText(spannableString, TextView.BufferType.SPANNABLE);
    }
}
