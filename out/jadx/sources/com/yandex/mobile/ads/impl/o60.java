package com.yandex.mobile.ads.impl;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class o60 extends DiffUtil.ItemCallback<n60> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        n60 oldItem = (n60) obj;
        n60 newItem = (n60) obj2;
        Intrinsics.m151744j(oldItem, "oldItem");
        Intrinsics.m151744j(newItem, "newItem");
        return Intrinsics.m151739e(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        n60 oldItem = (n60) obj;
        n60 newItem = (n60) obj2;
        Intrinsics.m151744j(oldItem, "oldItem");
        Intrinsics.m151744j(newItem, "newItem");
        if ((oldItem instanceof s50) && (newItem instanceof s50)) {
            return Intrinsics.m151739e(((s50) oldItem).m140619a(), ((s50) newItem).m140619a());
        }
        m60 m60Var = m60.f155393a;
        return Intrinsics.m151739e(oldItem, m60Var) && Intrinsics.m151739e(newItem, m60Var);
    }
}
