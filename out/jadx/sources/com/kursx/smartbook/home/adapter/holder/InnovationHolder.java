package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.InnovationHolder;
import com.kursx.smartbook.home.databinding.ItemUpdateBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/InnovationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onOpen", "onClose", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Innovation;", "item", "j", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Innovation;)V", "l", "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/home/databinding/ItemUpdateBinding;", "m", "Lcom/kursx/smartbook/home/databinding/ItemUpdateBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InnovationHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 onClose;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemUpdateBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnovationHolder(ViewGroup parent, final Function1 onOpen, Function1 onClose) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109782m));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onOpen, "onOpen");
        Intrinsics.m151744j(onClose, "onClose");
        this.onClose = onClose;
        ItemUpdateBinding itemUpdateBindingM103268a = ItemUpdateBinding.m103268a(this.itemView);
        Intrinsics.m151743i(itemUpdateBindingM103268a, "bind(...)");
        this.binding = itemUpdateBindingM103268a;
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: n0.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InnovationHolder.m103211h(onOpen, this, view);
            }
        });
        itemUpdateBindingM103268a.f110011b.setOnClickListener(new View.OnClickListener() { // from class: n0.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InnovationHolder.m103212i(this.f183497b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103211h(Function1 function1, InnovationHolder innovationHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(innovationHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m103212i(InnovationHolder innovationHolder, View view) {
        Function1 function1 = innovationHolder.onClose;
        Integer numM108801v = ViewExtensionsKt.m108801v(innovationHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m103213j(HomeAdapterItem.Innovation item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f110013d.setText(item.getText());
        AppCompatImageView logo = this.binding.f110012c;
        Intrinsics.m151743i(logo, "logo");
        logo.setVisibility(item.getUrl() != null ? 0 : 8);
        this.itemView.setEnabled(item.getUrl() != null);
        if (item.getUrl() == null) {
            this.binding.f110012c.setImageDrawable(null);
            return;
        }
        if (StringsKt.m157971R(item.getUrl(), "https://t.me", false, 2, null)) {
            this.binding.f110012c.setImageResource(com.kursx.smartbook.res.R.drawable.f114260t);
        } else if (StringsKt.m157971R(item.getUrl(), "https://youtu", false, 2, null)) {
            this.binding.f110012c.setImageResource(com.kursx.smartbook.res.R.drawable.f114239T);
        } else if (StringsKt.m157971R(item.getUrl(), "https://x.com", false, 2, null)) {
            this.binding.f110012c.setImageResource(com.kursx.smartbook.res.R.drawable.f114261u);
        }
    }
}
