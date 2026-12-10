package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class oy0 extends RecyclerView.Adapter<ky0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<mf0> f156529a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ly0 f156530b;

    public oy0(@NotNull hf0 imageProvider, @NotNull List<mf0> imageValues) {
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(imageValues, "imageValues");
        this.f156529a = imageValues;
        this.f156530b = new ly0(imageProvider);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f156529a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        ky0 holderImage = (ky0) viewHolder;
        Intrinsics.m151744j(holderImage, "holderImage");
        holderImage.m138336a(this.f156529a.get(i3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
        Intrinsics.m151744j(parent, "parent");
        return this.f156530b.m138681a(parent);
    }
}
