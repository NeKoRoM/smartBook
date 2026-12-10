package com.kursx.smartbook.translation.google;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.databinding.ItemCategoryBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/CategoryHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Landroid/view/ViewGroup;)V", "", "item", "", "f", "(Ljava/lang/String;)V", "Lcom/kursx/smartbook/translation/databinding/ItemCategoryBinding;", "l", "Lcom/kursx/smartbook/translation/databinding/ItemCategoryBinding;", "binding", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class CategoryHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemCategoryBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryHolder(TextPreferences textPreferences, ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119849f, parent, false));
        Intrinsics.m151744j(parent, "parent");
        ItemCategoryBinding itemCategoryBindingM110234a = ItemCategoryBinding.m110234a(this.itemView);
        Intrinsics.m151743i(itemCategoryBindingM110234a, "bind(...)");
        this.binding = itemCategoryBindingM110234a;
        TextView text = itemCategoryBindingM110234a.f120228b;
        Intrinsics.m151743i(text, "text");
        TextPreferencesKt.m108915a(text, textPreferences);
    }

    /* JADX INFO: renamed from: f */
    public final void m110435f(String item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f120228b.setText(item);
    }
}
