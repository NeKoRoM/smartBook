package com.yandex.mobile.ads.impl;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.su */
/* JADX INFO: loaded from: classes13.dex */
public final class C22463su extends DiffUtil.ItemCallback<AbstractC22526tv> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        AbstractC22526tv prevItem = (AbstractC22526tv) obj;
        AbstractC22526tv newItem = (AbstractC22526tv) obj2;
        Intrinsics.m151744j(prevItem, "prevItem");
        Intrinsics.m151744j(newItem, "newItem");
        return prevItem.mo141196a(newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        AbstractC22526tv prevItem = (AbstractC22526tv) obj;
        AbstractC22526tv newItem = (AbstractC22526tv) obj2;
        Intrinsics.m151744j(prevItem, "prevItem");
        Intrinsics.m151744j(newItem, "newItem");
        return prevItem.mo141196a(newItem);
    }
}
