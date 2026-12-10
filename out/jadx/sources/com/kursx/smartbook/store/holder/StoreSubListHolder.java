package com.kursx.smartbook.store.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.store.R;
import com.kursx.smartbook.store.StoreItem;
import com.kursx.smartbook.store.databinding.ItemStoreSubtitleBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/store/holder/StoreSubListHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/store/StoreItem$SubTitle;", "item", "", "f", "(Lcom/kursx/smartbook/store/StoreItem$SubTitle;)V", "Lcom/kursx/smartbook/store/databinding/ItemStoreSubtitleBinding;", "l", "Lcom/kursx/smartbook/store/databinding/ItemStoreSubtitleBinding;", "binding", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class StoreSubListHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemStoreSubtitleBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreSubListHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119071f, parent, false));
        Intrinsics.m151744j(parent, "parent");
        ItemStoreSubtitleBinding itemStoreSubtitleBindingM109556a = ItemStoreSubtitleBinding.m109556a(this.itemView);
        Intrinsics.m151743i(itemStoreSubtitleBindingM109556a, "bind(...)");
        this.binding = itemStoreSubtitleBindingM109556a;
    }

    /* JADX INFO: renamed from: f */
    public final void m109565f(StoreItem.SubTitle item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f119368b.setText(item.getTitle());
        TextView textView = this.binding.f119368b;
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), item.getColorRes()));
    }
}
