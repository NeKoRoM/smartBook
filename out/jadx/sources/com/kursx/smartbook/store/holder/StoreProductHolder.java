package com.kursx.smartbook.store.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.store.R;
import com.kursx.smartbook.store.StoreItem;
import com.kursx.smartbook.store.databinding.ItemProductBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/store/holder/StoreProductHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/store/StoreItem$ProductItem;", "item", "", "f", "(Lcom/kursx/smartbook/store/StoreItem$ProductItem;)V", "Lcom/kursx/smartbook/store/databinding/ItemProductBinding;", "l", "Lcom/kursx/smartbook/store/databinding/ItemProductBinding;", "binding", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StoreProductHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemProductBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreProductHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119069d, parent, false));
        Intrinsics.m151744j(parent, "parent");
        ItemProductBinding itemProductBindingM109553a = ItemProductBinding.m109553a(this.itemView);
        Intrinsics.m151743i(itemProductBindingM109553a, "bind(...)");
        this.binding = itemProductBindingM109553a;
    }

    /* JADX INFO: renamed from: f */
    public final void m109564f(StoreItem.ProductItem item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f119365f.setText(item.getTitle());
        this.binding.f119361b.setText(item.getShortDescription());
        this.binding.f119362c.setImageResource(item.getImage());
        ImageView next = this.binding.f119363d;
        Intrinsics.m151743i(next, "next");
        next.setVisibility(item.getVideo() != null || item.getVideoLink() != null ? 0 : 8);
    }
}
