package com.yandex.mobile.ads.impl;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yandex.mobile.ads.impl.AbstractC22526tv;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vv */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC22656vv<T extends AbstractC22526tv> extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC22656vv(@NotNull View itemView) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo134632a(@NotNull T t2);
}
