package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class im0 extends AbstractC22656vv<AbstractC22526tv.f> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final TextView f153860a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final TextView f153861b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final TextView f153862c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im0(@NotNull View itemView) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(C21220R.id.item_title);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.f153860a = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(C21220R.id.item_subtitle);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.f153861b = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(C21220R.id.item_text);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.f153862c = (TextView) viewFindViewById3;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22656vv
    /* JADX INFO: renamed from: a */
    public final void mo134632a(AbstractC22526tv abstractC22526tv) {
        AbstractC22526tv.f unit = (AbstractC22526tv.f) abstractC22526tv;
        Intrinsics.m151744j(unit, "unit");
        String strM141203a = unit.m141203a();
        C22147nv c22147nvM141204b = unit.m141204b();
        C22021lu c22021luM141205c = unit.m141205c();
        Context context = this.itemView.getContext();
        if (strM141203a != null) {
            this.f153860a.setVisibility(0);
            this.f153860a.setText(strM141203a);
        } else {
            this.f153860a.setVisibility(8);
        }
        if (c22147nvM141204b == null || StringsKt.m158041n0(c22147nvM141204b.m139243d())) {
            this.f153861b.setVisibility(8);
        } else {
            this.f153861b.setVisibility(0);
            this.f153861b.setText(c22147nvM141204b.m139243d());
            Intrinsics.m151741g(context);
            this.f153861b.setTextColor(C22370rf.m140298a(context, c22147nvM141204b.m139240a()));
            Integer numM139241b = c22147nvM141204b.m139241b();
            this.f153861b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, numM139241b != null ? numM139241b.intValue() : 0, 0);
        }
        if (c22021luM141205c == null || StringsKt.m158041n0(c22021luM141205c.m138655c())) {
            this.f153862c.setVisibility(8);
            return;
        }
        this.f153862c.setVisibility(0);
        this.f153862c.setText(c22021luM141205c.m138655c());
        Intrinsics.m151741g(context);
        this.f153862c.setTextColor(C22370rf.m140298a(context, c22021luM141205c.m138653a()));
    }
}
