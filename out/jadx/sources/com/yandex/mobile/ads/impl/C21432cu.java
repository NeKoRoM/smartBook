package com.yandex.mobile.ads.impl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.yandex.mobile.ads.C21220R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cu */
/* JADX INFO: loaded from: classes3.dex */
public final class C21432cu extends ListAdapter<AbstractC22526tv, AbstractC22656vv<AbstractC22526tv>> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h92 f151142a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v92 f151143b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21432cu(@NotNull Function1<? super InterfaceC22211ov, Unit> onAction, @NotNull C22781xu imageLoader, @NotNull h92 viewHolderMapper, @NotNull v92 viewTypeMapper) {
        super(new C22463su());
        Intrinsics.m151744j(onAction, "onAction");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(viewHolderMapper, "viewHolderMapper");
        Intrinsics.m151744j(viewTypeMapper, "viewTypeMapper");
        this.f151142a = viewHolderMapper;
        this.f151143b = viewTypeMapper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i3) {
        AbstractC22526tv viewHolder = getItem(i3);
        v92 v92Var = this.f151143b;
        Intrinsics.m151741g(viewHolder);
        v92Var.getClass();
        Intrinsics.m151744j(viewHolder, "viewHolder");
        if (viewHolder instanceof AbstractC22526tv.c) {
            return C21220R.layout.debug_panel_item_action_button;
        }
        if (viewHolder instanceof AbstractC22526tv.h) {
            return C21220R.layout.debug_panel_item_switch;
        }
        if (viewHolder instanceof AbstractC22526tv.d) {
            return C21220R.layout.debug_panel_item_divider;
        }
        if (viewHolder instanceof AbstractC22526tv.e) {
            return C21220R.layout.deubg_panel_item_header;
        }
        if (viewHolder instanceof AbstractC22526tv.f) {
            return C21220R.layout.deubg_panel_item_key_value;
        }
        if (viewHolder instanceof AbstractC22526tv.g) {
            return C21220R.layout.debug_panel_item_mediation_adapter;
        }
        if (viewHolder instanceof AbstractC22526tv.b) {
            return C21220R.layout.debug_panel_item_ad_units;
        }
        if (viewHolder instanceof AbstractC22526tv.a) {
            return C21220R.layout.debug_panel_item_ad_unit;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        AbstractC22656vv holder = (AbstractC22656vv) viewHolder;
        Intrinsics.m151744j(holder, "holder");
        AbstractC22526tv item = getItem(i3);
        Intrinsics.m151741g(item);
        holder.mo134632a(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
        Intrinsics.m151744j(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i3, parent, false);
        h92 h92Var = this.f151142a;
        Intrinsics.m151741g(viewInflate);
        return h92Var.m136930a(viewInflate, i3);
    }
}
