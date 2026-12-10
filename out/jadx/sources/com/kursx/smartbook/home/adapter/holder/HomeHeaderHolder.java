package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.HomeHeaderHolder;
import com.kursx.smartbook.home.databinding.ItemMainHeaderBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/HomeHeaderHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onClick", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Header;", "item", "h", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Header;)V", "l", "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/home/databinding/ItemMainHeaderBinding;", "m", "Lcom/kursx/smartbook/home/databinding/ItemMainHeaderBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HomeHeaderHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 onClick;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemMainHeaderBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeHeaderHolder(ViewGroup parent, Function1 onClick) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109777h));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClick, "onClick");
        this.onClick = onClick;
        ItemMainHeaderBinding itemMainHeaderBindingM103258a = ItemMainHeaderBinding.m103258a(this.itemView);
        Intrinsics.m151743i(itemMainHeaderBindingM103258a, "bind(...)");
        this.binding = itemMainHeaderBindingM103258a;
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: n0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeHeaderHolder.m103202g(this.f183490b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m103202g(HomeHeaderHolder homeHeaderHolder, View view) {
        Function1 function1 = homeHeaderHolder.onClick;
        Integer numM108801v = ViewExtensionsKt.m108801v(homeHeaderHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m103203h(HomeAdapterItem.Header item) {
        Intrinsics.m151744j(item, "item");
        this.itemView.setClickable(item.getEvent() != null);
        LinearLayout button = this.binding.f109989b;
        Intrinsics.m151743i(button, "button");
        button.setVisibility(item.getButton().length() > 0 ? 0 : 8);
        this.binding.f109990c.setText(item.getButton());
        this.binding.f109991d.setText(item.getTitle());
    }
}
