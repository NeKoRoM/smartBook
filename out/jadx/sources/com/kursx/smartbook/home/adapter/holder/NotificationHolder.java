package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.NotificationHolder;
import com.kursx.smartbook.home.databinding.ItemNotificationBinding;
import com.kursx.smartbook.home.p216vm.HomeViewModelEvent;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/NotificationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onClose", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Notification;", "item", "i", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Notification;)V", "Lcom/kursx/smartbook/home/databinding/ItemNotificationBinding;", "l", "Lcom/kursx/smartbook/home/databinding/ItemNotificationBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NotificationHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemNotificationBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationHolder(ViewGroup parent, final Function1 onClose) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109778i));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClose, "onClose");
        ItemNotificationBinding itemNotificationBindingM103260a = ItemNotificationBinding.m103260a(this.itemView);
        Intrinsics.m151743i(itemNotificationBindingM103260a, "bind(...)");
        this.binding = itemNotificationBindingM103260a;
        itemNotificationBindingM103260a.f109993b.setOnClickListener(new View.OnClickListener() { // from class: n0.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationHolder.m103216h(onClose, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103216h(Function1 function1, NotificationHolder notificationHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(notificationHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m103217j(HomeAdapterItem.Notification notification, String str, View view) {
        notification.getOnEvent().invoke(new HomeViewModelEvent.OnClickOpenUrl(str));
    }

    /* JADX INFO: renamed from: i */
    public final void m103218i(final HomeAdapterItem.Notification item) {
        Intrinsics.m151744j(item, "item");
        final String link = item.getNotification().getLink();
        if (link != null) {
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: n0.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotificationHolder.m103217j(item, link, view);
                }
            });
        } else {
            this.itemView.setOnClickListener(null);
        }
        this.binding.f109994c.setText(item.getNotification().getDescription());
    }
}
