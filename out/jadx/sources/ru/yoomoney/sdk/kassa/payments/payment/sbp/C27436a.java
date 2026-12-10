package ru.yoomoney.sdk.kassa.payments.payment.sbp;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.a */
/* JADX INFO: loaded from: classes.dex */
public final class C27436a extends ListAdapter<AbstractC27512i, AbstractC27513j> {

    /* JADX INFO: renamed from: j */
    public final Function1 f192860j;

    /* JADX INFO: renamed from: k */
    public final Function0 f192861k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27436a(C27506c.c onClickBank, C27506c.d onClickSelectAnotherBank) {
        super(new C27437b());
        Intrinsics.m151744j(onClickBank, "onClickBank");
        Intrinsics.m151744j(onClickSelectAnotherBank, "onClickSelectAnotherBank");
        this.f192860j = onClickBank;
        this.f192861k = onClickSelectAnotherBank;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i3) {
        AbstractC27512i item = getItem(i3);
        if (item instanceof AbstractC27512i.a) {
            return 1;
        }
        if (item instanceof AbstractC27512i.d) {
            return 2;
        }
        if (item instanceof AbstractC27512i.b) {
            return 3;
        }
        if (item instanceof AbstractC27512i.c) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        AbstractC27513j holder = (AbstractC27513j) viewHolder;
        Intrinsics.m151744j(holder, "holder");
        AbstractC27512i item = getItem(i3);
        Intrinsics.m151743i(item, "getItem(position)");
        holder.mo167071f(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
        Intrinsics.m151744j(parent, "parent");
        if (i3 == 1) {
            Context context = parent.getContext();
            Intrinsics.m151743i(context, "parent.context");
            return new AbstractC27513j.a(context, this.f192860j);
        }
        if (i3 == 2) {
            Context context2 = parent.getContext();
            Intrinsics.m151743i(context2, "parent.context");
            return new AbstractC27513j.d(context2, this.f192861k);
        }
        if (i3 == 3) {
            return new AbstractC27513j.b(parent);
        }
        if (i3 == 4) {
            return new AbstractC27513j.c(parent);
        }
        throw new IllegalStateException("viewType: " + i3 + " is not supported");
    }
}
