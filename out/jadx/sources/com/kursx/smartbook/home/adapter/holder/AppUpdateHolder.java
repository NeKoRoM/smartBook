package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.AppUpdateHolder;
import com.kursx.smartbook.home.databinding.ItemAppUpdateBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/AppUpdateHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onUpdate", "onSkip", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$AppUpdate;", "item", "j", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$AppUpdate;)V", "Lcom/kursx/smartbook/home/databinding/ItemAppUpdateBinding;", "l", "Lcom/kursx/smartbook/home/databinding/ItemAppUpdateBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AppUpdateHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemAppUpdateBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateHolder(ViewGroup parent, final Function1 onUpdate, final Function1 onSkip) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109772c));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onUpdate, "onUpdate");
        Intrinsics.m151744j(onSkip, "onSkip");
        ItemAppUpdateBinding itemAppUpdateBindingM103249a = ItemAppUpdateBinding.m103249a(this.itemView);
        Intrinsics.m151743i(itemAppUpdateBindingM103249a, "bind(...)");
        this.binding = itemAppUpdateBindingM103249a;
        itemAppUpdateBindingM103249a.f109955e.setOnClickListener(new View.OnClickListener() { // from class: n0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppUpdateHolder.m103185h(this.f183478b, onUpdate, view);
            }
        });
        itemAppUpdateBindingM103249a.f109953c.setOnClickListener(new View.OnClickListener() { // from class: n0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppUpdateHolder.m103186i(onSkip, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103185h(AppUpdateHolder appUpdateHolder, Function1 function1, View view) {
        ProgressBar progress = appUpdateHolder.binding.f109952b;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108797r(progress);
        TextView update = appUpdateHolder.binding.f109955e;
        Intrinsics.m151743i(update, "update");
        ViewExtensionsKt.m108795p(update);
        TextView skip = appUpdateHolder.binding.f109953c;
        Intrinsics.m151743i(skip, "skip");
        ViewExtensionsKt.m108795p(skip);
        Integer numM108801v = ViewExtensionsKt.m108801v(appUpdateHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m103186i(Function1 function1, AppUpdateHolder appUpdateHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(appUpdateHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m103187j(HomeAdapterItem.AppUpdate item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f109954d.setText(item.getText());
    }
}
