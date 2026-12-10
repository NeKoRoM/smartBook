package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.holder.PushPermissionHolder;
import com.kursx.smartbook.home.databinding.ItemPushesBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fR&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/PushPermissionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function2;", "", "", "", "onCheckChanged", "Lkotlin/Function1;", "onClickClose", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "l", "Lkotlin/jvm/functions/Function2;", "m", "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/home/databinding/ItemPushesBinding;", C13832nb.f102296q, "Lcom/kursx/smartbook/home/databinding/ItemPushesBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PushPermissionHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function2 onCheckChanged;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 onClickClose;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ItemPushesBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionHolder(ViewGroup parent, Function2 onCheckChanged, Function1 onClickClose) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109779j));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onCheckChanged, "onCheckChanged");
        Intrinsics.m151744j(onClickClose, "onClickClose");
        this.onCheckChanged = onCheckChanged;
        this.onClickClose = onClickClose;
        ItemPushesBinding itemPushesBindingM103262a = ItemPushesBinding.m103262a(this.itemView);
        Intrinsics.m151743i(itemPushesBindingM103262a, "bind(...)");
        this.binding = itemPushesBindingM103262a;
        itemPushesBindingM103262a.f109997c.setText(com.kursx.smartbook.shared.R.string.f117581N4);
        itemPushesBindingM103262a.f109996b.setOnClickListener(new View.OnClickListener() { // from class: n0.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PushPermissionHolder.m103221h(this.f183502b, view);
            }
        });
        itemPushesBindingM103262a.f109997c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: n0.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                PushPermissionHolder.m103222i(this.f183503a, compoundButton, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103221h(PushPermissionHolder pushPermissionHolder, View view) {
        Function1 function1 = pushPermissionHolder.onClickClose;
        Integer numM108801v = ViewExtensionsKt.m108801v(pushPermissionHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m103222i(PushPermissionHolder pushPermissionHolder, CompoundButton compoundButton, boolean z2) {
        Function2 function2 = pushPermissionHolder.onCheckChanged;
        Integer numM108801v = ViewExtensionsKt.m108801v(pushPermissionHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, Boolean.valueOf(z2));
        }
    }
}
