package com.kursx.smartbook.chapters.statistics;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/statistics/BookStatisticsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/chapters/statistics/BookStatisticsHolder;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/chapters/statistics/BookStatisticsItem;", "Lkotlin/collections/ArrayList;", "items", "<init>", "(Ljava/util/ArrayList;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "i", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/chapters/statistics/BookStatisticsHolder;", "holder", C14170v8.h.f104147L, "", "h", "(Lcom/kursx/smartbook/chapters/statistics/BookStatisticsHolder;I)V", "getItemCount", "()I", "j", "Ljava/util/ArrayList;", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookStatisticsAdapter extends RecyclerView.Adapter<BookStatisticsHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ArrayList items;

    public BookStatisticsAdapter(ArrayList items) {
        Intrinsics.m151744j(items, "items");
        this.items = items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BookStatisticsHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.getBinding().f106841b.setImageResource(((BookStatisticsItem) this.items.get(position)).getImage());
        holder.getBinding().f106842c.setText(((BookStatisticsItem) this.items.get(position)).getTitle());
        holder.getBinding().f106843d.setText(((BookStatisticsItem) this.items.get(position)).getValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public BookStatisticsHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new BookStatisticsHolder(parent);
    }
}
