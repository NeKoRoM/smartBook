package com.kursx.smartbook.chapters.statistics;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.chapters.R;
import com.kursx.smartbook.chapters.databinding.ItemBookStatisticsBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/statistics/BookStatisticsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/chapters/databinding/ItemBookStatisticsBinding;", "l", "Lcom/kursx/smartbook/chapters/databinding/ItemBookStatisticsBinding;", "f", "()Lcom/kursx/smartbook/chapters/databinding/ItemBookStatisticsBinding;", "binding", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookStatisticsHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemBookStatisticsBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookStatisticsHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f106787d, parent, false));
        Intrinsics.m151744j(parent, "parent");
        ItemBookStatisticsBinding itemBookStatisticsBindingM100868a = ItemBookStatisticsBinding.m100868a(this.itemView);
        Intrinsics.m151743i(itemBookStatisticsBindingM100868a, "bind(...)");
        this.binding = itemBookStatisticsBindingM100868a;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ItemBookStatisticsBinding getBinding() {
        return this.binding;
    }
}
