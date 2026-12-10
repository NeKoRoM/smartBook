package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class mb0 extends AbstractC22656vv<AbstractC22526tv.e> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final TextView f155431a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb0(@NotNull View itemView) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(C21220R.id.item_text);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.f155431a = (TextView) viewFindViewById;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22656vv
    /* JADX INFO: renamed from: a */
    public final void mo134632a(AbstractC22526tv abstractC22526tv) {
        AbstractC22526tv.e unit = (AbstractC22526tv.e) abstractC22526tv;
        Intrinsics.m151744j(unit, "unit");
        this.f155431a.setText(unit.m141202a());
    }
}
