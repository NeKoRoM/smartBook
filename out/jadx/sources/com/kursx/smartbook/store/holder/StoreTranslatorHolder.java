package com.kursx.smartbook.store.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.store.R;
import com.kursx.smartbook.store.StoreItem;
import com.kursx.smartbook.store.databinding.ItemWordTranslatorBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/store/holder/StoreTranslatorHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/store/StoreItem$Translator;", "item", "", "f", "(Lcom/kursx/smartbook/store/StoreItem$Translator;)V", "Lcom/kursx/smartbook/store/databinding/ItemWordTranslatorBinding;", "l", "Lcom/kursx/smartbook/store/databinding/ItemWordTranslatorBinding;", "binding", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class StoreTranslatorHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemWordTranslatorBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreTranslatorHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119074i, parent, false));
        Intrinsics.m151744j(parent, "parent");
        ItemWordTranslatorBinding itemWordTranslatorBindingM109562a = ItemWordTranslatorBinding.m109562a(this.itemView);
        Intrinsics.m151743i(itemWordTranslatorBindingM109562a, "bind(...)");
        this.binding = itemWordTranslatorBindingM109562a;
    }

    /* JADX INFO: renamed from: f */
    public final void m109566f(StoreItem.Translator item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f119390e.setText(item.getTitle());
        AppCompatImageView logo = this.binding.f119387b;
        Intrinsics.m151743i(logo, "logo");
        ViewExtensionsKt.m108773F(logo, Integer.valueOf(item.getImage()));
    }
}
